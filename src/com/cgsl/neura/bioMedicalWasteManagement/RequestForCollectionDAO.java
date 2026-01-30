package com.cgsl.neura.bioMedicalWasteManagement;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.BMWDispensingTbl;
import com.cgsl.neura.bean.BMWFloorwiseHeaderTbl;
import com.cgsl.neura.bean.BMWFloorwiseItemTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;

public class RequestForCollectionDAO {
	org.apache.log4j.Logger log	=	Logger.getLogger(RequestForCollectionDAO.class);
Utility util = new Utility();

@SuppressWarnings("unchecked")
	public EntityWithPageCount search(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		
		List<BMWFloorwiseHeaderTbl> screeningList = 	null;
		List screeningListSize 		 = 	null;
		int size	=	0;
		Session session							=	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			//StringBuffer queryBuf  		= 	new StringBuffer("from BMWFloorwiseHeaderTbl e where e.cancelFlag='0' and e.acknowledgedFlag= '0'  ");			
			StringBuffer queryBuf  		= 	new StringBuffer("from BMWFloorwiseHeaderTbl e where e.acknowledgedFlag is not null  ");			
			
			if(searchString!=null && !searchString.equals("")){
				 queryBuf.append(" and (UPPER(to_char(e.bmwId)) like '%" + searchString + "%' ");
				 queryBuf.append(" or UPPER(e.masterFloorTbl.floorDesc) like '%" + searchString + "%' ");
				 queryBuf.append(" or UPPER(e.masterNursingStationTbl.nursingStationDesc) like '%" + searchString + "%' ");
				 queryBuf.append(" or UPPER(e.generatedBy) like '%" + searchString + "%') ");
				 queryBuf.append(" or UPPER(e.acknowledgedFlag) like '%" + searchString + "%') ");			 
				
			}				
			switch(sortColumn) {
		    case 0:
		        queryBuf.append(" order by e.generatedDateTime DESC"); // Sort by latest date
		        break;
		    case 1:
		        queryBuf.append(" order by e.masterFloorTbl.floorDesc "+sortDirection);
		        break;
		    case 2:
		        queryBuf.append(" order by e.generatedBy "+sortDirection);
		        break;
		    default:
		        queryBuf.append(" order by e.bmwId "+sortDirection);
		        break;
		}
	
			StringBuffer queryBuf1  		= 	new StringBuffer(" select count(e.bmwId) from BMWFloorwiseHeaderTbl e where e.cancelFlag='0'");			 
			if(searchString!=null && !searchString.equals("")){
				//queryBuf1.append("and(UPPER(to_char(e.bmwId)) like '%"+searchString+"%') or (UPPER(e.masterFloorTbl.floorDesc) like '%"+searchString+"%') or (UPPER(e.generatedBy) like '%"+searchString+"%')");			
				 queryBuf1.append(" and (UPPER(to_char(e.bmwId)) like '%" + searchString + "%' ");
				 queryBuf1.append(" or UPPER(e.masterFloorTbl.floorDesc) like '%" + searchString + "%' ");
				 queryBuf1.append(" or UPPER(e.masterNursingStationTbl.nursingStationDesc) like '%" + searchString + "%' ");
				 queryBuf1.append(" or UPPER(e.generatedBy) like '%" + searchString + "%') ");
			}
			
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize != null){
				size	=	listSize.intValue();
			}
			String query	=	queryBuf.toString();
			screeningListSize=session.createQuery(query).list();
			Query qry		=	session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList 	= 	(List<BMWFloorwiseHeaderTbl>) qry.list();
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
	     }finally{
			if(session.isOpen()){
				session.close();
			}
	     }
		return new EntityWithPageCount(screeningList,screeningListSize.size());
	}

	@SuppressWarnings("unchecked")
	public ArrayList<BMWFloorwiseItemTbl> display(int bmwId)	{
		
		Session session = null;
		ArrayList<BMWFloorwiseItemTbl> list 	=	new ArrayList<BMWFloorwiseItemTbl>();
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();	
			//String qry 			= 	"from BMWFloorwiseItemTbl e where e.bmwFloorwiseHeaderTbl.bmwId='"+bmwId+"' and e.deleteFlag='0' ";
			String qry 			= 	"from BMWFloorwiseItemTbl e where e.bmwFloorwiseHeaderTbl.bmwId='"+bmwId+"'";
			Query objqry 		= 	session.createQuery(qry);
			list 				=	(ArrayList<BMWFloorwiseItemTbl>) objqry.list();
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
	@SuppressWarnings("unchecked")
	public ArrayList<BMWDispensingTbl> getList(Integer pickId,HttpServletRequest req)	{
		
		Session session = null;
		ArrayList<BMWDispensingTbl> list 	=	new ArrayList<BMWDispensingTbl>();
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();	
			String qry 			= 	"from BMWDispensingTbl e where e.dispencePick='"+pickId+"'";
			Query objqry 		= 	session.createQuery(qry);
			list 				=	(ArrayList<BMWDispensingTbl>) objqry.list();
			req.setAttribute("pickIdlist", list);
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
