package com.cgsl.neura.clinical;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.BookBedTbl;
import com.cgsl.neura.bean.EmpDetailsTbl;
import com.cgsl.neura.bean.EpisodeDetailsTbl;
import com.cgsl.neura.bean.MasterBedTbl;
import com.cgsl.neura.bean.MasterDepartmentTbl;
import com.cgsl.neura.bean.MasterWardTbl;
import com.cgsl.neura.bean.NurseIpInstructionTbl;
import com.cgsl.neura.bean.NurseWorkListVO;
import com.cgsl.neura.bean.NursingNotesTbl;
import com.cgsl.neura.bean.PatientAccessTbl;
import com.cgsl.neura.bean.PatientCareTbl;
import com.cgsl.neura.bean.TurnAroundConsTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
@SuppressWarnings({"unchecked","rawtypes"})

public class NursingNotesDAO {
	Utility util = Utility.getInstance();
	
	
	org.apache.log4j.Logger log 	=	Logger.getLogger(NursingNotesDAO.class);
	public Hashtable getPatientDetails(NursingNotesTbl nurseVo) {  
		
		Hashtable ht 	=	 new Hashtable();
		String patId 	=	 nurseVo.getPatientDetailsTbl().getPatientId();
		Session session 	=  HibernateUtil.getSessionFactory().openSession();
		try{
			boolean patientExist 	=	 util.patientStatus(patId);
			boolean status 			=	 util.getEpisodeStatus(patId);
			if(patientExist){
				if(status){
					ArrayList list 	=	 new ArrayList();
					list 			= 	 util.getEpisodeTypeAndId(patId);
					EpisodeDetailsTbl episode	= new	EpisodeDetailsTbl();
					if(list!=null && list.size()>0){
						for (int i = 0; i < list.size(); i++) {
							Object[] obj=(Object[])list.get(i);
							episode.setEpisodeId(obj[0].toString());
							episode.setEpisodeType(obj[1].toString());
						}
						nurseVo.setEpisodeDetailsTbl(episode);
					}else
						ht.put("EpisodeList","No");
			    	    String eId=episode.getEpisodeId();
			    	    List list1 = new ArrayList();
						list1 = util.getBedDetailsWithDoctor(patId,eId,util.getCurrentServerDate());
						
						MasterDepartmentTbl dept=new MasterDepartmentTbl();
						MasterBedTbl bed = new MasterBedTbl();
						MasterWardTbl ward = new MasterWardTbl();
						EmpDetailsTbl emp	=	new EmpDetailsTbl();
						
						if(list1!=null && list1.size()>0){
							for (int i = 0; i < list1.size(); i++) {
								Object[] ob=( Object[])list1.get(i);
								dept.setDeptId(Integer.parseInt(ob[0].toString()));
								dept.setDepartmentDesc(ob[1].toString());
								bed.setBedId(Integer.parseInt(ob[2].toString()));
								bed.setBedName(ob[3].toString());
								ward.setWardId(Integer.parseInt(ob[4].toString()));
								ward.setWardName(ob[5].toString());
								emp.setEmployeeId(Long.parseLong(ob[6].toString()));
								if(ob[7]!=null){
									emp.setFirstName(ob[7].toString());
								}
								if(ob[8]!=null){
									emp.setMiddleName(ob[8].toString());
								}
								if(ob[9]!=null){
									emp.setLastName(ob[9].toString());
								}
							}
							nurseVo.setMasterDepartmentTbl(dept);
							nurseVo.setMasterBedTbl(bed);
							nurseVo.setMasterWardTbl(ward);
							nurseVo.setEmpDetailsTblByConsultantId(emp);
							ht.put("FormBean",nurseVo);
						}else{
							ht.put("BedList","No");
						}
				}else
					ht.put("EpisodeOpen","No");	
			}else
				ht.put("PatientExist","No");	
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
		         if(session.isOpen()){
			session.close();
		         }
		}		
		return ht;
		
	}
	
