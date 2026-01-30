package com.cgsl.neura.environmentIncidents;

import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.IncidentDetailsTbl;
import com.cgsl.neura.bean.WorkOrderRequestTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;

public class EnvironmentIncidentsDAO{
	org.apache.log4j.Logger log					=	Logger.getLogger(EnvironmentIncidentsDAO.class); 
	Utility util 								= 	Utility.getInstance();
	@SuppressWarnings("unchecked")
	public EntityWithPageCount search(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		log.info("-----: search IncidentDetailsTbl Method :-----");
		List<IncidentDetailsTbl> screeningList = 	null;
		//int size	=	0;
		Session session = null;
		try{
			boolean firstClause 		= 	true;
			//boolean firstClause1 		= 	true;
			session = HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from IncidentDetailsTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" (UPPER(e.masterIncidentTypeTbl.incidentTypeDesc) like '%"+searchString+"%') or (UPPER(e.incidentTypeCatagoryTbl.incidentTypeCatagoryDesc) like '%"+searchString+"%') or (UPPER(e.descriptionOfIncident) like '%"+searchString+"%') or (UPPER(e.incidentReportedBy) like '%"+searchString+"%') or (UPPER(e.generatedBy) like '%"+searchString+"%') or (UPPER(e.precasionaryMeasuresTakenBy) like '%"+searchString+"%') or (UPPER(e.precasionaryMeasuresTaken) like '%"+searchString+"%') or (UPPER(e.descriptionOfIncident) like '%"+searchString+"%') or (UPPER(e.personResponcible) like '%"+searchString+"%') ");
				firstClause 		= 	false;
			}
			
			switch(sortColumn) {
				case 0:
					queryBuf.append(" order by e.incidentDetailsId "+sortDirection+"");
					break;
				case 1:
					queryBuf.append(" order by e.masterIncidentTypeTbl.incidentTypeDesc "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.incidentTypeCatagoryTbl.incidentTypeCatagoryDesc "+sortDirection+"");
					break;
				case 3:
					queryBuf.append(" order by e.descriptionOfIncident "+sortDirection+"");
					break;	
				case 4:
					queryBuf.append(" order by e.incidentReportedBy "+sortDirection+"");
					break;
				case 5:
					queryBuf.append(" order by e.personResponcible "+sortDirection+"");
					break;
				case 6:
					queryBuf.append(" order by e.precasionaryMeasuresTaken "+sortDirection+"");
					break;	
				case 7:
					queryBuf.append(" order by e.precasionaryMeasuresTakenBy "+sortDirection+"");
					break;
				case 8:
					queryBuf.append(" order by e.dateOfIncident "+sortDirection+"");
					break;	
				case 9:
					queryBuf.append(" order by e.incidentReportedDate "+sortDirection+"");
					break;	
				case 10:
					queryBuf.append(" order by e.generatedBy "+sortDirection+"");
					break;			
				case 11:
					queryBuf.append(" order by e.genDate "+sortDirection+"");
					break;
			}
			/*StringBuffer queryBuf1  		= 	new StringBuffer(" select count(e.deptId) from MasterDepartmentTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(firstClause1 ? " where " : " and ");
				queryBuf1.append(" (UPPER(e.departmentCode) like '%"+searchString+"%') or (UPPER(e.departmentDesc) like '%"+searchString+"%') ");
				firstClause1 		= 	false;
			}
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}*/
			String query	=	queryBuf.toString();
			Query qry		=	session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList 	= 	(List<IncidentDetailsTbl>) qry.list();
			session.getTransaction().commit();
		} catch(Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
			
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return new EntityWithPageCount(screeningList, screeningList.size());
	}
	public EntityWithPageCount searchPhysicalManagement(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		log.info("-----:  searchPhysicalManagement Method :-----");
		List<WorkOrderRequestTbl> screeningList = 	null;
		//int size	=	0;
		Session session = null;
		try{
			boolean firstClause 		= 	true;
			//boolean firstClause1 		= 	true;
			session = HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from WorkOrderRequestTbl e");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");//masterStatusTbl
				queryBuf.append(" (UPPER(to_char(e.workOrderRequestId)) like '%"+searchString+"%') or (UPPER(e.workOrderName) like '%"+searchString+"%') or (UPPER(e.masterLocationTbl.locationDesc) like '%"+searchString+"%') or (UPPER(e.masterBuildingTbl.buildingDesc) like '%"+searchString+"%') or (UPPER(e.masterFloorTbl.floorDesc) like '%"+searchString+"%') or (UPPER(e.masterNursingStationTbl.nursingStationDesc) like '%"+searchString+"%') or (UPPER(e.masterCompanyTbl.companyDesc) like '%"+searchString+"%') or (UPPER(e.masterPriorityTbl.priorityDesc) like '%"+searchString+"%') or (UPPER(e.empDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.description) like '%"+searchString+"%') or (UPPER(e.requestedBy) like '%"+searchString+"%') or (UPPER(e.masterStatusTbl.masterStatusDesc) like '%"+searchString+"%') ");
				firstClause 		= 	false;
			}
			switch(sortColumn) {
				case 0:
				String sortD=sortDirection.equals("asc") ? "desc" : "asc";
				queryBuf.append(" order by e.workOrderRequestId "+sortD+"");
				break;
				case 1:
					queryBuf.append(" order by e.workOrderName "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.requestedBy "+sortDirection+"");
					break;
				case 3:
					queryBuf.append(" order by e.costEstimation "+sortDirection+"");
					break;
				case 4:
					queryBuf.append(" order by e.masterStatusTbl.masterStatusDesc "+sortDirection+"");
					break;	
				case 5:
					queryBuf.append(" order by e.masterFloorTbl.floorDesc "+sortDirection+"");
					break;	
				case 6:
					queryBuf.append(" order by e.masterNursingStationTbl.nursingStationDesc "+sortDirection+"");
					break;	
				case 7:
					queryBuf.append(" order by e.masterBuildingTbl.buildingDesc "+sortDirection+"");
					break;	
				case 8:
					queryBuf.append(" order by e.description "+sortDirection+"");
					break;
				case 9:
					queryBuf.append(" order by e.requestedBy "+sortDirection+"");
					break;
				case 10:
					queryBuf.append(" order by e.generatedBy "+sortDirection+"");
					break;
				case 11:
					queryBuf.append(" order by e.genDate "+sortDirection+"");
					break;
			}
			/*StringBuffer queryBuf1  		= 	new StringBuffer(" select count(e.deptId) from MasterDepartmentTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(firstClause1 ? " where " : " and ");
				queryBuf1.append(" (UPPER(e.departmentCode) like '%"+searchString+"%') or (UPPER(e.departmentDesc) like '%"+searchString+"%') ");
				firstClause1 		= 	false;
			}
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}*/
			String query	=	queryBuf.toString();
			Query qry		=	session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList 	= 	(List<WorkOrderRequestTbl>) qry.list();
			session.getTransaction().commit();
		} catch(Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
			
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return new EntityWithPageCount(screeningList, screeningList.size());
	}
}