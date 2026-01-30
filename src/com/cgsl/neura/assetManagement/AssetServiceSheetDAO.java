package com.cgsl.neura.assetManagement;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.AssetServiceSheetTbl;
import com.cgsl.neura.environmentIncidents.InfectionMonitoringDAO;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;

public class AssetServiceSheetDAO {
	
		org.apache.log4j.Logger log	=	Logger.getLogger(InfectionMonitoringDAO.class);
		Utility util = Utility.getInstance();
		SimpleDateFormat sdf = new SimpleDateFormat(util.getDateFormat());
		
		@SuppressWarnings("unchecked")
		public EntityWithPageCount search(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
			log.info("-----: search Method :-----");
			Session session = null;
			List<AssetServiceSheetTbl> screeningList = 	null;
			int size = 0;
			try{
				boolean firstClause 		= 	true;
				session = HibernateUtil.getSessionFactory().openSession();			
				session.beginTransaction();
				StringBuffer queryBuf  		= 	new StringBuffer("from AssetServiceSheetTbl e ");
				if(searchString!=null && !searchString.equals("")){
					queryBuf.append( " where " );
					//queryBuf.append(firstClause ? " where " : " and ");
					queryBuf.append("(UPPER(e.masterAssetCompanyCodeTbl.assetCompanyCodeDesc) like '%"+searchString+"%')  or (UPPER(e.serviceName) like '%"+searchString+"%') or (UPPER(e.mailId) like '%"+searchString+"%') ");
					//queryBuf.append ("(UPPER(e.masterAssetCompanyCodeTbl.assetCompanyCodeDesc) like '%"+searchString+"%') or (UPPER(e.masterAssetClassTbl.assetClassDesc) like '%"+searchString+"%') or (UPPER(e.mailId) like '%"+searchString+"%')");
					//firstClause 		= 	false;
				}
				switch(sortColumn) {
				 
					case 1: 
						queryBuf.append(" order by e.masterAssetCompanyCodeTbl.assetCompanyCodeDesc "+sortDirection+"");
						break;
					case 2:
						queryBuf.append(" order by e.serviceName "+sortDirection+""); //assetAcquisitionDesc
						break;
					case 3:
						queryBuf.append(" order by e.warranty year  "+sortDirection+"");
						break;
					case 4:
						queryBuf.append(" order by e.warranty month  "+sortDirection+"");
						break;
					case 5:
						queryBuf.append(" order by e.serviceStartDate  "+sortDirection+"");
						break;
					case 6:
						queryBuf.append(" order by e.serviceEndDate  "+sortDirection+"");
						break;
					case 7:
						queryBuf.append(" order by e.serviceName  "+sortDirection+"");
						break;
					case 8:
						queryBuf.append(" order by e.mailId  "+sortDirection+"");
						break;
					case 9:
						queryBuf.append(" order by e.contactNumber  "+sortDirection+"");
						break;
					default:
						queryBuf.append(" order by e.assetServiceSheetid  asc");
						break;
				}
				String query			=	queryBuf.toString();
				StringBuffer queryBuf1	= 	new StringBuffer("select count(e.masterAssetCompanyCodeTbl.assetCompanyCodeDesc) from AssetServiceSheetTbl e ");
				if(searchString!=null && !searchString.equals("")){
					queryBuf.append( " where " );
					//queryBuf1.append(firstClause ? " where " : " and ");
					//queryBuf.append("where (UPPER(e.assetServiceSheetid) like '%"+searchString+"%') or (UPPER(e.assetAcquisitionDesc) like '%"+searchString+"%') or (UPPER(e.warranty) like '%"+searchString+"%')  or (UPPER(e.serviceStartDate) like '%"+searchString+"%')or (UPPER(e.serviceEndDate) like '%"+searchString+"%') or (UPPER(e.serviceName) like '%"+searchString+"%') or (UPPER(e.mailId) like '%"+searchString+"%') or (UPPER(e.contactNumber) like '%"+searchString+"%') ");
					//queryBuf.append ("(UPPER(e.masterAssetCompanyCodeTbl.assetCompanyCodeDesc) like '%"+searchString+"%') or (UPPER(e.masterAssetClassTbl.assetClassDesc) like '%"+searchString+"%') or (UPPER(e.mailId) like '%"+searchString+"%')");
					queryBuf.append("(UPPER(e.masterAssetCompanyCodeTbl.assetCompanyCodeDesc) like '%"+searchString+"%')  or (UPPER(e.serviceName) like '%"+searchString+"%') or (UPPER(e.mailId) like '%"+searchString+"%') ");

					//firstClause 		= 	false;
				}
				Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
				if(listSize!=null){
					size	=	listSize.intValue();
				}
				Query qry = session.createQuery(query).setMaxResults(pageSize);
				qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
				screeningList = (List<AssetServiceSheetTbl>) qry.list();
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
	
//display
		public ArrayList<AssetServiceSheetTbl> display(int assetServiceSheetid)	{
			log.info("-----: display Method :-----");
			Session session = null;
			ArrayList<AssetServiceSheetTbl> list 	=	new ArrayList<AssetServiceSheetTbl>();
			try {
				session = HibernateUtil.getSessionFactory().openSession();
				session.beginTransaction();	
				//String assetservicesheetid = null;
				String qry 			= 	"from AssetServiceSheetTbl e where e.assetServiceSheetid='"+assetServiceSheetid+"'";
				
				Query objqry 		= 	session.createQuery(qry);
				System.out.println("-------objqry---------"+objqry);
				list 				=	(ArrayList<AssetServiceSheetTbl>) objqry.list();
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
		
		
		
	}

	

		

	



	

