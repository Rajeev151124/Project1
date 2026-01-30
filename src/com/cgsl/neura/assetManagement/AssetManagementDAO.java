package com.cgsl.neura.assetManagement;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.AssetAcquisitionTbl;
import com.cgsl.neura.bean.AssetManagementTbl;
import com.cgsl.neura.bean.AssetSalesTbl;
import com.cgsl.neura.bean.AssetServiceSheetTbl;
import com.cgsl.neura.bean.MasterAssetCompanyCodeTbl;
import com.cgsl.neura.bean.MasterAssetPartyNameTbl;
import com.cgsl.neura.bean.SubAssetAcquisitionTbl;
import com.cgsl.neura.bean.SubAssetManagementTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;

public class AssetManagementDAO {
	Utility util				=	Utility.getInstance();
	
	org.apache.log4j.Logger log				=	Logger.getLogger(AssetManagementDAO.class);
	SimpleDateFormat sdf = new SimpleDateFormat(util.getDateFormat());	
	public List searchAsssetHistory() {
		log.info("-----: searchAsssetHistory Method :-----");
		SimpleDateFormat sdf				=	new SimpleDateFormat(util.getDateFormat());	
		Utility util				=	Utility.getInstance();
	//	SimpleDateFormat sdf						=	new SimpleDateFormat(datFormat);
		//List<EpisodeDetailsTbl> screeningList		= 	null;
		//List<Object[]> screeningList		= 	null;
		ArrayList list					=	new ArrayList();
		int size									=	0;
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try{						
			session.beginTransaction();
			
			/*Integer listSize	=	session.createSQLQuery("select * from table (ASSET_MANAGEMENT_FUN())").list().size();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			//String query			=	queryBuf.toString();
			Query qry = session.createSQLQuery("select * from table (ASSET_MANAGEMENT_FUN())").setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<Object[]>) qry.list();*/
			
			Query query = session.createSQLQuery("select * from table(ASSET_MANAGEMENT_FUN())");

			/*query.setParameter("fromDate", fromDate);
			query.setParameter("toDate", tDate);*/
			list	=	(ArrayList)query.list();
			session.getTransaction().commit();
		} catch(Exception e){
			session.getTransaction().rollback();
			e.printStackTrace();
			log.error(e);
		}
		finally {
	         if(session.isOpen()){
        	 	session.close();
	         }
		}
		return list;
	}

	public List searchAssetHistory() {
		log.info("-----: searchAsssetHistory Method :-----");
	//	SimpleDateFormat sdf						=	new SimpleDateFormat(datFormat);
		//List<EpisodeDetailsTbl> screeningList		= 	null;
		//List<Object[]> screeningList		= 	null;
		ArrayList list					=	new ArrayList();
		int size									=	0;
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try{						
			session.beginTransaction();
			Query query = session.createSQLQuery("select * from table(SUB_ASSET_MANAGEMENT_FUN())");
			list	=	(ArrayList)query.list();
			session.getTransaction().commit();
		} catch(Exception e){
			session.getTransaction().rollback();
			e.printStackTrace();
			log.error(e);
		}
		finally {
	         if(session.isOpen()){
        	 	session.close();
	         }
		}
		return list;
	}
	