	public ArrayList getCareDoneValues( String id,String epid) {
		
		ArrayList list		=	new ArrayList();
		ArrayList listObj	=	null;
		Session session 	=  HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			listObj= (ArrayList)session.createQuery("from PatientCareTbl p  where p.patientDetailsTbl.patientId='"+id+"' and p.episodeDetailsTbl.episodeId='"+epid+"'  and "+util.getDateFunction()+"(careGiveDate)='"+util.getCurrentServerDate()+"' and isCareGiven=1").list();
			
			Iterator it= listObj.iterator();
			while(it.hasNext()){
				PatientCareTbl care=(PatientCareTbl)it.next();
				list.add(care);
			}
			session.getTransaction().commit();
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			listObj= (ArrayList)session.createQuery("from NurseIpInstructionTbl n  where n.patientDetailsTbl.patientId='"+id+"' and n.episodeDetailsTbl.episodeId='"+epid+"'  and n.nurseIpDate='"+util.getCurrentServerDate()+"' and isCareGiven=1").list();
			
			Iterator it1= listObj.iterator();
			while(it1.hasNext()){
				NurseIpInstructionTbl ipIns=(NurseIpInstructionTbl)it1.next();
				list.add(ipIns);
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
		return list;
	}
	
	public ArrayList getCareDueValues(String id,String epid) {
		
		ArrayList list	=	new ArrayList();
		ArrayList list1	=	null;
		Session session = HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();
			list1= (ArrayList)session.createQuery("from NurseIpInstructionTbl n  where n.patientDetailsTbl.patientId='"+id+"' and n.episodeDetailsTbl.episodeId='"+epid+"' and isCareGiven=0 and startDate<='"+util.getCurrentServerDate()+"'").list();
			Iterator it= list1.iterator();
			int i=0;
		   while(it.hasNext()){
			   NurseIpInstructionTbl ipIns=(NurseIpInstructionTbl)it.next();
			   list.add(ipIns);
			   i++;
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
		return list;
   }
	
	public void updateCareDueValues(long id) {	//Changed String to long
		
		Session session = HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();			
			session.createQuery("update NurseIpInstructionTbl set isCareGiven=1,careGiveDate='"+util.getCurrentServerDate()+"' where id="+id).executeUpdate();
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
	}
	public EntityWithPageCount searchCareDuePatients(int nursingId, Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,Integer locId,Date fromDate,Date toDate,String datFormat) {
		
		List screeningList 			= 	null;
		ArrayList finalList			=	null;
		int size = 0;
		SimpleDateFormat sdf						=	new SimpleDateFormat(datFormat);
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try{						
			session.beginTransaction();
			String hql = "select n.id,b.patientDetailsTbl.patientId,b.patientDetailsTbl.firstName, b.patientDetailsTbl.lastName," +
					"b.episodeDetailsTbl.episodeId," +
					"n.masterCareTypeTbl.careDesc,n.description,n.intervals,n.noOfEntries,n.userProfilesTbl.empDetailsTbl.firstName,n.userProfilesTbl.empDetailsTbl.lastName," +
					"n.generatedTime,n.userProfilesTbl.empDetailsTbl.masterTitleTbl.titleDesc,n.careGiveDate,n.instructions,n.routeOfAdm,n.dosage,(select materialDesc from MsMatServiceHeaderSpTbl where materialServiceSpId = n .msMatServiceHeaderSpTbl.materialServiceSpId) from BookBedTbl b,NurseIpInstructionTbl n where b.patientDetailsTbl.patientId=n.patientDetailsTbl.patientId" +							
					" and b.episodeDetailsTbl.episodeId=n.episodeDetailsTbl.episodeId and b.masterBedTbl.nursingCategoryTbl.nursingCategoryAssgnId='"+nursingId+"'and n.isCareGiven='0' and n.isDeleted='0' and n.masterLocationTbl.locationId='"+locId+"'";
			
			StringBuffer queryBuf  				= 	new StringBuffer(hql);
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and n.careGiveDate >= '"+sdf.format(fromDate)+"' and n.careGiveDate <= '"+sdf.format(toDate)+"'");
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and ");
				queryBuf.append(" ((UPPER(b.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(b.patientDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(n.instructions) like '%"+searchString+"%') or (UPPER(n.routeOfAdm) like '%"+searchString+"%') or (UPPER(n.dosage) like '%"+searchString+"%') or (UPPER(n.masterCareTypeTbl.careDesc) like '%"+searchString+"%') or (UPPER(n.userProfilesTbl.empDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(n.userProfilesTbl.empDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(b.episodeDetailsTbl.episodeId) like '%"+searchString+"%')  or (UPPER(b.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(to_char(n.generatedDate)) like '%"+searchString+"%') or (UPPER(n.description) like '%"+searchString+"%') or (UPPER(n.msMatServiceHeaderSpTbl.materialDesc) like '%"+searchString+"%') )");
			}
			switch(sortColumn) {
			case 0:
				String sortD=sortDirection.equals("desc") ? "desc" : "asc";
				queryBuf.append(" order by n.generatedDate "+sortD+"");
				break;
			case 1:
				queryBuf.append(" order by b.patientDetailsTbl.patientId "+sortDirection+"");
				break;
			case 2:
				queryBuf.append(" order by n.masterCareTypeTbl.careDesc "+sortDirection+"");
				break;	
			case 3:
				queryBuf.append(" order by b.patientDetailsTbl.firstName "+sortDirection+"");
				break;
			case 4:
				queryBuf.append(" order by b.episodeDetailsTbl.episodeId "+sortDirection+"");
				break;
			case 5:
				queryBuf.append(" order by n.masterCareTypeTbl.careDesc "+sortDirection+"");
				break;	
			case 6:
				queryBuf.append(" order by n.intervals "+sortDirection+"");
				break;	
			case 7:
				queryBuf.append(" order by n.noOfEntries "+sortDirection+"");
				break;
			case 8:
				queryBuf.append(" order by n.userProfilesTbl.empDetailsTbl.firstName "+sortDirection+"");
				break;
			case 9:
				queryBuf.append(" order by n.description "+sortDirection+"");
				break;
			case 10:
				queryBuf.append(" order by n.instructions "+sortDirection+"");
				break;
			case 11:
				queryBuf.append(" order by n.routeOfAdm "+sortDirection+"");
				break;
			case 12:
				queryBuf.append(" order by n.dosage "+sortDirection+"");
				break;
			case 13:
				queryBuf.append(" order by n.careGiveDate "+sortDirection+"");
				break;
		}
			
			String hql1 = "select count(b.bookingId) from BookBedTbl b,NurseIpInstructionTbl n where b.patientDetailsTbl.patientId=n.patientDetailsTbl.patientId" +							
					" and b.episodeDetailsTbl.episodeId=n.episodeDetailsTbl.episodeId and b.masterBedTbl.nursingCategoryTbl.nursingCategoryAssgnId='"+nursingId+"'and n.isCareGiven='0' and n.isDeleted='0'  and n.masterLocationTbl.locationId='"+locId+"'";
			
			StringBuffer queryBuf1  				= 	new StringBuffer(hql1);
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf1.append(" and n.careGiveDate >= '"+sdf.format(fromDate)+"' and n.careGiveDate <= '"+sdf.format(toDate)+"'");
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(" and ");
				queryBuf1.append(" ((UPPER(b.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(b.patientDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(n.masterCareTypeTbl.careDesc) like '%"+searchString+"%') or (UPPER(n.userProfilesTbl.empDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(n.instructions) like '%"+searchString+"%') or (UPPER(n.routeOfAdm) like '%"+searchString+"%') or (UPPER(n.dosage) like '%"+searchString+"%') or (UPPER(n.userProfilesTbl.empDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(b.episodeDetailsTbl.episodeId) like '%"+searchString+"%')  or (UPPER(b.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(n.description) like '%"+searchString+"%')  or (UPPER(n.msMatServiceHeaderSpTbl.materialDesc) like '%"+searchString+"%') )");
			}
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			String query					=	queryBuf.toString();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List) qry.list();
			Iterator it						=	screeningList.iterator();
			finalList						=	new ArrayList();
			NurseWorkListVO workVo			=	null;
			while(it.hasNext()){
				Object[] obj				=	(Object[])it.next();
				workVo						=	new NurseWorkListVO();
				if(obj[0]!=null){
					workVo.setId(obj[0].toString());
				}
				if(obj[1]!=null){
					workVo.setPatientId(obj[1].toString());
				}
				if(obj[2]!=null){
					workVo.setFirstName(obj[2].toString());
				}
				if(obj[3]!=null){
					workVo.setLastName(obj[3].toString());
				}
				if(obj[4]!=null){
					workVo.setEpisodeId(obj[4].toString());
				}
				if(obj[5]!=null){
					workVo.setDueInst(obj[5].toString());
				}
				if(obj[6]!=null){
					workVo.setUom(obj[6].toString());
				}
				if(obj[7]!=null){
					workVo.setIntervel(obj[7].toString());
				}
				if(obj[8]!=null){
					workVo.setNoOfEntry(obj[8].toString());
				}
				String docName = "";
				if(obj[12]!=null){
					docName = obj[12].toString();//title
				}
				if(obj[9]!=null){
					docName = docName+" "+obj[9].toString();//First Name
				}
				if(obj[10]!=null){
					docName = docName+" "+obj[10].toString();//Last name
				}
				workVo.setInstBy(docName);
				if(obj[11]!=null){
					workVo.setDateNTime((Date)obj[11]);
				}
				if(obj[13]!=null){
					workVo.setCareGiveDate(((Date)obj[13]));
				}
				if(obj[14]!=null){
					workVo.setInstructions(obj[14].toString());
				}
				if(obj[15]!=null){
					workVo.setRouteOfAdm(obj[15].toString());
				}
				if(obj[16]!=null){
					workVo.setDosage(obj[16].toString());
				}
				if(obj[17]!=null){
					workVo.setMaterialDesc(obj[17].toString());
				}
				finalList.add(workVo);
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
		return new EntityWithPageCount(finalList, size);
	}
	
	public EntityWithPageCount searchCareDonePatients(int nursingId, Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,Integer locId,Date fromDate,Date toDate,String datFormat) {
		
		List screeningList 		= 	null;
		int size 				= 	0;
		ArrayList finalList		=	null;
		List screeningListSize  =	null;
		SimpleDateFormat sdf						=	new SimpleDateFormat(datFormat);
		Session session  		=	HibernateUtil.getSessionFactory().openSession();	
		try{					
			session.beginTransaction();
			Date   tDate = null;
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				Calendar cal2					=	Calendar.getInstance();
				cal2.setTime(toDate);
				cal2.add(Calendar.DAY_OF_YEAR, 1);
				tDate=cal2.getTime();
			}
			String hql = "select p.patientDetailsTbl.patientId,pd.firstName,pd.lastName,p.episodeDetailsTbl.episodeId,p.processId, " +
					"c.careDesc, p.InstDesc,p.intervals,p.noOfEntries,p.empDetailsTblByDoctor.employeeId,p.empDetailsTblByNurse.employeeId,p.generatedTime,p.description, p.careGiveDate, p.nurseIpInstructionTbl.instructions,p.nurseIpInstructionTbl.routeOfAdm,p.nurseIpInstructionTbl.dosage,(select materialDesc from MsMatServiceHeaderSpTbl where materialServiceSpId = p.nurseIpInstructionTbl.msMatServiceHeaderSpTbl.materialServiceSpId) " +
					"from PatientCareTbl p,BookBedTbl b,MasterBedTbl mb ,PatientDetailsTbl pd,NursingCategoryAssgnTbl n,MasterCareTypeTbl c " +
					"where mb.bedId = b.masterBedTbl.bedId and c.careId = p.masterCareTypeTbl.careId and pd.patientId = p.patientDetailsTbl.patientId  " +
					" and b.patientDetailsTbl.patientId = p.patientDetailsTbl.patientId and b.episodeDetailsTbl.episodeId = p.episodeDetailsTbl.episodeId" +
					" and n.nursingCategoryAssgnId = mb.nursingCategoryTbl.nursingCategoryAssgnId and b.masterBedTbl.nursingCategoryTbl.nursingCategoryAssgnId='"+nursingId+"' and p.isCareGiven='1' and "+util.getDateFunction()+"(p.startDate)<='"+util.getCurrentServerDate()+"' ";
			
			StringBuffer queryBuf  				= 	new StringBuffer(hql);
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and date(p.careGiveDate) >= '"+sdf.format(fromDate)+"' and date(p.careGiveDate) < '"+sdf.format(tDate)+"'");
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and ");
				queryBuf.append(" ((UPPER(b.patientDetailsTbl.firstName) like '%"+searchString+"%') or"
						+ " (UPPER(b.patientDetailsTbl.lastName) like '%"+searchString+"%') or"
								+ " (UPPER(c.careDesc) like '%"+searchString+"%') or"
									+ " (UPPER(p.processId) like '%"+searchString+"%') or"
										+ " (UPPER(p.empDetailsTblByDoctor.firstName) like '%"+searchString+"%') or"
												+ " (UPPER(p.empDetailsTblByNurse.firstName) like '%"+searchString+"%') or"
														+ " ((b.episodeDetailsTbl.episodeId) like '%"+searchString+"%') or"
																+ " ((b.patientDetailsTbl.patientId) like '%"+searchString+"%') or"
																		+ " (UPPER(p.nurseIpInstructionTbl.instructions) like '%"+searchString+"%') or"
																				+ " (UPPER(p.nurseIpInstructionTbl.routeOfAdm) like '%"+searchString+"%') or"
																					+ " (UPPER(p.nurseIpInstructionTbl.dosage) like '%"+searchString+"%') or"
																					+ " (UPPER(p.description) like '%"+searchString+"%') or"
																					+ " (UPPER(p.nurseIpInstructionTbl.msMatServiceHeaderSpTbl.materialDesc) like '%"+searchString+"%') "
																						+ ")");
			}
			switch(sortColumn) {
				case 0:
					queryBuf.append(" order by p.careGiveDate desc "+sortDirection+"");
					break;
				case 1:
					queryBuf.append(" order by b.patientDetailsTbl.firstName "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by b.episodeDetailsTbl.episodeId "+sortDirection+"");
					break;	
				case 3:
					queryBuf.append(" order by p.processId "+sortDirection+"");
					break;	
				case 4:
					queryBuf.append(" order by c.careDesc "+sortDirection+"");
					break;
				case 6:
					queryBuf.append(" order by p.intervals "+sortDirection+"");
					break;
				case 7:
					queryBuf.append(" order by p.noOfEntries "+sortDirection+"");
					break;
				case 8:
					queryBuf.append(" order by p.empDetailsTblByDoctor.firstName "+sortDirection+"");
					break;
				case 9:
					queryBuf.append(" order by p.empDetailsTblByNurse.firstName "+sortDirection+"");
					break;
				case 11:
					queryBuf.append(" order by p.description "+sortDirection+"");
					break;
				case 12:
					queryBuf.append(" order by p.nurseIpInstructionTbl.instructions "+sortDirection+"");
					break;
				case 13:
					queryBuf.append(" order by p.nurseIpInstructionTbl.routeOfAdm "+sortDirection+"");
					break;
				case 14:
					queryBuf.append(" order by p.nurseIpInstructionTbl.dosage "+sortDirection+"");
					break;
			}
			String hql1 = "select count(b.bookingId) " +
					"from PatientCareTbl p,BookBedTbl b,MasterBedTbl mb ,PatientDetailsTbl pd,NursingCategoryAssgnTbl n,MasterCareTypeTbl c " +
					"where mb.bedId = b.masterBedTbl.bedId and c.careId = p.masterCareTypeTbl.careId and pd.patientId = p.patientDetailsTbl.patientId  " +
					" and b.patientDetailsTbl.patientId = p.patientDetailsTbl.patientId and b.episodeDetailsTbl.episodeId = p.episodeDetailsTbl.episodeId" +
					" and n.nursingCategoryAssgnId = mb.nursingCategoryTbl.nursingCategoryAssgnId and b.masterBedTbl.nursingCategoryTbl.nursingCategoryAssgnId='"+nursingId+"' and p.isCareGiven='1' and "+util.getDateFunction()+"(p.startDate)<='"+util.getCurrentServerDate()+"' ";
			
			StringBuffer queryBuf1  				= 	new StringBuffer(hql1);
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf1.append(" and date(p.careGiveDate) >= '"+sdf.format(fromDate)+"' and date(p.careGiveDate) < '"+sdf.format(tDate)+"'");
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(" and ");
				queryBuf1.append(" ((UPPER(b.patientDetailsTbl.firstName) like '%"+searchString+"%') or"
						+ " (UPPER(b.patientDetailsTbl.lastName) like '%"+searchString+"%') or"
								+ " (UPPER(c.careDesc) like '%"+searchString+"%') or"
									+ " (UPPER(p.processId) like '%"+searchString+"%') or"
										+ " (UPPER(p.empDetailsTblByDoctor.firstName) like '%"+searchString+"%') or"
												+ " (UPPER(p.empDetailsTblByNurse.firstName) like '%"+searchString+"%') or"
														+ " ((b.episodeDetailsTbl.episodeId) like '%"+searchString+"%')  or"
																+ " ((b.patientDetailsTbl.patientId) like '%"+searchString+"%') or"
																+ " (UPPER(p.nurseIpInstructionTbl.instructions) like '%"+searchString+"%') or"
																				+ " (UPPER(p.nurseIpInstructionTbl.routeOfAdm) like '%"+searchString+"%') or"
																					+ " (UPPER(p.nurseIpInstructionTbl.dosage) like '%"+searchString+"%') or"
																					+ " (UPPER(p.description) like '%"+searchString+"%') or"
																					+ " (UPPER(p.nurseIpInstructionTbl.msMatServiceHeaderSpTbl.materialDesc) like '%"+searchString+"%') "
																						+ ")");
			}
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			String query					=	queryBuf.toString();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List) qry.list();
			Iterator it						=	screeningList.iterator();
			finalList						=	new ArrayList();
			NurseWorkListVO workVo			=	null;
			while(it.hasNext()){
				Object[] obj				=	(Object[])it.next();
				workVo						=	new NurseWorkListVO();
				if(obj[0]!=null){
					workVo.setPatientId(obj[0].toString());
				}
				if(obj[1]!=null){
					workVo.setFirstName(obj[1].toString());
				}
				if(obj[2]!=null){
					workVo.setLastName(obj[2].toString());
				}
				if(obj[3]!=null){
					workVo.setEpisodeId(obj[3].toString());
				}
				if(obj[4]!=null){
					workVo.setNurseActId(obj[4].toString());
				}
				if(obj[5]!=null){
					workVo.setDoneInst(obj[5].toString());
				}
				if(obj[6]!=null){
					workVo.setInstDesc(obj[6].toString());
				}
				if(obj[7]!=null){
					workVo.setIntervel(obj[7].toString());
				}
				if(obj[8]!=null){
					workVo.setNoOfEntry(obj[8].toString());
				}
				if(Integer.parseInt(obj[9].toString())==0){
					workVo.setInstBy("");
				}else{
					String name		=	"";
					Object[] empName = (Object[])session.createQuery("select masterTitleTbl.titleDesc,firstName,middleName,lastName from EmpDetailsTbl where employeeId='"+obj[9]+"'").uniqueResult();
					if(empName.length>0 && empName[0]!=null && !empName[0].equals("")){
						name	=	empName[0].toString();
					}
					if(empName.length>1 && empName[1]!=null && !empName[1].equals("")){
						name 	= 	name+" "+empName[1].toString();
					}
					if(empName.length>2 && empName[2]!=null && !empName[2].equals("")){
						name 	= 	name+" "+empName[2].toString();
					}
					if(empName.length>3 && empName[3]!=null && !empName[3].equals("")){
						name 	= 	name+" "+empName[3].toString();
					}
					workVo.setInstBy(name);
				}
				if(Integer.parseInt(obj[10].toString())==0){
					workVo.setUserName("");
				}else{
					String userName		=	"";
					Object[] empName = (Object[])session.createQuery("select masterTitleTbl.titleDesc,firstName,middleName,lastName from EmpDetailsTbl where employeeId='"+obj[10]+"'").uniqueResult();
					if(empName.length>0 && empName[0]!=null && !empName[0].equals("")){
						userName	=	empName[0].toString();
					}
					if(empName.length>1 && empName[1]!=null && !empName[1].equals("")){
						userName 	= 	userName+" "+empName[1].toString();
					}
					if(empName.length>2 && empName[2]!=null && !empName[2].equals("")){
						userName 	= 	userName+" "+empName[2].toString();
					}
					if(empName.length>3 && empName[3]!=null && !empName[3].equals("")){
						userName 	= 	userName+" "+empName[3].toString();
					}
					workVo.setUserName(userName);
				}
				if(obj[11]!=null){
					workVo.setDateNTime((Date)obj[11]);
				}
				if(obj[12]!=null){
					workVo.setEvaluation(obj[12].toString());
				}else{
					workVo.setEvaluation("");
				}
				if(obj[13]!=null){
					workVo.setCareGiveDate((Date)(obj[13]));
				}

				if(obj[14]!=null){
					workVo.setInstructions(obj[14].toString());
				}
				if(obj[15]!=null){
					workVo.setRouteOfAdm(obj[15].toString());
				}
				if(obj[16]!=null){
					workVo.setDosage(obj[16].toString());
				}
				if(obj[17]!=null){
					workVo.setMaterialDesc(obj[17].toString());
				}
				finalList.add(workVo);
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
		return new EntityWithPageCount(finalList, size);
	}
	public EntityWithPageCount searchNurseWL(int nursingId,int floorId,String patId, Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		
		List<Object[]> screeningList 	= 	null;
		int size	=	0;
		Session session  				=	HibernateUtil.getSessionFactory().openSession();		
		try{				
			session.beginTransaction();
			StringBuffer queryBuf  		  		= 	new StringBuffer("select b.episodeDetailsTbl.masterDepartmentTbl.deptId,b.turnAroundNurseTbl.tatNurseId,b.patientDetailsTbl.patientId,b.patientDetailsTbl.masterTitleTbl.titleDesc,b.patientDetailsTbl.firstName,b.patientDetailsTbl.middleName,b.patientDetailsTbl.lastName,b.patientDetailsTbl.dob,b.patientDetailsTbl.masterGenderTbl.genderDesc,b.episodeDetailsTbl.episodeId,b.episodeDetailsTbl.masterDepartmentTbl.departmentDesc,b.episodeDetailsTbl.empDetailsTbl.masterTitleTbl.titleDesc,b.episodeDetailsTbl.empDetailsTbl.firstName,b.episodeDetailsTbl.empDetailsTbl.middleName,b.episodeDetailsTbl.empDetailsTbl.lastName,b.episodeDetailsTbl.empDetailsTbl.qualification,b.episodeDetailsTbl.generatedTime,b.masterBedTbl.bedName,b.masterRateTypeTbl.rateTypeDesc,b.turnAroundNurseTbl.status,b.episodeDetailsTbl.episodeType,b.masterBedTbl.bedId from BookBedTbl b where b.turnAroundNurseTbl.status not in ('Discharge','Ip Transfer')  and b.episodeDetailsTbl.episodeType in ('ipd','dac') and b.cancelFlag=0 "); //,'emg' removed due to not requried in IP wl 
		StringBuffer queryBuf1    			= 	                new StringBuffer("select count(b.bookingId) from BookBedTbl b where b.turnAroundNurseTbl.status not in  ('Discharge','Ip Transfer') and b.episodeDetailsTbl.episodeType in ('ipd','dac') and b.cancelFlag=0 ");
			if(patId!=null && !patId.equals("")){
				queryBuf.append(" and  b.patientDetailsTbl.patientId='"+patId+"' ");
				queryBuf1.append(" and  b.patientDetailsTbl.patientId='"+patId+"' ");
			}
			if(nursingId !=0){
				queryBuf.append(" and b.masterBedTbl.nursingCategoryTbl.masterNursingStationTbl.nursingStationId="+nursingId+" ");
				queryBuf1.append(" and b.masterBedTbl.nursingCategoryTbl.masterNursingStationTbl.nursingStationId="+nursingId+" ");
			}
			if(floorId!=0){
				queryBuf.append(" and  b.masterBedTbl.nursingCategoryTbl.masterFloorTbl.floorId="+floorId+" ");
				queryBuf1.append(" and  b.masterBedTbl.nursingCategoryTbl.masterFloorTbl.floorId="+floorId+" ");
			}
			if(searchString!=null && !searchString.equals("")){ 
				queryBuf.append(" and ((UPPER(b.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(b.patientDetailsTbl.lastName) like '%"+searchString+"%') or " +
						"(UPPER(b.masterRateTypeTbl.rateTypeDesc) like '%"+searchString+"%') or (UPPER(b.turnAroundNurseTbl.status) like '%"+searchString+"%') or" +
								" (UPPER(b.masterBedTbl.bedName) like '%"+searchString+"%') or (UPPER(b.episodeDetailsTbl.episodeId) like '%"+searchString+"%') or (UPPER(b.episodeDetailsTbl.masterDepartmentTbl.departmentDesc) like '%"+searchString+"%') " +
								" or (UPPER(b.patientDetailsTbl.masterGenderTbl.genderDesc) like '%"+searchString+"%') or (UPPER(b.empDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(b.empDetailsTbl.lastName) like '%"+searchString+"%')" +
								" or (UPPER(b.patientDetailsTbl.patientId) like '%"+searchString+"%') )");
				queryBuf1.append(" and ((UPPER(b.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(b.patientDetailsTbl.lastName) like '%"+searchString+"%') or " +
						"(UPPER(b.masterRateTypeTbl.rateTypeDesc) like '%"+searchString+"%') or (UPPER(b.turnAroundNurseTbl.status) like '%"+searchString+"%') or" +
								" (UPPER(b.masterBedTbl.bedName) like '%"+searchString+"%') or (UPPER(b.episodeDetailsTbl.episodeId) like '%"+searchString+"%') or (UPPER(b.episodeDetailsTbl.masterDepartmentTbl.departmentDesc) like '%"+searchString+"%') " +
								" or (UPPER(b.patientDetailsTbl.masterGenderTbl.genderDesc) like '%"+searchString+"%') or (UPPER(b.empDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(b.empDetailsTbl.lastName) like '%"+searchString+"%')" +
								" or (UPPER(b.patientDetailsTbl.patientId) like '%"+searchString+"%'))");
			}
			 // modified for sorting the cloumns (By Anil kumar).
			switch(sortColumn) {
				case 0:
					String sortD=sortDirection.equals("asc") ? "desc" : "asc";
					queryBuf.append(" order by b.turnAroundNurseTbl.tatNurseId "+sortD+"");
					break;
				case 1:
					queryBuf.append(" order by b.patientDetailsTbl.patientId "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by b.patientDetailsTbl.firstName "+sortDirection+"");
					break;
				case 3:
					queryBuf.append(" order by b.patientDetailsTbl.dob "+sortDirection+"");
					break;
				case 4:
					queryBuf.append(" order by b.patientDetailsTbl.masterGenderTbl.genderDesc "+sortDirection+"");
					break;
				case 5:
					queryBuf.append(" order by b.episodeDetailsTbl.episodeId "+sortDirection+"");
					break;
				case 6:
					queryBuf.append(" order by b.episodeDetailsTbl.masterDepartmentTbl.departmentDesc "+sortDirection+"");
					break;
				case 7:
					queryBuf.append(" order by b.empDetailsTbl.firstName "+sortDirection+"");
					break;
				case 8:
					queryBuf.append(" order by b.episodeDetailsTbl.generatedTime "+sortDirection+"");
					break;
				case 9:
					queryBuf.append(" order by b.masterBedTbl.bedName "+sortDirection+"");
					break;
				case 10:
					queryBuf.append(" order by b.masterRateTypeTbl.rateTypeDesc "+sortDirection+"");
					break;
				case 11:
					queryBuf.append(" order by b.turnAroundNurseTbl.status "+sortDirection+"");
					break;	
				case 12:
					queryBuf.append(" order by b.episodeDetailsTbl.generatedTime "+sortDirection+"");
					break;	
			}
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			String query	=	queryBuf.toString();
			Query qry		=	session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList 	= 	(List<Object[]>) qry.list();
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
		return new EntityWithPageCount(screeningList, size);
	}
	
	public EntityWithPageCount searchRecentPatientWLForAllUsers(int userId,int nursingId,int floorId,String patId, Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		
		List<PatientAccessTbl> screeningList 	= 	null;
		int size	=	0;
		Session session  				=	HibernateUtil.getSessionFactory().openSession();		
		try{				
			session.beginTransaction();
			StringBuffer queryBuf  				= 	new StringBuffer("from PatientAccessTbl b where b.bookBedTbl.turnAroundNurseTbl.status not in ('ER CheckOut','Discharge','Ip Transfer') and b.bookBedTbl.episodeDetailsTbl.episodeType in ('ipd','dac','emg') and turnAroundConsTbl.tatId  is null and b.userProfilesTbl.userId="+userId+" ");
			StringBuffer queryBuf1  			= 	new StringBuffer("select count(b.patientAccessId) from PatientAccessTbl b where b.bookBedTbl.turnAroundNurseTbl.status not in ('ER CheckOut','Discharge','Ip Transfer') and b.bookBedTbl.episodeDetailsTbl.episodeType in ('ipd','dac','emg') and b.userProfilesTbl.userId="+userId+" ");
			if(patId!=null && !patId.equals("")){
				queryBuf.append(" and  b.bookBedTbl.patientDetailsTbl.patientId='"+patId+"' ");
				queryBuf1.append(" and  b.bookBedTbl.patientDetailsTbl.patientId='"+patId+"' ");
			}
			if(nursingId !=0){
				queryBuf.append(" and b.bookBedTbl.masterBedTbl.nursingCategoryTbl.masterNursingStationTbl.nursingStationId="+nursingId+" ");
				queryBuf1.append(" and b.bookBedTbl.masterBedTbl.nursingCategoryTbl.masterNursingStationTbl.nursingStationId="+nursingId+" ");
			}
			if(floorId!=0){
				queryBuf.append(" and  b.bookBedTbl.masterBedTbl.nursingCategoryTbl.masterFloorTbl.floorId="+floorId+" ");
				queryBuf1.append(" and  b.bookBedTbl.masterBedTbl.nursingCategoryTbl.masterFloorTbl.floorId="+floorId+" ");
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and ((UPPER(b.bookBedTbl.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(b.bookBedTbl.patientDetailsTbl.lastName) like '%"+searchString+"%') or " +
						"(UPPER(b.bookBedTbl.masterRateTypeTbl.rateTypeDesc) like '%"+searchString+"%') or (UPPER(b.bookBedTbl.turnAroundNurseTbl.status) like '%"+searchString+"%') or" +
								" (UPPER(b.bookBedTbl.masterBedTbl.bedName) like '%"+searchString+"%') or (UPPER(b.bookBedTbl.episodeDetailsTbl.episodeId) like '%"+searchString+"%') or (UPPER(b.bookBedTbl.episodeDetailsTbl.masterDepartmentTbl.departmentDesc) like '%"+searchString+"%') " +
								" or (UPPER(b.bookBedTbl.patientDetailsTbl.masterGenderTbl.genderDesc) like '%"+searchString+"%') or (UPPER(b.bookBedTbl.empDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(b.bookBedTbl.empDetailsTbl.lastName) like '%"+searchString+"%')" +
								"  or (UPPER(b.bookBedTbl.patientDetailsTbl.patientId) like '%"+searchString+"%'))");
				queryBuf1.append(" and ((UPPER(b.bookBedTbl.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(b.bookBedTbl.patientDetailsTbl.lastName) like '%"+searchString+"%') or " +
						"(UPPER(b.bookBedTbl.masterRateTypeTbl.rateTypeDesc) like '%"+searchString+"%') or (UPPER(b.bookBedTbl.turnAroundNurseTbl.status) like '%"+searchString+"%') or" +
								" (UPPER(b.bookBedTbl.masterBedTbl.bedName) like '%"+searchString+"%') or (UPPER(b.bookBedTbl.episodeDetailsTbl.episodeId) like '%"+searchString+"%') or (UPPER(b.bookBedTbl.episodeDetailsTbl.masterDepartmentTbl.departmentDesc) like '%"+searchString+"%') " +
								" or (UPPER(b.bookBedTbl.patientDetailsTbl.masterGenderTbl.genderDesc) like '%"+searchString+"%') or (UPPER(b.bookBedTbl.empDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(b.bookBedTbl.empDetailsTbl.lastName) like '%"+searchString+"%')" +
								"  or (UPPER(b.bookBedTbl.patientDetailsTbl.patientId) like '%"+searchString+"%'))");
			}
			
			switch(sortColumn) {
				case 0:
					String sortD=sortDirection.equals("asc") ? "desc" : "asc";
					queryBuf.append(" order by b.bookBedTbl.turnAroundNurseTbl.tatNurseId "+sortD+"");
					break;
				case 1:
					queryBuf.append(" order by b.bookBedTbl.patientDetailsTbl.patientId "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by b.bookBedTbl.patientDetailsTbl.firstName "+sortDirection+"");
					break;
				case 4:
					queryBuf.append(" order by b.bookBedTbl.patientDetailsTbl.masterGenderTbl.genderDesc "+sortDirection+"");
					break;
				case 5:
					queryBuf.append(" order by b.bookBedTbl.episodeDetailsTbl.episodeId "+sortDirection+"");
					break;
				case 6:
					queryBuf.append(" order by b.bookBedTbl.episodeDetailsTbl.masterDepartmentTbl.departmentDesc "+sortDirection+"");
					break;
				case 7:
					queryBuf.append(" order by b.bookBedTbl.empDetailsTbl.firstName "+sortDirection+"");
					break;
				case 9:
					queryBuf.append(" order by b.bookBedTbl.masterBedTbl.bedName "+sortDirection+"");
					break;
				case 10:
					queryBuf.append(" order by b.bookBedTbl.masterRateTypeTbl.rateTypeDesc "+sortDirection+"");
					break;
				case 11:
					queryBuf.append(" order by b.bookBedTbl.turnAroundNurseTbl.status "+sortDirection+"");
					break;	
				case 12:
					queryBuf.append(" order by b.bookBedTbl.generatedDate "+sortDirection+"");
					break;	
			}
			
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			String query	=	queryBuf.toString();
			Query qry		=	session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList 	= 	(List<PatientAccessTbl>) qry.list();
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
		return new EntityWithPageCount(screeningList, size);
	}
	
	
	public EntityWithPageCount searchERWL(Long pageNo,String requestFrom,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		
		List<BookBedTbl> screeningList 	= 	null;
		int size	=	0;
		StringBuffer queryBuf = new StringBuffer("");
		StringBuffer queryBuf1 = new StringBuffer("");
		Session session  =null;
		try{
			 session  					=	HibernateUtil.getSessionFactory().getCurrentSession();			
			session.beginTransaction();
			if(requestFrom!=null && !requestFrom.equals("") && requestFrom.equals("erCheckOut")){
				//for ER CheckOut WorkList
				queryBuf.append("from BookBedTbl b where b.episodeDetailsTbl.episodeType in ('emg') and b.episodeDetailsTbl.status='open' and  b.turnAroundNurseTbl.status='Secondary Triage' ");
				queryBuf1.append("select count(b.bookingId) from BookBedTbl b where b.episodeDetailsTbl.episodeType in ('emg') and b.episodeDetailsTbl.status='open' and  b.turnAroundNurseTbl.status='Secondary Triage' ");
			}else{
				//For ER WorkList
				queryBuf.append("from BookBedTbl b where b.episodeDetailsTbl.episodeType in ('emg') and b.episodeDetailsTbl.status='open' ");
				queryBuf1.append("select count(b.bookingId) from BookBedTbl b where b.episodeDetailsTbl.episodeType in ('emg') and b.episodeDetailsTbl.status='open'");
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and ((UPPER(b.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(b.patientDetailsTbl.lastName) like '%"+searchString+"%') or " +
						"(UPPER(b.masterRateTypeTbl.rateTypeDesc) like '%"+searchString+"%') or (UPPER(b.turnAroundNurseTbl.status) like '%"+searchString+"%') or" +
								" (UPPER(b.masterBedTbl.bedName) like '%"+searchString+"%') or (UPPER(b.episodeDetailsTbl.episodeId) like '%"+searchString+"%') or (UPPER(b.episodeDetailsTbl.masterDepartmentTbl.departmentDesc) like '%"+searchString+"%') " +
								" or (UPPER(b.patientDetailsTbl.masterGenderTbl.genderDesc) like '%"+searchString+"%') or (UPPER (b.episodeDetailsTbl.empDetailsTbl.masterTitleTbl.titleDesc) like '%"+searchString+"%') or (UPPER(b.episodeDetailsTbl.empDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(b.episodeDetailsTbl.empDetailsTbl.lastName) like '%"+searchString+"%')" +
								" or (UPPER(b.patientDetailsTbl.patientId) like '%"+searchString+"%'))");
				queryBuf1.append(" and ((UPPER(b.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(b.patientDetailsTbl.lastName) like '%"+searchString+"%') or " +
						"(UPPER(b.masterRateTypeTbl.rateTypeDesc) like '%"+searchString+"%') or (UPPER(b.turnAroundNurseTbl.status) like '%"+searchString+"%') or" +
								" (UPPER(b.masterBedTbl.bedName) like '%"+searchString+"%') or (UPPER(b.episodeDetailsTbl.episodeId) like '%"+searchString+"%') or (UPPER(b.episodeDetailsTbl.masterDepartmentTbl.departmentDesc) like '%"+searchString+"%') " +
								" or (UPPER(b.patientDetailsTbl.masterGenderTbl.genderDesc) like '%"+searchString+"%') or (UPPER(b.empDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(b.empDetailsTbl.lastName) like '%"+searchString+"%')" +
								" or (UPPER(b.patientDetailsTbl.patientId) like '%"+searchString+"%'))");
			}
			
			switch(sortColumn) {
				case 0:
					String sortD=sortDirection.equals("asc") ? "desc" : "asc";
					queryBuf.append(" order by b.turnAroundNurseTbl.tatNurseId "+sortD+"");
					break;
				case 1:
					queryBuf.append(" order by b.patientDetailsTbl.patientId "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by b.patientDetailsTbl.firstName "+sortDirection+"");
					break;
				case 4:
					queryBuf.append(" order by b.patientDetailsTbl.masterGenderTbl.genderDesc "+sortDirection+"");
					break;
				case 5:
					queryBuf.append(" order by b.episodeDetailsTbl.episodeId "+sortDirection+"");
					break;
				case 6:
					queryBuf.append(" order by b.episodeDetailsTbl.masterDepartmentTbl.departmentDesc "+sortDirection+"");
					break;
				case 7:
					queryBuf.append(" order by b.empDetailsTbl.firstName "+sortDirection+"");
					break;
				case 9:
					queryBuf.append(" order by b.masterBedTbl.bedName "+sortDirection+"");
					break;
				case 10:
					queryBuf.append(" order by b.masterRateTypeTbl.rateTypeDesc "+sortDirection+"");
					break;
				case 11:
					queryBuf.append(" order by b.turnAroundNurseTbl.status "+sortDirection+"");
					break;	
			}
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			String query	=	queryBuf.toString();
			Query qry		=	session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList 	= 	(List<BookBedTbl>) qry.list();
			session.getTransaction().commit();
		} catch(Exception e) {
			e.printStackTrace();
			log.error(e);
		}
		finally{
			if(session.isOpen()){
				session.close();}
		}
		return new EntityWithPageCount(screeningList, size);
	}
	
	
	public EntityWithPageCount searchErToIpWL(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		
		List<Object[]> screeningList 	= 	null;
		int size						=	0;
		Session session  				=	HibernateUtil.getSessionFactory().openSession();	
		try{					
			session.beginTransaction();
			StringBuffer queryBuf  				= 	new StringBuffer("select b.turnAroundNurseTbl.tatNurseId,b.patientDetailsTbl.patientId," +
					"concat(b.patientDetailsTbl.firstName,concat(' ',b.patientDetailsTbl.lastName))," +
					"b.patientDetailsTbl.dob,b.patientDetailsTbl.masterGenderTbl.genderDesc,b.episodeDetailsTbl.episodeId," +
					"b.episodeDetailsTbl.masterDepartmentTbl.departmentDesc," +
					"concat(b.episodeDetailsTbl.empDetailsTbl.masterTitleTbl.titleDesc,concat(' ',b.episodeDetailsTbl.empDetailsTbl.firstName,concat(' ',b.episodeDetailsTbl.empDetailsTbl.middleName,concat(' ',b.episodeDetailsTbl.empDetailsTbl.lastName))))," +
					"b.generatedDate,b.masterBedTbl.bedName,b.masterRateTypeTbl.rateTypeDesc,b.turnAroundNurseTbl.status,b.episodeDetailsTbl.episodeType,b.masterBedTbl.bedId " +
					"from BookBedTbl b where b.turnAroundNurseTbl.status in ('Ip Transfer') and b.episodeDetailsTbl.episodeType in ('emg') ");
			StringBuffer queryBuf1  			= 	new StringBuffer("select count(b.bookingId) from BookBedTbl b where b.turnAroundNurseTbl.status in ('Ip Transfer') and b.episodeDetailsTbl.episodeType in ('emg') ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and ((UPPER(b.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(b.patientDetailsTbl.lastName) like '%"+searchString+"%') or " +
						"(UPPER(b.masterRateTypeTbl.rateTypeDesc) like '%"+searchString+"%') or (UPPER(b.turnAroundNurseTbl.status) like '%"+searchString+"%') or" +
								" (UPPER(b.masterBedTbl.bedName) like '%"+searchString+"%') or (UPPER(b.episodeDetailsTbl.episodeId) like '%"+searchString+"%') or (UPPER(b.episodeDetailsTbl.masterDepartmentTbl.departmentDesc) like '%"+searchString+"%') " +
								" or (UPPER(b.patientDetailsTbl.masterGenderTbl.genderDesc) like '%"+searchString+"%') or (UPPER(b.empDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(b.empDetailsTbl.middleName) like '%"+searchString+"%') or (UPPER(b.empDetailsTbl.lastName) like '%"+searchString+"%')" +
								"  or (UPPER(b.patientDetailsTbl.patientId) like '%"+searchString+"%'))");
				queryBuf1.append(" and ((UPPER(b.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(b.patientDetailsTbl.lastName) like '%"+searchString+"%') or " +
						"(UPPER(b.masterRateTypeTbl.rateTypeDesc) like '%"+searchString+"%') or (UPPER(b.turnAroundNurseTbl.status) like '%"+searchString+"%') or" +
								" (UPPER(b.masterBedTbl.bedName) like '%"+searchString+"%') or (UPPER(b.episodeDetailsTbl.episodeId) like '%"+searchString+"%') or (UPPER(b.episodeDetailsTbl.masterDepartmentTbl.departmentDesc) like '%"+searchString+"%') " +
								" or (UPPER(b.patientDetailsTbl.masterGenderTbl.genderDesc) like '%"+searchString+"%') or (UPPER(b.empDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(b.empDetailsTbl.middleName) like '%"+searchString+"%') or (UPPER(b.empDetailsTbl.lastName) like '%"+searchString+"%')" +
								" or (UPPER(b.patientDetailsTbl.patientId) like '%"+searchString+"%'))");
			}
			
			switch(sortColumn) {
				case 0:
					String sortD=sortDirection.equals("asc") ? "desc" : "asc";
					queryBuf.append(" order by b.turnAroundNurseTbl.tatNurseId "+sortD+"");
					break;
				case 1:
					queryBuf.append(" order by b.patientDetailsTbl.patientId "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by b.patientDetailsTbl.firstName "+sortDirection+"");
					break;
				case 4:
					queryBuf.append(" order by b.patientDetailsTbl.masterGenderTbl.genderDesc "+sortDirection+"");
					break;
				case 5:
					queryBuf.append(" order by b.episodeDetailsTbl.episodeId "+sortDirection+"");
					break;
				case 6:
					queryBuf.append(" order by b.episodeDetailsTbl.masterDepartmentTbl.departmentDesc "+sortDirection+"");
					break;
				case 7:
					queryBuf.append(" order by b.empDetailsTbl.firstName "+sortDirection+"");
					break;
				case 9:
					queryBuf.append(" order by b.masterBedTbl.bedName "+sortDirection+"");
					break;
				case 10:
					queryBuf.append(" order by b.masterRateTypeTbl.rateTypeDesc "+sortDirection+"");
					break;
				case 11:
					queryBuf.append(" order by b.turnAroundNurseTbl.status "+sortDirection+"");
					break;	
			}
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			String query	=	queryBuf.toString();
			Query qry		=	session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList 	= 	(List<Object[]>) qry.list();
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
		return new EntityWithPageCount(screeningList, size);
	}
	
	
	public EntityWithPageCount searchOPNurseWL(UserProfilesTbl user, Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		
		List<TurnAroundConsTbl> screeningList 		= 	null;
		List<TurnAroundConsTbl> screeningListSize 	= 	null;
		Session session  						=	HibernateUtil.getSessionFactory().openSession();	
		try{					
			session.beginTransaction();
			StringBuffer queryBuf  					= 	new StringBuffer("from TurnAroundConsTbl e where e.episodeServiceRenderedTbl.episodeDetailsTbl.status='open' and (e.episodeDetailsTbl.episodeType in ('proc') or ((e.episodeDetailsTbl.episodeType in ('opd','hlck') and e.episodeServiceRenderedTbl.paymentFlag=1)))");
			
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and ");
				queryBuf.append(" ((UPPER(e.episodeServiceRenderedTbl.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.episodeServiceRenderedTbl.patientDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(e.episodeServiceRenderedTbl.episodeDetailsTbl.episodeId) like '%"+searchString+"%')  or (UPPER(e.status) like '%"+searchString+"%') or (UPPER(e.empDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.masterGenderTbl.genderDesc) like '%"+searchString+"%') or (UPPER(e.episodeServiceRenderedTbl.patientDetailsTbl.patientId) like '%"+searchString+"%'))");
			}
			
			switch(sortColumn) {
				case 0:
					queryBuf.append(" order by e.episodeServiceRenderedTbl.patientDetailsTbl.patientId "+sortDirection+"");
					break;	
				case 1:
					queryBuf.append(" order by e.episodeServiceRenderedTbl.patientDetailsTbl.firstName "+sortDirection+"");
					break;
				case 3:
					queryBuf.append(" order by e.episodeServiceRenderedTbl.patientDetailsTbl.masterGenderTbl.genderDesc "+sortDirection+"");
					break;
				case 4:
					queryBuf.append(" order by e.episodeServiceRenderedTbl.episodeDetailsTbl.episodeId "+sortDirection+"");
					break;	
				case 5:
					queryBuf.append(" order by e.episodeServiceRenderedTbl.episodeDetailsTbl.empDetailsTbl.firstName "+sortDirection+"");
					break;
				case 7:
					queryBuf.append(" order by e.status "+sortDirection+"");
					break;
					
			}
			String query							=	queryBuf.toString();
			screeningListSize						=	session.createQuery(query).list();
			Query qry 								= 	session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList 							= 	(List<TurnAroundConsTbl>) qry.list();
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
		return new EntityWithPageCount(screeningList, screeningListSize.size());
	}
	public String getOtDetails(String episodeId){
		String status="";
		String otStatus = "";
		String otAction = "";
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try{						
			session.beginTransaction();
			List otDetails =	session.createQuery("select status,action from OtWorklistTbl where otShedulingTbl.episodeDetailsTbl.episodeId='"+episodeId+"' and (UPPER(otShedulingTbl.status) !='CANCEL' and "+util.getDateFunction()+"(otShedulingTbl.operationDate)='"+util.getCurrentServerDate()+"')").list();
			session.getTransaction().commit();
			if(otDetails!=null && otDetails.size()>0){
				Iterator itr = otDetails.iterator();
				while(itr.hasNext()){
					Object[] obj = (Object[])itr.next();
					if(obj.length>=1 && obj[0]!=null){
						otStatus = obj[0].toString();
					}else{
						otStatus = "";
					}
					if(obj.length>=2 && obj[1]!=null){
						otAction = obj[1].toString();
					}else{
						otAction = "";
					}
					if(otStatus.equalsIgnoreCase("Check Out/Document Complete")){
						status = otAction;
						break;
					}
				}
			}
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
	         if(session.isOpen()){
	        	 	session.close();
	         }
		}
		return status;
		
	}
	public String getFinanceStatus(String episodeId){
		String status="";
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try{
						
			session.beginTransaction();
			status =	(String)session.createQuery("select  financialDischargeId from FinancialDischargeTbl where episodeDetailsTbl.episodeId='"+episodeId+"'").uniqueResult();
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
		return status;
		
	}
	public void updateMasterBed(int bedId,Session currentSession){  
		
		if(currentSession!=null){
			try{						
				String usql = "update MasterBedTbl set currentStatus='O' where bedId='"+bedId+"'";
				currentSession.createQuery(usql).executeUpdate(); 
			}catch(Exception e){
				currentSession.getTransaction().rollback();
				log.error(e);
			}
		}else{
			Session session = HibernateUtil.getSessionFactory().openSession();
			try{						
				session.beginTransaction();
				String usql					=	"update MasterBedTbl set currentStatus='O' where bedId='"+bedId+"'";
				session.createQuery(usql).executeUpdate(); 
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
		}
	}
	
	public int conformService(String patientId,String episodeId,Session currentSession){  
		
		int  i = 0;	
		if(currentSession!=null){
			try {					
				i =	currentSession.createQuery("update EpisodeServiceRenderedTbl e set e.serviceAvail=1,e.confirmedQty=1 where e.patientDetailsTbl.patientId='"+patientId+"' and e.episodeDetailsTbl.episodeId='"+episodeId+"' and e.deleteFlag=1 and  e.msMatServiceHeaderSpTbl.materialServiceSpId='BEDC000001' ").executeUpdate();
			}catch(Exception e){
				currentSession.getTransaction().rollback();
				log.error(e);
			}
		}else{
			Session session  	=	HibernateUtil.getSessionFactory().openSession();	
			try {					
				session.beginTransaction();
				i =	session.createQuery("update EpisodeServiceRenderedTbl e set e.serviceAvail=1,e.confirmedQty=1 where e.patientDetailsTbl.patientId='"+patientId+"' and e.episodeDetailsTbl.episodeId='"+episodeId+"' and e.deleteFlag=1 and  e.msMatServiceHeaderSpTbl.materialServiceSpId='BEDC000001' ").executeUpdate();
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
		}
		return	i;
	}
	
	public String getNotesDetails(String episodeId){
		
		String status="";
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try{						
			session.beginTransaction();
			List notesList =	session.createSQLQuery("select * from table (quality_indicator_notes('"+episodeId+"'))").list();
			session.getTransaction().commit();
			if(notesList!=null && notesList.size()>0){
				Iterator itr = notesList.iterator();
				while(itr.hasNext()){
					Object[] obj = (Object[])itr.next();
					if(obj!=null && obj.length>=4 && obj[3]!=null && obj[3].toString().trim().equalsIgnoreCase("Pending") ){
						if(status.equals("")){
							status = obj[2].toString();
						}else{
							status = status+"\n"+obj[2].toString();
						}
					}
				}
			}
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
	         if(session.isOpen()){
	        	 	session.close();
	         }
		}
		return status;
		
	}
public EntityWithPageCount searchCareDuePatientsOp(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,Integer locId,Date fromDate,Date toDate,String datFormat) {
		
		List screeningList 			= 	null;
		ArrayList finalList			=	null;
		int size = 0;
		SimpleDateFormat sdf						=	new SimpleDateFormat(datFormat);
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
		}
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try{						
			session.beginTransaction();
			String hql = "select n.id,e.patientDetailsTbl.patientId,e.patientDetailsTbl.firstName,e.patientDetailsTbl.lastName,n.episodeDetailsTbl.episodeId,n.masterCareTypeTbl.careDesc,"
					+ "n.description,n.intervals,n.noOfEntries,n.userProfilesTbl.empDetailsTbl.firstName,n.userProfilesTbl.empDetailsTbl.lastName,"
					+ "n.careGiveDate,n.generatedTime,n.userProfilesTbl.empDetailsTbl.masterTitleTbl.titleDesc,n.masterLocationTbl.locationId,n.instructions,n.routeOfAdm,n.dosage,(select materialDesc from MsMatServiceHeaderSpTbl where materialServiceSpId = n.msMatServiceHeaderSpTbl.materialServiceSpId) "
					+ "from NurseIpInstructionTbl n,EpisodeDetailsTbl e where e.episodeId=n.episodeDetailsTbl.episodeId and e.episodeType in('opd','tc') and n.isCareGiven='0' and n.isDeleted='0' and n.masterLocationTbl.locationId='"+locId+"'";
			
			StringBuffer queryBuf  				= 	new StringBuffer(hql);
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and n.careGiveDate >= '"+sdf.format(fromDate)+"' and n.careGiveDate <= '"+sdf.format(toDate)+"'");
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and ");
				queryBuf.append(" ((UPPER(n.userProfilesTbl.empDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(n.userProfilesTbl.empDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(n.masterCareTypeTbl.careDesc) like '%"+searchString+"%') or (UPPER(n.instructions) like '%"+searchString+"%') or (UPPER(n.routeOfAdm) like '%"+searchString+"%') or (UPPER(n.dosage) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(e.episodeId) like '%"+searchString+"%')  or (UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(to_char(n.generatedDate)) like '%"+searchString+"%') or (UPPER(to_char(n.careGiveDate)) like '%"+searchString+"%') or (UPPER(n.description) like '%"+searchString+"%') or (UPPER(n.msMatServiceHeaderSpTbl.materialDesc) like '%"+searchString+"%') or (UPPER(to_char(n.intervals)) like '%"+searchString+"%') or (UPPER(to_char(n.noOfEntries)) like '%"+searchString+"%'))");
			}
			
			switch(sortColumn) {
				case 0:
					queryBuf.append(" order by e.patientDetailsTbl.patientId,n.masterCareTypeTbl.careDesc,n.careGiveDate "+sortDirection+"");
					break;
				case 1:
					queryBuf.append(" order by e.patientDetailsTbl.patientId "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.patientDetailsTbl.firstName "+sortDirection+"");
					break;
				case 3:
					queryBuf.append(" order by e.episodeId "+sortDirection+"");
					break;
				case 4:
					queryBuf.append(" order by n.masterCareTypeTbl.careDesc "+sortDirection+"");
					break;
				case 6:
					queryBuf.append(" order by n.intervals "+sortDirection+"");
					break;	
				case 7:
					queryBuf.append(" order by n.noOfEntries "+sortDirection+"");
					break;
				case 8:
					queryBuf.append(" order by n.userProfilesTbl.empDetailsTbl.firstName "+sortDirection+"");
					break;
				case 9:
				queryBuf.append(" order by n.description "+sortDirection+"");
				break;
				case 10:
					queryBuf.append(" order by n.instructions "+sortDirection+"");
					break;
				case 11:
					queryBuf.append(" order by n.routeOfAdm "+sortDirection+"");
					break;
				case 12:
					queryBuf.append(" order by n.dosage "+sortDirection+"");
					break;
			}
			String hql1 = "select count(n.id)  from NurseIpInstructionTbl n,EpisodeDetailsTbl e where e.episodeId=n.episodeDetailsTbl.episodeId and e.episodeType in('opd','tc') and n.isCareGiven='0' and n.isDeleted='0'and n.masterLocationTbl.locationId='"+locId+"' ";
			
			StringBuffer queryBuf1  				= 	new StringBuffer(hql1);
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf1.append(" and n.careGiveDate >= '"+sdf.format(fromDate)+"' and n.careGiveDate <= '"+sdf.format(toDate)+"'");
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(" and ");
				queryBuf1.append(" ((UPPER(n.userProfilesTbl.empDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(n.userProfilesTbl.empDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(n.masterCareTypeTbl.careDesc) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(n.instructions) like '%"+searchString+"%') or (UPPER(n.routeOfAdm) like '%"+searchString+"%') or (UPPER(n.dosage) like '%"+searchString+"%') or (UPPER(n.episodeDetailsTbl.episodeId) like '%"+searchString+"%')  or (UPPER(n.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(to_char(n.generatedDate)) like '%"+searchString+"%') or (UPPER(to_char(n.careGiveDate)) like '%"+searchString+"%') or (UPPER(n.description) like '%"+searchString+"%') or (UPPER(n.msMatServiceHeaderSpTbl.materialDesc) like '%"+searchString+"%') or (UPPER(to_char(n.intervals)) like '%"+searchString+"%') or (UPPER(to_char(n.noOfEntries)) like '%"+searchString+"%'))");
			}
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			String query					=	queryBuf.toString();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List) qry.list();
			Iterator it						=	screeningList.iterator();
			finalList						=	new ArrayList();
			NurseWorkListVO workVo			=	null;
			while(it.hasNext()){
				Object[] obj				=	(Object[])it.next();
				workVo						=	new NurseWorkListVO();
				if(obj[0]!=null){
					workVo.setId(obj[0].toString());
				}
				if(obj[1]!=null){
					workVo.setPatientId(obj[1].toString());
				}
				if(obj[2]!=null){
					workVo.setFirstName(obj[2].toString());
				}
				if(obj[3]!=null){
					workVo.setLastName(obj[3].toString());
				}
				if(obj[4]!=null){
					workVo.setEpisodeId(obj[4].toString());
				}
				if(obj[5]!=null){
					workVo.setDueInst(obj[5].toString());
				}
				if(obj[6]!=null){
					workVo.setUom(obj[6].toString());
				}
				if(obj[7]!=null){
					workVo.setIntervel(obj[7].toString());
				}
				if(obj[8]!=null){
					workVo.setNoOfEntry(obj[8].toString());
				}
				String docName = "";
				if(obj[13]!=null){
					docName = obj[13].toString();//title
				}
				if(obj[9]!=null){
					docName = docName+" "+obj[9].toString();//First Name
				}
				if(obj[10]!=null){
					docName = docName+" "+obj[10].toString();//Last name
				}
				workVo.setInstBy(docName);
				if(obj[11]!=null){
					workVo.setCareGiveDate(((Date)obj[11]));
				}if(obj[12]!=null){
					workVo.setDateNTime((Date)obj[12]);
				}
				if(obj[15]!=null){
					workVo.setInstructions(obj[15].toString());
				}
				if(obj[16]!=null){
					workVo.setRouteOfAdm(obj[16].toString());
				}
				if(obj[17]!=null){
					workVo.setDosage(obj[17].toString());
				}
				if(obj[18]!=null){
					workVo.setMaterialDesc(obj[18].toString());
				}
				finalList.add(workVo);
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
		return new EntityWithPageCount(finalList, size);
	}
public EntityWithPageCount searchCareDonePatientsOp(Date fromDate,Date toDate,String datFormat,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,Integer locId) {
	
	List screeningList 		= 	null;
	ArrayList finalList		=	null;
	List screeningListSize   =null;
	Session session  		=	HibernateUtil.getSessionFactory().openSession();	
	Date   tDate = null;
	SimpleDateFormat sdf						=	new SimpleDateFormat(datFormat);
	if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
		Calendar cal2					=	Calendar.getInstance();
		cal2.setTime(toDate);
		cal2.add(Calendar.DAY_OF_YEAR, 1);
		tDate=cal2.getTime();
	}
	try{					
		session.beginTransaction();
		//String hql = "select distinct p.patientDetailsTbl.patientId,p.patientDetailsTbl.firstName,p.patientDetailsTbl.lastName,p.episodeDetailsTbl.episodeId,p.processId,m.careDesc,p.InstDesc,p.intervals,p.noOfEntries,n.userProfilesTbl.empDetailsTbl.masterTitleTbl.titleDesc,n.userProfilesTbl.empDetailsTbl.firstName,n.userProfilesTbl.empDetailsTbl.lastName,p.empDetailsTblByNurse.firstName,p.careGiveDate,p.description,p.instDate from NurseIpInstructionTbl n,PatientCareTbl p,EpisodeDetailsTbl e,MasterCareTypeTbl m,PatientDetailsTbl pd where m.careDesc=p.masterCareTypeTbl.careDesc and e.episodeId=p.episodeDetailsTbl.episodeId and e.episodeType='opd' and pd.patientId=p.patientDetailsTbl.patientId and n.patientDetailsTbl.patientId=p.patientDetailsTbl.patientId   and p.isCareGiven='1' and p.masterLocationTbl.locationId='"+locId+"' ";
		String hql = "select p.patientDetailsTbl.patientId,p.patientDetailsTbl.firstName,p.patientDetailsTbl.lastName,p.episodeDetailsTbl.episodeId,p.processId,p.masterCareTypeTbl.careDesc,p.InstDesc,p.intervals,p.noOfEntries,p.nurseIpInstructionTbl.userProfilesTbl.empDetailsTbl.masterTitleTbl.titleDesc,p.nurseIpInstructionTbl.userProfilesTbl.empDetailsTbl.firstName,p.nurseIpInstructionTbl.userProfilesTbl.empDetailsTbl.lastName,p.empDetailsTblByNurse.firstName,p.careGiveDate,p.description,p.instDate,p.nurseIpInstructionTbl.instructions,p.nurseIpInstructionTbl.routeOfAdm,p.nurseIpInstructionTbl.dosage,(select materialDesc from MsMatServiceHeaderSpTbl where materialServiceSpId = p.nurseIpInstructionTbl.msMatServiceHeaderSpTbl.materialServiceSpId) from PatientCareTbl p where p.masterLocationTbl.locationId='"+locId+"'";
		StringBuffer queryBuf  				= 	new StringBuffer(hql);
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			queryBuf.append(" and date(p.careGiveDate) >= '"+sdf.format(fromDate)+"' and date(p.careGiveDate) <= '"+sdf.format(tDate)+"'");
		}
		if(searchString!=null && !searchString.equals("")){
			queryBuf.append(" and ");
			queryBuf.append(" ((UPPER(p.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(p.patientDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(p.nurseIpInstructionTbl.instructions) like '%"+searchString+"%') or (UPPER(p.nurseIpInstructionTbl.routeOfAdm) like '%"+searchString+"%') or (UPPER(p.nurseIpInstructionTbl.dosage) like '%"+searchString+"%') or (UPPER(p.masterCareTypeTbl.careDesc) like '%"+searchString+"%') or (UPPER(p.nurseIpInstructionTbl.userProfilesTbl.empDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(p.nurseIpInstructionTbl.userProfilesTbl.empDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(p.episodeDetailsTbl.episodeId) like '%"+searchString+"%')  or (UPPER(p.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(to_char(p.careGiveDate)) like '%"+searchString+"%') or (UPPER(p.description) like '%"+searchString+"%') or (UPPER(p.nurseIpInstructionTbl.msMatServiceHeaderSpTbl.materialDesc) like '%"+searchString+"%') or (UPPER(p.processId) like '%"+searchString+"%') or (UPPER(p.InstDesc) like '%"+searchString+"%')"
					+ "  or (UPPER(to_char(p.intervals)) like '%"+searchString+"%') or (UPPER(to_char(p.noOfEntries)) like '%"+searchString+"%') or (UPPER(p.empDetailsTblByNurse.firstName) like '%"+searchString+"%'))");
		}
		switch(sortColumn) {
			case 0:
				queryBuf.append(" order by p.patientDetailsTbl.patientId desc "+sortDirection+"");
				break;
			case 1:
				queryBuf.append(" order by p.patientDetailsTbl.firstName "+sortDirection+"");
				break;
			case 2:
				queryBuf.append(" order by p.episodeDetailsTbl.episodeId "+sortDirection+"");
				break;	
			case 3:
				queryBuf.append(" order by p.processId "+sortDirection+"");
				break;	
			case 4:
				queryBuf.append(" order by p.masterCareTypeTbl.careDesc "+sortDirection+"");
				break;
			case 6:
				queryBuf.append(" order by p.InstDesc "+sortDirection+"");
				break;
			case 7:
				queryBuf.append(" order by p.nurseIpInstructionTbl.instructions "+sortDirection+"");
				break;
			case 8:
				queryBuf.append(" order by p.nurseIpInstructionTbl.routeOfAdm "+sortDirection+"");
				break;
			case 9:
				queryBuf.append(" order by p.nurseIpInstructionTbl.dosage "+sortDirection+"");
				break;
			case 10:
				queryBuf.append(" order by p.intervals "+sortDirection+"");
				break;
			case 11:
				queryBuf.append(" order by p.noOfEntries "+sortDirection+"");
				break;
			case 12:
				queryBuf.append(" order by p.nurseIpInstructionTbl.userProfilesTbl.empDetailsTbl.firstName "+sortDirection+"");
				break;
			case 13:
				queryBuf.append(" order by p.empDetailsTblByNurse.firstName "+sortDirection+"");
				break;
			case 14:
				queryBuf.append(" order by p.careGiveDate "+sortDirection+"");
				break;
			case 15:
				queryBuf.append(" order by p.description "+sortDirection+"");
				break;
				
		}
		String hql1 = "select count(p.episodeDetailsTbl.episodeId) from PatientCareTbl p,EpisodeDetailsTbl e,MasterCareTypeTbl m,PatientDetailsTbl pd where m.careDesc=p.masterCareTypeTbl.careDesc and e.episodeId=p.episodeDetailsTbl.episodeId  and pd.patientId=p.patientDetailsTbl.patientId and   p.masterLocationTbl.locationId='"+locId+"' ";
		
		StringBuffer queryBuf1  				= 	new StringBuffer(hql1);
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			queryBuf1.append(" and date(p.careGiveDate) >= '"+sdf.format(fromDate)+"' and date(p.careGiveDate) <= '"+sdf.format(tDate)+"'");
		}
		if(searchString!=null && !searchString.equals("")){
			queryBuf1.append(" and ");
			queryBuf1.append(" ((UPPER(p.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(p.patientDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(p.nurseIpInstructionTbl.instructions) like '%"+searchString+"%') or (UPPER(p.nurseIpInstructionTbl.routeOfAdm) like '%"+searchString+"%') or (UPPER(p.nurseIpInstructionTbl.dosage) like '%"+searchString+"%') or (UPPER(p.masterCareTypeTbl.careDesc) like '%"+searchString+"%') or (UPPER(p.nurseIpInstructionTbl.userProfilesTbl.empDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(p.nurseIpInstructionTbl.userProfilesTbl.empDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(p.episodeDetailsTbl.episodeId) like '%"+searchString+"%')  or (UPPER(p.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(to_char(p.careGiveDate)) like '%"+searchString+"%') or (UPPER(p.description) like '%"+searchString+"%') or (UPPER(p.nurseIpInstructionTbl.msMatServiceHeaderSpTbl.materialDesc) like '%"+searchString+"%') or (UPPER(p.processId) like '%"+searchString+"%') or (UPPER(p.InstDesc) like '%"+searchString+"%')"
					+ "  or (UPPER(to_char(p.intervals)) like '%"+searchString+"%') or (UPPER(to_char(p.noOfEntries)) like '%"+searchString+"%') or (UPPER(p.empDetailsTblByNurse.firstName) like '%"+searchString+"%'))");
		}
		String query					=	queryBuf.toString();
		screeningListSize=session.createQuery(query).list();
		Query qry = session.createQuery(query).setMaxResults(pageSize);
		qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
		screeningList = (List) qry.list();
		Iterator it						=	screeningList.iterator();
		finalList						=	new ArrayList();
		NurseWorkListVO workVo			=	null;
		while(it.hasNext()){
			Object[] obj				=	(Object[])it.next();
			workVo						=	new NurseWorkListVO();
			if(obj[0]!=null){
				workVo.setPatientId(obj[0].toString());
			}
			if(obj[1]!=null){
				workVo.setFirstName(obj[1].toString());
			}
			if(obj[2]!=null){
				workVo.setLastName(obj[2].toString());
			}
			if(obj[3]!=null){
				workVo.setEpisodeId(obj[3].toString());
			}
			if(obj[4]!=null){
				workVo.setNurseActId(obj[4].toString());
			}
			if(obj[5]!=null){
				workVo.setDoneInst(obj[5].toString());
			}
			if(obj[6]!=null){
				workVo.setInstDesc(obj[6].toString());
			}
			if(obj[7]!=null){
				workVo.setIntervel(obj[7].toString());
			}
			if(obj[8]!=null){
				workVo.setNoOfEntry(obj[8].toString());
			}
			String docName = "";
			if(obj[9]!=null){
				docName = obj[9].toString();//title
			}
			if(obj[9]!=null){
				docName = docName+" "+obj[10].toString();//First Name
			}
			if(obj[10]!=null){
				docName = docName+" "+obj[11].toString();//Last name
			}
			workVo.setInstBy(docName);
			if(obj[11]!=null){
				workVo.setUserName(obj[12].toString());
			}
			if(obj[13]!=null){
				workVo.setDateNTime((Date)obj[13]);
			}
			if(obj[14]!=null){
				workVo.setEvaluation(obj[14].toString());
			}else{
				workVo.setEvaluation("");
			}
			if(obj[15]!=null){
				workVo.setCareDate((Date)obj[15]);
			}else{
				Date date2 = new Date();  
				workVo.setCareDate((Date)date2);
			}

			if(obj[16]!=null){
				workVo.setInstructions(obj[16].toString());
			}
			if(obj[17]!=null){
				workVo.setRouteOfAdm(obj[17].toString());
			}
			if(obj[18]!=null){
				workVo.setDosage(obj[18].toString());
			}
			if(obj[19]!=null){
				workVo.setMaterialDesc(obj[19].toString());
			}
			finalList.add(workVo);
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
	return new EntityWithPageCount(finalList, screeningListSize.size());
}
}
