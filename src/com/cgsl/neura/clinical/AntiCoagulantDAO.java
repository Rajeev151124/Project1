package com.cgsl.neura.clinical;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.AntiCoagulantChartTbl;
import com.cgsl.neura.bean.EmpDetailsTbl;
import com.cgsl.neura.bean.EpisodeDetailsTbl;
import com.cgsl.neura.bean.MasterBedTbl;
import com.cgsl.neura.bean.MasterDepartmentTbl;
import com.cgsl.neura.bean.MasterTestTbl;
import com.cgsl.neura.bean.MasterWardTbl;
import com.cgsl.neura.bean.PatientDetailsTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
@SuppressWarnings({"rawtypes","unchecked","unlikely-arg-type"})

public class AntiCoagulantDAO{
			Utility util = Utility.getInstance();
			org.apache.log4j.Logger log	=	Logger.getLogger(AntiCoagulantDAO.class);
	public ArrayList selectFromDb(AntiCoagulantChartTbl antibean) { 
		  	
			ArrayList anticoglist=new ArrayList();	
			Session session = HibernateUtil.getSessionFactory().openSession();
			try {				
				session.beginTransaction();	
				String patId="";
				if(antibean.getPatientDetailsTbl()!=null){
					patId=antibean.getPatientDetailsTbl().getPatientId();
				}
				List list1 =session.createQuery("select b.patientDetailsTbl.patientId,b.episodeDetailsTbl.episodeId,b.masterDepartmentTbl.deptId,b.masterDepartmentTbl.departmentDesc,b.masterBedTbl.bedId,b.masterBedTbl.bedName,b.masterWardTbl.wardId,b.masterWardTbl.wardName ,b.empDetailsTbl.employeeId,b.empDetailsTbl.firstName,b.empDetailsTbl.middleName,b.empDetailsTbl.lastName,r.result ,(select rr.result from LabResultTbl rr where rr.labTestTbl.masterTestTbl.testId=1002) as pt,r.masterTestTbl.testId,i.masterCareTypeTbl.careId from BookBedTbl b,NurseIpInstructionTbl i,LabResultTbl r,LabSampleTbl s,LabTestTbl t where b.patientDetailsTbl.patientId='"+patId+"' and t.masterTestTbl.testId in(1002,1003) and r.patientDetailsTbl.patientId='"+patId+"' and r.episodeDetailsTbl.episodeId=b.episodeDetailsTbl.episodeId and i.masterCareTypeTbl.careId='1010' and i.patientDetailsTbl.patientId='"+patId+"' and i.episodeDetailsTbl.episodeId=b.episodeDetailsTbl.episodeId and s.sampleId=t.labSampleTbl.sampleId  order by r.generatedDate" ).list();
				
				
				MasterDepartmentTbl dept	=	new MasterDepartmentTbl();
				MasterBedTbl bed 			=	new MasterBedTbl();
				MasterWardTbl ward 			= 	new MasterWardTbl();
				EmpDetailsTbl emp			=	new EmpDetailsTbl();
				EpisodeDetailsTbl episode	= 	new EpisodeDetailsTbl();
				PatientDetailsTbl pat 		= 	new PatientDetailsTbl();
				MasterTestTbl testid		= 	new MasterTestTbl();
				if(list1!=null && list1.size()>0){
					for (int i = 0; i < list1.size(); i++) {
						    Object[] ob=( Object[])list1.get(i);
						    pat.setPatientId(ob[0].toString());
						    episode.setEpisodeId(ob[1].toString());
							dept.setDeptId(Integer.parseInt(ob[2].toString()));
							dept.setDepartmentDesc(ob[3].toString());
							bed.setBedId(Integer.parseInt(ob[4].toString()));
							bed.setBedName(ob[5].toString());
							ward.setWardId(Integer.parseInt(ob[6].toString()));
							ward.setWardName(ob[7].toString());
							emp.setEmployeeId(Long.parseLong(ob[8].toString()));
							if(ob[9]!=null){
								emp.setFirstName(ob[9].toString());
							}
							if(ob[10]!=null){
								emp.setMiddleName(ob[10].toString());
							}
							if(ob[11]!=null){
								emp.setLastName(ob[11].toString());
							}
							antibean.setInr(Double.parseDouble(ob[12].toString()));
							if(ob[13]!=null){
								
								antibean.setControl(Integer.parseInt(ob[13].toString()));
							}
							testid.setTestId(Integer.parseInt(ob[14].toString()));
							 
					}
					antibean.setMasterDepartmentTbl(dept);
					antibean.setMasterBedTbl(bed);
					antibean.setMasterWardTbl(ward);
					antibean.setEmpDetailsTblByConsultantId(emp);
					antibean.setPatientDetailsTbl(pat);
					antibean.setEpisodeDetailsTbl(episode);
					antibean.setMasterTestTbl(testid);
					anticoglist.add(antibean);
					list1.clear();
				}
				session.getTransaction().commit();
			 }catch(Exception e){
				session.getTransaction().rollback();
				log.error(e);
			 }
			finally {
		         if(session.isOpen()){
		        	 session.close();
		         }
			}					
		  return anticoglist;	    
	}	
	
	/**
	 * @param fromDate
	 * @param toDate
	 * @return list of patients
	 */
	