	@SuppressWarnings({ "unchecked", "deprecation" })
	public EntityWithPageCount searchAssetServiceHistory(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		log.info("-----: searchPatientWiseBillReprint Method :-----");
		List<Object[]> screeningList		= 	null;
		List screeningListFinal 			=	new ArrayList();
		int size							=	0;
		ArrayList finalList	=	 new ArrayList ();
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try{
			
			session.beginTransaction();
			boolean firstClause 		= 	true;
			StringBuffer queryString = new StringBuffer("select * from table(Asset_Service_Sheet_fun())");//patient_id episode_id receipt_id
			
		/*	if(searchString!=null && !searchString.equals("")){
				queryString.append(firstClause ? " where " : " and ");
				queryString.append("(UPPER(email_id) like '%"+searchString+"%')");
				firstClause 		= 	false;
			}
			*/
			if(searchString!=null && !searchString.equals("")){
				queryString.append(" tab (asset_company_code_desc, asset_acquisition_desc, warranty, service_start_date,service_end_date, service_company_name, email_id, contact_no)  ");
				queryString.append(" where ");
				queryString.append(" ((UPPER(email_id) like '%"+searchString+"%') or (UPPER(asset_acquisition_desc) like '%"+searchString+"%') or (UPPER(service_company_name) like '%"+searchString+"%') or (UPPER(warranty) like '%"+searchString+"%') or ( contact_no like '%"+searchString+"%') or (UPPER(asset_company_code_desc) like '%"+searchString+"%') )");
			}
			
		
			ArrayList listSize	=	(ArrayList) session.createSQLQuery(queryString.toString()).list();
			if(listSize!=null){
				size	=	listSize.size();
			}
			
			Query qry1  = session.createSQLQuery(queryString.toString()).setMaxResults(pageSize);
			qry1.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<Object[]>) qry1.list();
			/*
			Query qry  = session.createSQLQuery(queryString.toString()).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<Object[]>) qry.list();
			if(searchString!= null && !searchString.equalsIgnoreCase("")){
				String query1 = "select * from table(fun_bill_reprint('"+patientId+"','',''))  where UPPER(receipt_id) like '%"+searchString+"%' or UPPER(episode_type) like '%"+searchString+"%' or UPPER(episode_id) like '%"+searchString+"%' or "+util.getDateFunction()+"(generated_time) like '%"+filterByDate+"%'" ; 
				Query qry1  = session.createSQLQuery(query1).setMaxResults(pageSize);
				qry1.setFirstResult(pageSize * (pageNo.intValue() - 1));
				screeningList = (List<Object[]>) qry1.list();
			}
			if(filterByDate!=null && !filterByDate.equalsIgnoreCase("")){
				String query1 = "select * from table(fun_bill_reprint('"+patientId+"','',''))  where UPPER(receipt_id) like '%"+searchString+"%' or UPPER(episode_type) like '%"+searchString+"%' or UPPER(episode_id) like '%"+searchString+"%' or "+util.getDateFunction()+"(generated_time) like '%"+filterByDate+"%'";
				Query qry1  = session.createSQLQuery(query1).setMaxResults(pageSize);
				qry1.setFirstResult(pageSize * (pageNo.intValue() - 1));
				screeningList = (List<Object[]>) qry1.list();
			}*/
			/*if(screeningList!=null){
				System.out.println("==============screeningList size=============="+screeningList.size());
				size	=	screeningList.size();
			}*/
			if(screeningList!=null && screeningList.size()>0){
				Iterator it						=	screeningList.iterator();				
				AssetServiceSheetTbl pos	=	null;
				MasterAssetCompanyCodeTbl	pos1						=	null;
				while(it.hasNext()){
					Object[] obj				=	(Object[])it.next();
					pos						=	new AssetServiceSheetTbl();
					pos1						=	new MasterAssetCompanyCodeTbl();
					
					
				
					if(obj!=null && obj.length >0){
						if(obj[0]!=null && obj[0]!="" && !obj[0].equals("")){
							pos1.setAssetCompanyCodeDesc(obj[0].toString());
						}
						if(obj[1]!=null && obj[1]!="" && !obj[1].equals("")){
							pos.setAssetAcquisitionDesc(obj[1].toString());
						}
						/*if(obj[2]!=null && obj[2]!="" && !obj[2].equals("")){
							pos.setWarrantyYear(obj[2].toString());
						}*/
						if(obj[3]!=null && obj[3]!="" && !obj[3].equals("")){
							pos.setWarrantyMonth(obj[3].toString());
						}
						if(obj[4]!=null && obj[4]!="" && !obj[4].equals("")){
							SimpleDateFormat sdf				=	new SimpleDateFormat(util.getDateFormat());
							//pos.setServiceStartDate(sdf.parse(sdf.format((Date)obj[3])) );
							pos.setServiceStartDate(sdf.parse(obj[4].toString()));
						}
						if(obj[5]!=null && obj[5]!="" && !obj[5].equals("")){
							
							SimpleDateFormat sdf				=	new SimpleDateFormat(util.getDateFormat());
							//pos.setServiceEndDate(sdf.parse(sdf.format(obj[5]) ));
							pos.setServiceEndDate(sdf.parse(obj[5].toString()));
						}
						if(obj[6]!=null && obj[6]!="" && !obj[6	].equals("")){
						//	SimpleDateFormat sdf				=	new SimpleDateFormat(util.getDateFormat());
							
							pos.setServiceName((obj[6].toString()) );
						}
						if(obj[7]!=null && obj[7]!="" && !obj[7].equals("")){
							pos.setMailId(obj[7].toString());
						}
						if(obj[8]!=null && obj[8]!="" && !obj[8].equals("")){
							pos.setContactNumber(obj[8].toString());
						}
						
						pos.setMasterAssetCompanyCodeTbl(pos1);
						screeningListFinal.add(pos);
					}
				}
			}
			
			session.getTransaction().commit();
		}
		catch(Exception e){
			session.getTransaction().rollback();
		//	util.printStackTraceMessage(e);
			log.error(e);
		}
		finally {
	     if(session.isOpen()){session.close();}               
		}
		return new EntityWithPageCount(screeningListFinal,size);
	}
	public EntityWithPageCount searchAssetMaster(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		log.info("-----: search Method :-----");
		Session session = null;
		List<AssetManagementTbl> screeningList = 	null;
		int size = 0;
		try{
			boolean firstClause 		= 	true;
			session = HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			//StringBuffer queryBuf  		= 	new StringBuffer("select e.assetManagementId,e.assetManagementDesc,e.MasterAssetLocationTbl.assetLocationDesc,e.MasterAssetCompanyCodeTbl.assetCompanyCodeDesc,e.MasterAssetClassTbl.assetClassDesc from AssetManagementTbl e");
			StringBuffer queryBuf  		= 	new StringBuffer("from AssetManagementTbl e");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append( " where " );
				queryBuf.append(" (UPPER(e.assetManagementDesc) like '%"+searchString+"%') or (UPPER(e.masterAssetLocationTbl.assetLocationDesc) like '%"+searchString+"%') or (UPPER(e.masterAssetCompanyCodeTbl.assetCompanyCodeDesc) like '%"+searchString+"%')   or (UPPER(e.masterAssetClassTbl.assetClassDesc) like '%"+searchString+"%') ");
				firstClause 		= 	false;
			}
			switch(sortColumn) {
				case 1:
					queryBuf.append(" order by e.assetManagementId "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.assetManagementDesc "+sortDirection+"");
					break;
				case 3:
					queryBuf.append(" order by e.masterAssetLocationTbl.assetLocationDesc "+sortDirection+"");
					break;
				case 4:
					queryBuf.append(" order by e.masterAssetCompanyCodeTbl.assetCompanyCodeDesc "+sortDirection+"");
					break;
				case 5:
					queryBuf.append(" order by e.masterAssetClassTbl.assetClassDesc "+sortDirection+"");
					break;
				case 6:
					queryBuf.append(" order by e.masterdepreciationtbl.depreciationdesc "+sortDirection+"");
					break;
				default:
					queryBuf.append(" order by e.assetManagementId asc");
					break;
			}
			String query			=	queryBuf.toString();
			StringBuffer queryBuf1	= 	new StringBuffer("select count(e.assetManagementId) from AssetManagementTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append( " where " );
				queryBuf1.append("  (UPPER(e.assetManagementDesc) like '%"+searchString+"%')  or (UPPER(e.masterAssetLocationTbl.assetLocationDesc) like '%"+searchString+"%') or (UPPER(e.masterAssetCompanyCodeTbl.assetCompanyCodeDesc) like '%"+searchString+"%')   or (UPPER(e.masterAssetClassTbl.assetClassDesc) like '%"+searchString+"%')   ");
				firstClause 		= 	false;
			}
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<AssetManagementTbl>) qry.list();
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
	public EntityWithPageCount search(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		log.info("-----: search Method :-----");
		List<Object[]> screeningList		= 	null;
		List screeningListFinal 			=	new ArrayList();
		int size							=	0;
		SimpleDateFormat sdf				=	new SimpleDateFormat("dd/MM/yyyy");
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try{
			
			session.beginTransaction();
			StringBuffer queryString = new StringBuffer("select * from table(Sub_Asset_Aquisition_Search_fun(''))");//patient_id episode_id receipt_id
			if(searchString!=null && !searchString.equals("")){
					queryString.append(" tab (v_sub_asset_acqui_id,v_company_code,v_vender_name,v_asset_name,v_sub_asset_name,v_amount,v_document_date,v_posting_date,v_sub_asset_end_date,v_asset_company_code_id,v_asset_party_id,v_asset_acquisition_desc,v_sub_asset_name1,v_asset_management_id)  ");
					queryString.append(" where ");
					queryString.append(" ((UPPER(v_company_code) like '%"+searchString+"%') or (UPPER(v_vender_name) like '%"+searchString+"%') or (UPPER(v_asset_name) like '%"+searchString+"%') or (UPPER(v_sub_asset_name) like '%"+searchString+"%') or (UPPER(v_document_date) like '%"+searchString+"%') or (v_posting_date like '%"+searchString+"%') or (UPPER(v_sub_asset_end_date) like '%"+searchString+"%') )");
				}
			
			ArrayList listSize	=	(ArrayList) session.createSQLQuery(queryString.toString()).list();
			if(listSize!=null){
				size	=	listSize.size();
			}
			Query qry1  = session.createSQLQuery(queryString.toString()).setMaxResults(pageSize);
			qry1.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<Object[]>) qry1.list();
			if(screeningList!=null && screeningList.size()>0){
				Iterator it						=	screeningList.iterator();				
				SubAssetAcquisitionTbl l	        =	null;
				MasterAssetCompanyCodeTbl	l1		=	null;
				MasterAssetPartyNameTbl    l2       =   null;
				while(it.hasNext()){
					Object[] obj				=	(Object[])it.next();
					l						=	new SubAssetAcquisitionTbl();
					l1						=	new MasterAssetCompanyCodeTbl();
					l2						=	new MasterAssetPartyNameTbl();
					if(obj!=null && obj.length >0){
						if(obj[0]!=null && obj[0]!="" && !obj[0].equals("")){
							l.setSubAssetAcquisitionId(Integer.parseInt((obj[0].toString())));
						}
						if(obj[1]!=null && obj[1]!="" && !obj[1].equals("")){
							l1.setAssetCompanyCodeDesc((obj[1].toString()));
						}
						if(obj[2]!=null && obj[2]!="" && !obj[2].equals("")){
							l2.setAssetPartyDesc((obj[2].toString()));
						}
						if(obj[3]!=null && obj[3]!="" && !obj[3].equals("")){
							l.setAssetAcquisitionDesc((obj[3].toString()));
						}
						if(obj[4]!=null && obj[4]!="" && !obj[4].equals("")){
							l.setSubAssetAcquisitionDesc(((obj[4].toString())));
						}
						if(obj[5]!=null && obj[5]!="" && !obj[5].equals("")){
							l.setAmount((Long.parseLong(obj[5].toString())));
						}
						if(obj[6]!=null && obj[6]!="" && !obj[6].equals("")){
							l.setDocumentDate((sdf.parse(obj[6].toString())));
						}
						if(obj[7]!=null && obj[7]!="" && !obj[7].equals("")){
							
							l.setPostingDate((sdf.parse(obj[7].toString())));
						}
						if(obj[8]!=null && obj[8]!="" && !obj[8].equals("")){
							
							l.setExpiryDate((sdf.parse(obj[8].toString())));
						}
						l.setMasterAssetCompanyCodeTbl(l1);
						l.setMasterAssetPartyNameTbl(l2);
						screeningListFinal.add(l);
					}
				}
			}
			
			session.getTransaction().commit();
		}
		catch(Exception e){
			session.getTransaction().rollback();
			util.printStackTraceMessage(e);
			log.error(e);
		}
		finally {
	     if(session.isOpen()){session.close();}               
		}
		return new EntityWithPageCount(screeningListFinal,size);
	}
	
	public ArrayList<SubAssetAcquisitionTbl> displaySubAssetAquisition(int subAquisitionId)	{
		log.info("-----: displaySubAssetAquisition Method :-----");
		ArrayList<SubAssetAcquisitionTbl> list 	=	new ArrayList<SubAssetAcquisitionTbl>();
		List<Object[]> screeningList		= 	null;
		List screeningListFinal 			=	new ArrayList();
		SimpleDateFormat sdf				=	new SimpleDateFormat("dd/MM/yyyy");
		Session session								=	HibernateUtil.getSessionFactory().openSession();
		try {
			
			session.beginTransaction();
			StringBuffer queryString = new StringBuffer("select * from table(Sub_Asset_Aquisition_Search_fun('"+subAquisitionId+"'))");//patient_id episode_id receipt_id
			Query objqry 		= 	session.createSQLQuery(queryString.toString());
			screeningList = (List<Object[]>)  objqry.list();
			if(screeningList!=null && screeningList.size()>0){
				Iterator it						=	screeningList.iterator();				
				SubAssetAcquisitionTbl l	    =	null;
				MasterAssetCompanyCodeTbl	l1  =	null;
				MasterAssetPartyNameTbl    l2   =   null;
				SubAssetManagementTbl l3        =   null;
				AssetManagementTbl l4           =   null;
				
				while(it.hasNext()){
					Object[] obj		    =	(Object[])it.next();
					l						=	new SubAssetAcquisitionTbl();
					l1						=	new MasterAssetCompanyCodeTbl();
					l2						=	new MasterAssetPartyNameTbl();
					l3                      =   new SubAssetManagementTbl();
					l4                      =   new AssetManagementTbl();
					if(obj!=null && obj.length >0){
						if(obj[0]!=null && obj[0]!="" && !obj[0].equals("")){
							l.setSubAssetAcquisitionId(Integer.parseInt((obj[0].toString())));
						}
						if(obj[1]!=null && obj[1]!="" && !obj[1].equals("")){
							l1.setAssetCompanyCodeDesc((obj[1].toString()));
						}
						if(obj[2]!=null && obj[2]!="" && !obj[2].equals("")){
							l2.setAssetPartyDesc((obj[2].toString()));
						}
						if(obj[3]!=null && obj[3]!="" && !obj[3].equals("")){
							l.setAssetAcquisitionDesc((obj[3].toString()));
						}
						if(obj[4]!=null && obj[4]!="" && !obj[4].equals("")){
							l.setSubAssetAcquisitionDesc(((obj[4].toString())));
						}
						if(obj[5]!=null && obj[5]!="" && !obj[5].equals("")){
							l.setAmount((Long.parseLong(obj[5].toString())));
						}
						if(obj[6]!=null && obj[6]!="" && !obj[6].equals("")){
							l.setDocumentDate((sdf.parse(obj[6].toString())));
						}
						if(obj[7]!=null && obj[7]!="" && !obj[7].equals("")){
							l.setPostingDate((sdf.parse(obj[7].toString())));
						}
						if(obj[8]!=null && obj[8]!="" && !obj[8].equals("")){
							l.setExpiryDate((sdf.parse(obj[8].toString())));
						}
						if(obj[9]!=null && obj[9]!="" && !obj[9].equals("")){
							l1.setAssetCompanyCodeId(Integer.parseInt((obj[9].toString())));
						}
						if(obj[10]!=null && obj[10]!="" && !obj[10].equals("")){
							l2.setAssetPartyId(Integer.parseInt(obj[10].toString()));
						}
						if(obj[11]!=null && obj[11]!="" && !obj[11].equals("")){
							l.setAssetAcquisitionDesc((obj[11].toString()));
						}
						if(obj[12]!=null && obj[12]!="" && !obj[12].equals("")){
							l3.setSubAssetManagementId(Integer.parseInt(obj[12].toString()));
							l.setSubAssetManagementTbl(l3);
						}
						if(obj[13]!=null && obj[13]!="" && !obj[13].equals("")){
							l4.setAssetManagementId(Integer.parseInt(obj[13].toString()));
							l.setAssetManagementTbl(l4);
						}
						l.setMasterAssetCompanyCodeTbl(l1);
						l.setMasterAssetPartyNameTbl(l2);
						list.add(l);
					}
				}
			}
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			session.getTransaction().rollback();
			log.error(e);
	     }finally{
			if(session.isOpen()){
				session.close();
			}
	     }
		
		return list;	
	}
	
	
	

	@SuppressWarnings({ "unchecked", "deprecation", "rawtypes" })
	public EntityWithPageCount searchAssetAcquisitionSearch(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		log.info("-----: searchAssetAcquisitionSearch Method :-----");
		List screeningList 			= 	null;
		ArrayList finalList			=	null;
		int size = 0;
		
		
		
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			boolean firstClause 		= 	true;
			String hql="select a.assetAcquisitionId,a.amount,(select assetManagementDesc from AssetManagementTbl where assetManagementId=a.assetAcquisitionDesc), a.documentDate, a.expiryDate,a.postingDate, a.masterAssetCompanyCodeTbl.assetCompanyCodeDesc, a.masterAssetPartyNameTbl.assetPartyDesc from AssetAcquisitionTbl a ";
			StringBuffer queryBuf  				= 	new StringBuffer(hql);
			
		
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" where ");
				queryBuf.append(" ((UPPER(a.assetAcquisitionDesc) like '%"+searchString+"%') or (UPPER(a.masterAssetCompanyCodeTbl.assetCompanyCodeDesc) like '%"+searchString+"%') or (UPPER(a.masterAssetPartyNameTbl.assetPartyDesc) like '%"+searchString+"%') )");
			}
			switch(sortColumn) {
			case 0:
				queryBuf.append(" order by a.amount "+sortDirection+"");
				break;
			case 1:
				queryBuf.append(" order by a.assetAcquisitionDesc "+sortDirection+"");
				break;
			case 2:
				queryBuf.append(" order by a.documentDate "+sortDirection+"");
				break;
			case 3:
				queryBuf.append(" order by a.expiryDate "+sortDirection+"");
				break;
			case 4:
				queryBuf.append(" order by a.postingDate "+sortDirection+"");
				break;
			case 6:
				queryBuf.append(" order by a.masterAssetCompanyCodeTbl.assetCompanyCodeDesc "+sortDirection+"");
				break;	
			case 7:
				queryBuf.append(" order by a.masterAssetPartyNameTbl.assetPartyDesc "+sortDirection+"");
				break;
			
		}
			String hql1 = "select count(*) from AssetAcquisitionTbl a ";
			StringBuffer queryBuf1  				= 	new StringBuffer(hql1);
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(" where ");
				queryBuf1.append(" ((UPPER(a.assetAcquisitionDesc) like '%"+searchString+"%') or (UPPER(a.masterAssetCompanyCodeTbl.assetCompanyCodeDesc) like '%"+searchString+"%') or (UPPER(a.masterAssetPartyNameTbl.assetPartyDesc) like '%"+searchString+"%') )");
			}
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			
			Query qry1  = session.createQuery(queryBuf.toString()).setMaxResults(pageSize);
			qry1.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List) qry1.list();
			Iterator it						=	screeningList.iterator();
				finalList						=	new ArrayList();			
				AssetAcquisitionTbl aat	=	null;
				MasterAssetCompanyCodeTbl	macct						=	null;
				MasterAssetPartyNameTbl mapnt =null;
				
				while(it.hasNext()){
					Object[] obj				=	(Object[])it.next();
					aat						=	new AssetAcquisitionTbl();
					macct						=	new MasterAssetCompanyCodeTbl();
					mapnt                       = new MasterAssetPartyNameTbl();
					if(obj!=null && obj.length >0){
						if(obj[0]!=null && obj[0]!="" && !obj[0].equals("")){
							aat.setAssetAcquisitionId((Integer)obj[0]);
						}
						if(obj[1]!=null && obj[1]!="" && !obj[1].equals("")){
							aat.setAmount((Long)obj[1]);
						}
						if(obj[2]!=null && obj[2]!="" && !obj[2].equals("")){
							aat.setAssetAcquisitionDesc(obj[2].toString());
						}
						
						if(obj[3]!=null && obj[3]!="" && !obj[3].equals("")){
							SimpleDateFormat sdf				=	new SimpleDateFormat(util.getDateFormat());
							aat.setDocumentDate(sdf.parse(obj[3].toString()));
						}
						if(obj[3]!=null && obj[4]!="" && !obj[4].equals("")){
							SimpleDateFormat sdf				=	new SimpleDateFormat(util.getDateFormat());
							aat.setExpiryDate(sdf.parse(obj[4].toString()));
						}
						if(obj[4]!=null && obj[5]!="" && !obj[5].equals("")){
							SimpleDateFormat sdf				=	new SimpleDateFormat(util.getDateFormat());
							aat.setPostingDate(sdf.parse(obj[5].toString()));
						}
						if(obj[5]!=null && obj[6]!="" && !obj[6].equals("")){
							macct.setAssetCompanyCodeDesc(obj[6].toString());
						}
						aat.setMasterAssetCompanyCodeTbl(macct);
						if(obj[6]!=null && obj[7]!="" && !obj[7].equals("")){
							mapnt.setAssetPartyDesc(obj[7].toString());
						}
						aat.setMasterAssetPartyNameTbl(mapnt);
						finalList.add(aat);
					}
				}
			
			
			session.getTransaction().commit();
		}
		catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
			
		}
		finally {
	     if(session.isOpen()){session.close();}               
		}
		return new EntityWithPageCount(finalList,size);
}
				

	//search dao logic Aravind
	public EntityWithPageCount searchUpdateAssetTransfer(Date fromDate,Date toDate,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		log.info("-----: searchUpdateAssetTransfer :-----");
		SimpleDateFormat sdf					=	new SimpleDateFormat(util.getDateFormat());
		List<Object[]> screeningList 	= 	null;
		int listSize							=	0;
		ArrayList finalList			=	null;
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
			 String hql="select e.assetTransferId,e.masterAssetCompanyCodeTbl.assetCompanyCodeDesc,e.masterAssetClassTbl.assetClassDesc,(select a.assetManagementDesc from AssetManagementTbl a where e.assetManagementDesc=a.assetManagementId),e.senderLocationId.assetLocationDesc,e.amount,e.receiveLocationId.assetLocationDesc from AssetTransferTbl e";
			 StringBuffer queryBuf  		= 	new StringBuffer(hql);
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" where  ");
				queryBuf.append(" ((UPPER(e.masterAssetCompanyCodeTbl.assetCompanyCodeDesc) like '%"+searchString+"%') or (UPPER(e.masterAssetClassTbl.assetClassDesc) like '%"+searchString+"%') or (UPPER(e.assetManagementDesc) like '%"+searchString+"%') or(UPPER(e.senderLocationId.assetLocationDesc) like '%"+searchString+"%') or (UPPER(e.receiveLocationId.assetLocationDesc) like '%"+searchString+"%'))");
			}
			
			switch(sortColumn) {
			case 0:
				String sortD=sortDirection.equals("asc") ? "desc" : "asc";
				queryBuf.append(" order by e.assetTransferId "+sortD+"");
				break;
				case 1:
					queryBuf.append(" order by e.masterAssetCompanyCodeTbl.assetCompanyCodeDesc "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.masterAssetClassTbl.assetClassDesc "+sortDirection+"");
					break;	
				case 3:
					queryBuf.append(" order by e.assetManagementDesc "+sortDirection+"");
					break;
				case 4:
					queryBuf.append(" order by e.senderLocationId.assetLocationDesc "+sortDirection+"");
					break;
				case 5:
					queryBuf.append(" order by e.amount "+sortDirection+"");
					break;
				case 6:
					queryBuf.append(" order by e.receiveLocationId.assetLocationDesc "+sortDirection+"");
					break;	
				
			}
			
			StringBuffer queryBuf1  		= 	new StringBuffer("select count(e.assetTransferId)  from AssetTransferTbl  e " );	
			
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(" where  ");
				queryBuf1.append(" ((UPPER(e.masterAssetCompanyCodeTbl.assetCompanyCodeDesc) like '%"+searchString+"%') or (UPPER(e.masterAssetClassTbl.assetClassDesc) like '%"+searchString+"%') or (UPPER(e.assetManagementDesc) like '%"+searchString+"%') or(UPPER(e.senderLocationId.assetLocationDesc) like '%"+searchString+"%') or (UPPER(e.receiveLocationId.assetLocationDesc) like '%"+searchString+"%'))");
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
			e.printStackTrace();
			log.error(e);
			session.getTransaction().rollback();
			
		}finally {
			if(session.isOpen()){
				session.close();
			}
		}
		return new EntityWithPageCount(screeningList,listSize);
	}

