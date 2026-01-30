package com.cgsl.neura.utility;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.MasterIcdCodesTbl;
import com.cgsl.neura.bean.ServiceSearchInputVO;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.bean.masterIcdCodesDllTbl;
import com.cgsl.neura.login.HibernateUtil;

@SuppressWarnings({"unchecked","rawtypes"})
public class ICDCodeSearchDAO {
	org.apache.log4j.Logger log	=	Logger.getLogger(ICDCodeSearchDAO.class);	
	Utility util				=	Utility.getInstance();
	/**
	 * @return
	 */
	public ArrayList<MasterIcdCodesTbl> searchICDCodes(){
		ArrayList<MasterIcdCodesTbl> list	=	new ArrayList<MasterIcdCodesTbl>();
		try {
			Session session  	=	HibernateUtil.getSessionFactory().getCurrentSession();			
			session.beginTransaction();
			String qry			=	"from MasterIcdCodesTbl";
			list				=	(ArrayList<MasterIcdCodesTbl>)session.createQuery(qry).list();
			session.getTransaction().commit();
		} catch(Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return list;
	}
	
	/**
	 * getting Drug Values in SFS
	 * @return
	 */
	public ArrayList searchDrugs() {
		ArrayList list			=	new ArrayList();
		ArrayList drugsList		=	new ArrayList();
		Session session 		= 	null;
		try {
			session  			=	HibernateUtil.getSessionFactory().getCurrentSession();			
			session.beginTransaction();
			String qry  		=	"select a.masterMaterialServiceHeaderTbl.materialServiceId,a.drugName ,b.masterStoreTbl.storeDesc,d.masterExternalMaterialGroupTbl.externalMaterialGroupDesc , c.masterMoleculeTbl.moleculeDesc, a.dosage,b.totalStock " +
									" from  MasterMaterialPharmacyTbl a ,MasterMaterialStoreTbl b , MasterMaterialPharmacyMoleculeTbl c , MasterMaterialGeneralTbl d  where a.masterMaterialServiceHeaderTbl.materialServiceId=b.masterMaterialServiceHeaderTbl.materialServiceId and a.masterMaterialServiceHeaderTbl.materialServiceId=c.masterMaterialServiceHeaderTbl.materialServiceId and a.masterMaterialServiceHeaderTbl.materialServiceId=d.masterMaterialServiceHeaderTbl.materialServiceId group by  a.masterMaterialServiceHeaderTbl.materialServiceId, b.masterStoreTbl.storeDesc,d.masterExternalMaterialGroupTbl.externalMaterialGroupDesc";
			list				=	(ArrayList)session.createQuery(qry).list();
			session.getTransaction().commit();
			Iterator ie 		=	list.iterator();
			while(ie.hasNext()) {
				Object[] obj	=	(Object[]) ie.next();
				ServiceSearchInputVO bean 	= 	new ServiceSearchInputVO();
				bean.setDrugId(obj[0].toString());
				bean.setDrugDesc((obj[1].toString()));
				bean.setStorageLocation(obj[2].toString());
				bean.setRoute(obj[3].toString());
				bean.setMoleculeDesc(obj[4].toString());
				if(obj[5] != null) {
					bean.setDosage(obj[5].toString());
				} else {
					bean.setDosage("");
				}
				if(obj[6] != null) {
					bean.setStock(Integer.parseInt(obj[6].toString()));
				} else {
					bean.setStock(0);
				}
				drugsList.add(bean);
			}
		} catch(Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return drugsList;
	}
	
	/**
	 * getting Drug Values in SFS
	 * @return
	 */
	public ArrayList searchDrugsForClinicalRecord() {
		ArrayList list			=	new ArrayList();
		Session session 		= 	null;
		try {
			session  			=	HibernateUtil.getSessionFactory().getCurrentSession();			
			session.beginTransaction();
			String qry			=	"from MsMatServiceHeaderSpTbl m where m.mtposMara='NORM' and m.deleteFlag='0' ";
			list				=	(ArrayList)session.createQuery(qry).list();
			session.getTransaction().commit();
		} catch(Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return list;
	}
	
	
	/** Govindaraju V
	 * getting Drug Values in SFS
	 * @return
	 */
	public ArrayList searchDrugsForClinicalRecordAutoComplete(String term,String epdType,HttpServletRequest request, HttpServletResponse response,String deductedStore) {
		ArrayList list			=	new ArrayList();
		Session session 		= 	null;
		 String OPD= "opd";
		 try {
			session  			=	HibernateUtil.getSessionFactory().getCurrentSession();			
			session.beginTransaction();
			//CGSL Requirement--> taking form of dosage from table. Added by Gopi.Ch
			if(OPD.equals(epdType)){
			list				=	(ArrayList)session.createQuery("select m.materialServiceSpId,m.materialDesc,m.basicMaterialDesc,(select ms.masterDrugCategoryTbl.drugCategoryDesc from MsMatServiceHeaderSpTbl ms where ms.materialServiceSpId=m.materialServiceSpId),m.masterDepartmentTbl.deptId,m.masterMaterialGroupSpTbl.materialGroupSpId,(select max(mrp) from InventoryBatchTbl i where i.msMatServiceHeaderSpTbl.materialServiceSpId=m.materialServiceSpId),(select sum(i.quantity) from InventoryBatchTbl i where i.msMatServiceHeaderSpTbl.materialServiceSpId=m.materialServiceSpId and (i.expDate) >='"+util.getCurrentServerDate()+"' and i.masterStoreTbl.storeId='"+1003+"'),mf.formOfDosageSpDesc,m.masterMoleculeTbl.moleculeId  from  MsMatServiceHeaderSpTbl m left outer join m.msFormOfDosageSpTbl mf  where m.msFormOfDosageSpTbl.formOfDosageSpId=mf.formOfDosageSpId and (m.mtposMara='NORM') and m.deleteFlag='0' and m.msMaterialTypeSpTbl.materialTypeSpId != 1002 and ((UPPER(m.basicMaterialDesc) like '%"+term+"%') or (UPPER(m.materialDesc) like '%"+term+"%')   or (UPPER(m.materialServiceSpId) like '%"+term+"%')  or (UPPER(m.masterMaterialGroupSpTbl.materialGroupSpDesc) like '%"+term+"%')  or (UPPER(m. masterDepartmentTbl.departmentDesc) like '%"+term+"%'))").setMaxResults(40).list();
			}else{
				list				=	(ArrayList)session.createQuery("select m.materialServiceSpId,m.materialDesc,m.basicMaterialDesc,(select ms.masterDrugCategoryTbl.drugCategoryDesc from MsMatServiceHeaderSpTbl ms where ms.materialServiceSpId=m.materialServiceSpId),m.masterDepartmentTbl.deptId,m.masterMaterialGroupSpTbl.materialGroupSpId,(select max(mrp) from InventoryBatchTbl i where i.msMatServiceHeaderSpTbl.materialServiceSpId=m.materialServiceSpId),(select sum(i.quantity) from InventoryBatchTbl i where i.msMatServiceHeaderSpTbl.materialServiceSpId=m.materialServiceSpId and (i.expDate) >='"+util.getCurrentServerDate()+"' and i.masterStoreTbl.storeId='"+1004+"'),mf.formOfDosageSpDesc,m.masterMoleculeTbl.moleculeId  from  MsMatServiceHeaderSpTbl m left outer join m.msFormOfDosageSpTbl mf   where  m.msFormOfDosageSpTbl.formOfDosageSpId=mf.formOfDosageSpId and (m.mtposMara='NORM') and m.deleteFlag='0' and m.msMaterialTypeSpTbl.materialTypeSpId != 1002 and ((UPPER(m.basicMaterialDesc) like '%"+term+"%') or (UPPER(m.materialDesc) like '%"+term+"%')  or (UPPER(m.materialServiceSpId) like '%"+term+"%')    or (UPPER(m.masterMaterialGroupSpTbl.materialGroupSpDesc) like '%"+term+"%')  or (UPPER(m. masterDepartmentTbl.departmentDesc) like '%"+term+"%'))").setMaxResults(40).list();	
			}
			session.getTransaction().commit();
		} catch(Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return list;
	}
	//added by sagar for Consumable only.
	public ArrayList searchConsumableDrugsForClinicalRecordAutoComplete(String term) {
		ArrayList list			=	new ArrayList();
		Session session 		= 	null;
		try {
			session  			=	HibernateUtil.getSessionFactory().getCurrentSession();			
			session.beginTransaction();
			list				=	(ArrayList)session.createQuery("select m.materialServiceSpId,m.materialDesc,m.masterDepartmentTbl.deptId,m.masterMaterialGroupSpTbl.materialGroupSpId from MsMatServiceHeaderSpTbl m where m.deleteFlag='0' and m.msMaterialTypeSpTbl.materialTypeSpId=1002  and (  (UPPER(m.materialDesc) like '%"+term+"%')  or (UPPER(m.masterMaterialGroupSpTbl.materialGroupSpDesc) like '%"+term+"%')  or (UPPER(m.materialServiceSpId) like '%"+term+"%'))").setMaxResults(40).list();
			session.getTransaction().commit();
		} catch(Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return list;
	}
	/**
	 * getting favorite Drug Values in SFS
	 * @return
	 */
	public ArrayList searchFavDrugsForClinicalRecord(UserProfilesTbl user) {
		ArrayList list			=	new ArrayList();
		Session session 		= 	null;
		try {
			session  			=	HibernateUtil.getSessionFactory().getCurrentSession();			
			session.beginTransaction();
			
			String qry			=	"from FavouriteDrugsTbl m where m.userProfilesTbl.userId="+user.getUserId()+"";
			list				=	(ArrayList)session.createQuery(qry).list();
			session.getTransaction().commit();
		} catch(Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return list;
	}
	
	
	
	public ArrayList searchFavServicesForClinicalRecord(UserProfilesTbl user) {
		ArrayList list			=	new ArrayList();
		Session session 		= 	null;
		try {
			session  			=	HibernateUtil.getSessionFactory().getCurrentSession();			
			session.beginTransaction();
			
			String qry			=	"from FavouriteServicesTbl m where m.userProfilesTbl.userId="+user.getUserId()+"";
			list				=	(ArrayList)session.createQuery(qry).list();
			session.getTransaction().commit();
		} catch(Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return list;
	}
	
	/**
	 * getting favorite Drug Values in SFS
	 * @return
	 */
	public ArrayList checkFavDrugsForClinicalRecord(UserProfilesTbl user) {
		ArrayList list			=	new ArrayList();
		ArrayList drugsList		=	new ArrayList();
		Session session 		= 	null;
		try {
			session  			=	HibernateUtil.getSessionFactory().getCurrentSession();			
			session.beginTransaction();
			String qry  		=	"select a.masterMaterialServiceHeaderTbl.materialServiceId,a.drugName ,b.masterStoreTbl.storeDesc,d.masterExternalMaterialGroupTbl.externalMaterialGroupDesc , c.masterMoleculeTbl.moleculeDesc, a.dosage,sum(b.totalStock) " +
									" from  MasterMaterialPharmacyTbl a ,MasterMaterialStoreTbl b , MasterMaterialPharmacyMoleculeTbl c , MasterMaterialGeneralTbl d , FavouriteDrugsTbl f where f.masterMaterialServiceHeaderTbl.materialServiceId=a.masterMaterialServiceHeaderTbl.materialServiceId and f.userProfilesTbl.userId="+user.getUserId()+" and a.masterMaterialServiceHeaderTbl.materialServiceId=b.masterMaterialServiceHeaderTbl.materialServiceId and a.masterMaterialServiceHeaderTbl.materialServiceId=c.masterMaterialServiceHeaderTbl.materialServiceId and a.masterMaterialServiceHeaderTbl.materialServiceId=d.masterMaterialServiceHeaderTbl.materialServiceId group by  a.masterMaterialServiceHeaderTbl.materialServiceId,a.drugName,d.masterExternalMaterialGroupTbl.externalMaterialGroupDesc having sum(b.totalStock)>0";
			list				=	(ArrayList)session.createQuery(qry).list();
			session.getTransaction().commit();
			Iterator ie 		=	list.iterator();
			while(ie.hasNext()) {
				Object[] obj	=	(Object[]) ie.next();
				ServiceSearchInputVO bean 	= 	new ServiceSearchInputVO();
				bean.setDrugId(obj[0].toString());
				bean.setDrugDesc((obj[1].toString()));
				bean.setStorageLocation(obj[2].toString());
				bean.setRoute(obj[3].toString());
				bean.setMoleculeDesc(obj[4].toString());
				if(obj[5] != null) {
					bean.setDosage(obj[5].toString());
				} else {
					bean.setDosage("");
				}
				if(obj[6] != null) {
					bean.setStock(Integer.parseInt(obj[6].toString()));
				} else {
					bean.setStock(0);
				}
				drugsList.add(bean);
			}
		} catch(Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return drugsList;
	}
	
	public EntityWithPageCount search(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		List<masterIcdCodesDllTbl> screeningList = 	null;
		int listSize							=	0;
		try{
			boolean firstClause 		= 	true;
			boolean firstClause1 		= 	true;
			Session session  			=	HibernateUtil.getSessionFactory().getCurrentSession();			
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from masterIcdCodesDllTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" ( (UPPER(e.icdCodeShortDesc) like '%"+searchString+"%') or (UPPER(e.icdCodeLongDesc) like '%"+searchString+"%')  or (UPPER(e.chapter) like '%"+searchString+"%') or (UPPER(e.tittle) like '%"+searchString+"%') or (UPPER(e.codeGroup) like '%"+searchString+"%') or (UPPER(e.codeGroupDesc) like '%"+searchString+"%') or (UPPER(e.codeSubGroup) like '%"+searchString+"%') or (UPPER(e.codeSubGroupDesc) like '%"+searchString+"%') or (UPPER(e.codeSubGroupLevel) like '%"+searchString+"%') or (UPPER(e.codeSubGroupLevelDesc) like '%"+searchString+"%'))");
				firstClause 		= 	false;
			}
			StringBuffer queryBuf1  		= 	new StringBuffer("select count(e.icdCodeId) from masterIcdCodesDllTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(firstClause1 ? " where " : " and ");
				queryBuf1.append(" ( (UPPER(e.icdCodeShortDesc) like '%"+searchString+"%')  or (UPPER(e.icdCodeLongDesc) like '%"+searchString+"%') or (UPPER(e.chapter) like '%"+searchString+"%') or (UPPER(e.tittle) like '%"+searchString+"%') or (UPPER(e.codeGroup) like '%"+searchString+"%') or (UPPER(e.codeGroupDesc) like '%"+searchString+"%') or (UPPER(e.codeSubGroup) like '%"+searchString+"%') or (UPPER(e.codeSubGroupDesc) like '%"+searchString+"%') or (UPPER(e.codeSubGroupLevel) like '%"+searchString+"%') or (UPPER(e.codeSubGroupLevelDesc) like '%"+searchString+"%') )");
				firstClause1 		= 	false;
			}
			switch(sortColumn) {
				case 0:
					queryBuf.append(" order by e.icdCodeId "+sortDirection+"");
					break;
				case 1:
					queryBuf.append(" order by e.icdCodeShortDesc "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.chapter "+sortDirection+"");
					break;	
				case 3:
					queryBuf.append(" order by e.tittle "+sortDirection+"");
					break;
				case 4:
					queryBuf.append(" order by e.codeGroup "+sortDirection+"");
					break;
				case 5:
					queryBuf.append(" order by e.codeGroupDesc "+sortDirection+"");
					break;
				case 6:
					queryBuf.append(" order by e.codeSubGroup "+sortDirection+"");
					break;	
				case 7:
					queryBuf.append(" order by e.codeSubGroupDesc "+sortDirection+"");
					break;	
				case 8:
					queryBuf.append(" order by e.codeSubGroupLevel "+sortDirection+"");
					break;	
				case 9:
					queryBuf.append(" order by e.codeSubGroupLevelDesc "+sortDirection+"");
					break;	
			}
			String query			=	queryBuf.toString();
			Long size				=   (Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(size!=null){
				listSize			=	size.intValue();
			}// modified by anilkumar for fetching the icd codes....
			Query qry;
			if(pageSize == -1){
				 qry = session.createQuery(query).setMaxResults(listSize);
				 qry.setFirstResult(listSize * (pageNo.intValue() - 1));
				}else{
					qry = session.createQuery(query).setMaxResults(pageSize);
					qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
				}
			screeningList = (List<masterIcdCodesDllTbl>) qry.list();
			session.getTransaction().commit();
		} catch(Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return new EntityWithPageCount(screeningList, listSize);
	}
	
	
	/*when chemo drug is selected 
	addedby suresh 
	*/
	
	public  ArrayList searchDrugsForChemo(String term) {
		ArrayList list			=	new ArrayList();
		Session session 		= 	null;
		try {
			session  			=	HibernateUtil.getSessionFactory().getCurrentSession();			
			session.beginTransaction();
			list				=	(ArrayList)session.createQuery("select m.materialServiceSpId,m.materialDesc,m.basicMaterialDesc,(select ms.masterDrugCategoryTbl.drugCategoryDesc  from MsMatServiceHeaderSpTbl ms where ms.materialServiceSpId=m.materialServiceSpId),m.masterDepartmentTbl.deptId,m.masterMaterialGroupSpTbl.materialGroupSpId , (select max(mrp) from InventoryBatchTbl i where i.msMatServiceHeaderSpTbl.materialServiceSpId=m.materialServiceSpId),(select sum(i.quantity) from InventoryBatchTbl i where i.msMatServiceHeaderSpTbl.materialServiceSpId=m.materialServiceSpId and (i.expDate) >='"+util.getCurrentServerDate()+"' and i.masterStoreTbl.storeId='"+1003+"') from MsMatServiceHeaderSpTbl m where (m.mtposMara='NORM') and m.deleteFlag='0' and m.chemo='1' and ((UPPER(m.basicMaterialDesc) like '%"+term+"%') or (UPPER(m.materialDesc) like '%"+term+"%')  or (UPPER(m.masterMaterialGroupSpTbl.materialGroupSpDesc) like '%"+term+"%')  or (UPPER(m. masterDepartmentTbl.departmentDesc) like '%"+term+"%'))").setMaxResults(40).list();
			session.getTransaction().commit();
		} catch(Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return list;
	}
}