	public ArrayList<AntiCoagulantChartTbl> search(Date fromDate,Date toDate){
		ArrayList<AntiCoagulantChartTbl> list=new ArrayList<AntiCoagulantChartTbl>();
		Session session 				= 	null;
		SimpleDateFormat sdf=new SimpleDateFormat("yyyy-MM-dd");
		session  						=	HibernateUtil.getSessionFactory().openSession();	
		try{					
			session.beginTransaction();
			String qry="from AntiCoagulantChartTbl p ";
			if(fromDate!=null && !fromDate.equals("")&& toDate!=null && !toDate.equals("")){
				qry= qry+" where p.createdDate between '"+sdf.format(fromDate)+"' and '"+sdf.format(toDate)+"'";
			}
			qry=qry+ " order by p.antiCoagulantChartId desc"; 
			list=(ArrayList<AntiCoagulantChartTbl>)session.createQuery(qry).list();
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		 }
		finally {
	         if(session.isOpen()){
	        	 session.close();
	         }
		}
		return list;
	}
	
	public boolean getCheckAvailabilityStauts(AntiCoagulantChartTbl bean) {		 
		boolean flag	=	false;
		ArrayList list  =	new ArrayList();
		 Session session = HibernateUtil.getSessionFactory().openSession();
		try	{
			 session.beginTransaction();
			 if(bean.getAntiCoagulantChartId()!=null && !bean.getAntiCoagulantChartId().equals("")){
				 list=(ArrayList)session.createQuery("from AntiCoagulantChartTbl a where a.antiCoagulantChartId!='"+bean.getAntiCoagulantChartId()+"' and inr='"+bean.getInr()+"' and control='"+bean.getControl()+"' and drug='"+bean.getDrug()+"' and a.empDetailsTblByDoctorOrderedId.employeeId='"+bean.getEmpDetailsTblByDoctorOrderedId().getEmployeeId()+"'and doseGiven='"+bean.getDoseGiven()+"'").list();
			 }else {
			 	 list=(ArrayList)session.createQuery("from AntiCoagulantChartTbl a where inr='"+bean.getInr()+"' and control='"+bean.getControl()+"' and drug='"+bean.getDrug()+"' and a.empDetailsTblByDoctorOrderedId.employeeId='"+bean.getEmpDetailsTblByDoctorOrderedId().getEmployeeId()+"'and doseGiven='"+bean.getDoseGiven()+"'").list();
			 }
		     if(list.size()!=0 && list.size()>0) {
				 flag=true;			 
			 }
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
		return flag;
	} 
	
	public EntityWithPageCount searchAC(Date fromDate,Date toDate,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		
		SimpleDateFormat sdf				=	new SimpleDateFormat("yyyy-MM-dd");
		List<AntiCoagulantChartTbl> screeningList = 	null;
		List<AntiCoagulantChartTbl> screeningListSize = 	null;
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		boolean firstClause 		= 	true;	
		try{								
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from AntiCoagulantChartTbl e ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" where (e.createdDate between '"+sdf.format(fromDate)+"' and '"+sdf.format(toDate)+"')");
			    firstClause 		= 	false;
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" ((UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.middleName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.episodeId) like '%"+searchString+"%') or (UPPER(e.masterDepartmentTbl.departmentDesc) like '%"+searchString+"%') or (UPPER(e.masterWardTbl.wardName) like '%"+searchString+"%') or (UPPER(e.masterBedTbl.bedName) like '%"+searchString+"%') or (UPPER(e.empDetailsTblByConsultantId.firstName) like '%"+searchString+"%') or (UPPER(e.empDetailsTblByConsultantId.middleName) like '%"+searchString+"%') or (UPPER(e.empDetailsTblByConsultantId.lastName) like '%"+searchString+"%') or (UPPER(e.control) like '%"+searchString+"%') or (UPPER(e.inr) like '%"+searchString+"%') or (UPPER(e.drug) like '%"+searchString+"%') or (UPPER(e.doseOrder) like '%"+searchString+"%') or (UPPER(e.empDetailsTblByDoctorOrderedId.firstName) like '%"+searchString+"%') or (UPPER(e.createdTime) like '%"+searchString+"%') or (UPPER(e.antiCoagulantChartId) like '%"+searchString+"%'))");
				firstClause 		= 	false;
			}
			
			switch(sortColumn) {
				case 0:
					queryBuf.append(" order by e.antiCoagulantChartId "+sortDirection+"");
					break;
				case 1:
					queryBuf.append(" order by e.patientDetailsTbl.patientId "+sortDirection+"");
					break;
				case 4:
					queryBuf.append(" order by e.masterDepartmentTbl.departmentDesc "+sortDirection+"");
					break;
				case 5:
					queryBuf.append(" order by e.masterWardTbl.wardName "+sortDirection+"");
					break;	
				case 13:
					queryBuf.append(" order by e.createdDate "+sortDirection+"");
					break;	
			}
			String query			=	queryBuf.toString();
			
			screeningListSize=session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<AntiCoagulantChartTbl>) qry.list();
			session.getTransaction().commit();
		}catch(Exception e){
	    	session.getTransaction().rollback();
	    	log.error(e);
	    }
	    finally {
	        if(session.isOpen()){
	    	session.close();
	        }
	    }
		return new EntityWithPageCount(screeningList, screeningListSize.size());
	}
	
 }