//for sale search
	@SuppressWarnings("unchecked")
	public EntityWithPageCount searchAssetSale(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		log.info("-----: search Method :-----");
		Session session = null;
		List<AssetSalesTbl> screeningList = 	null;
		int size = 0;
		try{
			boolean firstClause 		= 	true;
			session = HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("select e.assetSalesId,e.masterAssetCompanyCodeTbl.assetCompanyCodeDesc,e.masterAssetClassTbl.assetClassDesc,(select a.assetManagementDesc from AssetManagementTbl a where e.assetManagementDesc=a.assetManagementId),e.amount,e.sellingPrice,e.profitAmount,e.lossAmount,e.customerName from AssetSalesTbl e");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append( " where " );
				queryBuf.append(" (UPPER(e.masterAssetCompanyCodeTbl.assetCompanyCodeDesc) like '%"+searchString+"%') or (UPPER(e.masterAssetClassTbl.assetClassDesc) like '%"+searchString+"%') or (UPPER(e.customerName) like '%"+searchString+"%')");
				firstClause 		= 	false;
			}
			switch(sortColumn) {
			case 1:
				queryBuf.append(" order by e.masterAssetCompanyCodeTbl.assetCompanyCodeId "+sortDirection+"");
				break;
				
				case 2:
					queryBuf.append(" order by e.masterAssetCompanyCodeTbl.assetClassDesc"  +sortDirection+"");
					break;
				case 3:
					queryBuf.append(" order by e.masterAssetClassTbl.assetClassId"  +sortDirection+"");
					break;
				case 4:
					queryBuf.append(" order by e.amount "+sortDirection+"");
					break;
				case 5:
					queryBuf.append(" order by e.sellingPrice "+sortDirection+"");
					break;
				case 6:
					queryBuf.append(" order by e.profitAmount "+sortDirection+"");
					break;	
				case 7:
					queryBuf.append(" order by e.lossAmount "+sortDirection+"");
					break;
				case 8:
					queryBuf.append(" order by e.customerName "+sortDirection+"");
					break;
				
				default:
					queryBuf.append(" order by e.assetSalesId asc");
					break;
			}
			String query			=	queryBuf.toString();
			StringBuffer queryBuf1	= 	new StringBuffer("select count(e.assetSalesId) from AssetSalesTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append( " where " );
				queryBuf1.append(" (UPPER(e.masterAssetCompanyCodeTbl.assetCompanyCodeDesc) like '%"+searchString+"%') or (UPPER(e.masterAssetClassTbl.assetClassDesc) like '%"+searchString+"%') or (UPPER(e.customerName) like '%"+searchString+"%')");
				firstClause 		= 	false;
			}
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<AssetSalesTbl>) qry.list();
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

	//displayAssetSale
	@SuppressWarnings("unchecked")
	public ArrayList<AssetSalesTbl> displayAssetSale(int  assetSalesId)	{
				log.info("-----: display Method :-----");
				Session session = null;
				ArrayList<AssetSalesTbl> list 	=	new ArrayList<AssetSalesTbl>();
				try {
					session = HibernateUtil.getSessionFactory().openSession();
					session.beginTransaction();	
					String qry 			= 	"from AssetSalesTbl e where e.assetSalesId='"+assetSalesId+"'";
					
					Query objqry 		= 	session.createQuery(qry);
					System.out.println("-------objqry---------"+objqry);
					list 				=	(ArrayList<AssetSalesTbl>) objqry.list();
					System.out.println("------list-------"+list);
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
	
	//Aravind Asset Transfer report
	public ArrayList getAssetTransferReport(Date fromDate,Date toDate){
		log.info("-----: getCanceledServiceReport DAO Method :-----");
		ArrayList<Object[]> finalList = new ArrayList<Object[]>();
		Date   tDate = null;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try{
			StringBuffer queryBuf = new StringBuffer("select e.masterAssetCompanyCodeTbl.assetCompanyCodeDesc,"
					+"e.masterAssetClassTbl.assetClassDesc,"
					+"(select a.assetManagementDesc from AssetManagementTbl a where e.assetManagementDesc=a.assetManagementId),"
					+"e.senderLocationId.assetLocationDesc,"
					+"e.amount,"
					+"e.receiveLocationId.assetLocationDesc,"
					+"e.generatedDateTime from AssetTransferTbl e ");
					
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" where date(e.generatedDateTime) >= '"+sdf.format(fromDate)+"' and date(e.generatedDateTime) < '"+sdf.format(tDate)+"'");
			}			
			queryBuf.append(" order by e.generatedDateTime ");
			session.beginTransaction();
			finalList = (ArrayList<Object[]>) session.createQuery(queryBuf.toString()).list();
			session.getTransaction().commit();
			log.info("list size-------"+finalList.size());
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
         if(session.isOpen()){session.close();}
		}
		return finalList;
	}
	//searchAssetSaleHistoryReport
	public ArrayList searchAssetSaleHistoryReport(Date fromDate,Date toDate){
		log.info("-----: searchAssetSaleHistoryReport DAO Method :-----");
		ArrayList finalList = new ArrayList();
		SimpleDateFormat sdf = new SimpleDateFormat(util.getDateFormat());	

		Date   tDate = null;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try{
			StringBuffer queryBuf = new StringBuffer("select e.assetSalesId,"
					+ "e.masterAssetCompanyCodeTbl.assetCompanyCodeDesc,"
					+ "e.masterAssetClassTbl.assetClassDesc,"
					+ "(select a.assetManagementDesc from AssetManagementTbl a where e.assetManagementDesc=a.assetManagementId),"
					+ "e.amount,"
					+ "e.sellingPrice,"
					+ "e.profitAmount,"
					+ "e.lossAmount,"
					+ "e.customerName,"
                    + "e.generatedBy,"
					+ "e.generatedDateTime from AssetSalesTbl e ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" where date(e.generatedDateTime) >= '"+sdf.format(fromDate)+"' and date(e.generatedDateTime) < '"+sdf.format(tDate)+"'");
			}			
			session.beginTransaction();
			finalList = (ArrayList)session.createQuery(queryBuf.toString()).list();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
         if(session.isOpen()){session.close();}
		}
		return finalList;
	}

	
}
