package com.cgsl.neura.reports;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.EmpDetailsTbl;
import com.cgsl.neura.bean.FinaldischargeVO;
import com.cgsl.neura.bean.HistoReportBean;
import com.cgsl.neura.bean.LabOrganResultTbl;
import com.cgsl.neura.bean.LabSampleMcTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.Utility;

@SuppressWarnings({"unchecked","rawtypes","unlikely-arg-type"})
public class LabReportsDAO {
	org.apache.log4j.Logger log			=	Logger.getLogger(FrontOfficeReportsDAO.class);
	Utility util						=	Utility.getInstance();
	SimpleDateFormat sdf1			=	new SimpleDateFormat("yyyy-MM-dd");
	public ArrayList searchTestfrequencyreport(Date fromDate,Date toDate,String part1,String part2){
		
		ArrayList finalList	=	 new ArrayList ();
		Session session  			=	HibernateUtil.getSessionFactory().getCurrentSession();	
		try{
			session.beginTransaction();
			SimpleDateFormat sdf  = new SimpleDateFormat("yyyy-MM-dd");
			String S1="";
			String S2="";
			String S3="";
			String S4="";
			if(fromDate!=null && toDate!=null){
				S1		=	sdf.format(fromDate);
				S2		=	sdf.format(toDate);
				S3      =   part1;
				S4      =   part2;
				Query query = session.createSQLQuery("select * from table(Fun_Test_Frequency_Report('"+S1+"','"+S2+"','"+S3+"','"+S4+"'))");
				finalList	=	(ArrayList)query.list();
			}
			}catch(Exception e){
				session.getTransaction().rollback();
				util.printStackTraceMessage(e);
				log.error(e);
			}
			finally {
		     if(session.isOpen()){session.close();}               
			}
			return finalList;
	}
	
	public ArrayList searchTestWiseRegistrationReport(Date fromDate,Date toDate){
		
		ArrayList finalList	=	 new ArrayList ();
		Session session  			=	HibernateUtil.getSessionFactory().getCurrentSession();	
		try{
			session.beginTransaction();
			SimpleDateFormat sdf  = new SimpleDateFormat("yyyy-MM-dd");
			String S1="";
			String S2="";
			if(fromDate!=null && toDate!=null){
				S1		=	sdf.format(fromDate);
				S2		=	sdf.format(toDate);
				Query query = session.createSQLQuery("select * from table(Test_Wise_Registration_Report ('"+S1+"','"+S2+"'))");
				finalList	=	(ArrayList)query.list();
			}
		}catch(Exception e){
			session.getTransaction().rollback();
			util.printStackTraceMessage(e);
			log.error(e);
		}
		finally {
	     if(session.isOpen()){session.close();}               
		}
		return finalList;
	}
	//added by varshini
     public ArrayList searchRepeatTestReport(Date fromDate,Date toDate){
		
		ArrayList finalList	=	 new ArrayList ();
		SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
		Date   tDate = null;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}
		Session session  			=	HibernateUtil.getSessionFactory().getCurrentSession();	
		try{
			session.beginTransaction();
			StringBuffer	queryBuf	=	new StringBuffer("select l.labResultMcTbl.patientDetailsTbl.patientId,l.labResultMcTbl.patientDetailsTbl.firstName,l.labResultMcTbl.patientDetailsTbl.lastName,l.labResultMcTbl.episodeDetailsTbl.episodeId,l.labResultMcTbl.episodeServiceRenderedTbl.orderId,l.labResultMcTbl.episodeServiceRenderedTbl.serviceAlias,l.repeatedTestCount,l.generatedTime,l.reason,l.suggestedBy from LabServiceRepeatedTestTbl l");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" where  l.generatedDate >= '"+sdf.format(fromDate)+"' and l.generatedDate < '"+sdf.format(tDate)+"'");
			}
			Query qry = session.createQuery(queryBuf.toString());
			finalList = (ArrayList) qry.list();
		}catch(Exception e){
			session.getTransaction().rollback();
			util.printStackTraceMessage(e);
			log.error(e);
		}
		finally {
	     if(session.isOpen()){session.close();}               
		}
		return finalList;
	}
     //added by varshini
     public ArrayList  searchTestWiseSampleCollectionReport(Date fromDate,Date toDate){
 		
 		ArrayList finalList	=	 new ArrayList ();
 		SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
 		Date   tDate = null;
 		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
 			Calendar cal2					=	Calendar.getInstance();
 			cal2.setTime(toDate);
 			cal2.add(Calendar.DAY_OF_YEAR, 1);
 			tDate=cal2.getTime();
 		}
 		Session session  			=	HibernateUtil.getSessionFactory().getCurrentSession();	
 		try{
 			session.beginTransaction();
 			
 			StringBuffer	queryBuf	=	new StringBuffer("select l.patientDetailsTbl.patientId,max(l.patientDetailsTbl.firstName), max(l.patientDetailsTbl.lastName),l.episodeDetailsTbl.episodeId,max(l.patientDetailsTbl.masterGenderTbl.genderDesc),max(l.patientDetailsTbl.masterPatientcategoryTbl.patientCategoryDesc),max(l.episodeServiceRenderedTbl.masterDepartmentTbl.departmentDesc),max(l.episodeDetailsTbl.episodeType),max(l.episodeServiceRenderedTbl.generatedTime),"+
 					" max(eps.msCustomerSpTbl.name1),"
 					+ "max(l.timeOfCollection),max(l.episodeServiceRenderedTbl.serviceAlias),max(l.patientDetailsTbl.mobile),l.orderID,l.episodeServiceRenderedTbl.serviceRenderedId from LabSampleMcTbl l left join l.episodeDetailsTbl.episodePayerPlanTbls eps ");
 			
 			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
 				queryBuf.append(" where  eps.activePayer='1' and l.dateOfCollection >= '"+sdf.format(fromDate)+"' and l.dateOfCollection < '"+sdf.format(tDate)+"'group by l.orderID,l.episodeServiceRenderedTbl.serviceRenderedId,"
 						+ "l.patientDetailsTbl.patientId, l.episodeDetailsTbl.episodeId");
 			}
 			Query qry = session.createQuery(queryBuf.toString());
 			finalList = (ArrayList) qry.list();
 		}catch(Exception e){
 			session.getTransaction().rollback();
 			util.printStackTraceMessage(e);
 			log.error(e);
 		}
 		finally {
 	     if(session.isOpen()){session.close();}               
 		}
 		return finalList;
 	}
     public ArrayList searchHistoSampleStatusReport(Date fromDate,Date toDate){
 		
 		ArrayList<LabSampleMcTbl> list					=	new ArrayList();
 		ArrayList<HistoReportBean> flist = new ArrayList<HistoReportBean>();
 		SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());		
 		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
 		SimpleDateFormat sdfdb 	= 	new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS");
 		SimpleDateFormat sdf1 	= 	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
 		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
 			Calendar cal2					=	Calendar.getInstance();
 			cal2.setTime(toDate);
 			cal2.add(Calendar.DAY_OF_YEAR, 1);
 		}	
 		try{
 			session.beginTransaction();
 			StringBuffer queryBuf  		= 	new StringBuffer("from LabSampleMcTbl ls where ls.episodeServiceRenderedTbl.msMatServiceHeaderSpTbl.masterDepartmentTbl.deptId='1222' ");
 			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
 				queryBuf.append(" and "+util.getDateFunction()+"(ls.dateOfCollection) between '"+sdf.format(fromDate)+"' and '"+sdf.format(toDate)+"'");
 			}
 			Query qry = session.createQuery(queryBuf.toString());
 			list = (ArrayList<LabSampleMcTbl>) qry.list();
 			session.getTransaction().commit();
 			
 			HistoReportBean bean = null;
 			for (LabSampleMcTbl samp : list) {
 				bean = new HistoReportBean();
 				if(samp.getPatientDetailsTbl()!=null){
 					bean.setPatientID(samp.getPatientDetailsTbl().getPatientId());
 					bean.setPatientName(samp.getPatientDetailsTbl().getFirstName()+" "+samp.getPatientDetailsTbl().getLastName());
 				}
 				if(samp.getEpisodeDetailsTbl()!=null){
 					bean.setEpisodeID(samp.getEpisodeDetailsTbl().getEpisodeId());
 				}
 				if(samp.getEpisodeServiceRenderedTbl()!=null){
 					bean.setSerivceName(samp.getEpisodeServiceRenderedTbl().getServiceAlias());
 				}
 				if(samp.getOrderID()!=null){
 					bean.setOrderID(samp.getOrderID());
 				}
 				if(samp.getDateOfAck()!=null){
 					bean.setSampleAckDateTime(sdf.format(samp.getDateOfAck()));
 				}
 				try{
 					ArrayList<Object[]> al = getGeneratedDateForHisto(samp.getSampleId());
 					String barlist = "";
 					for (Object[] o : al) {
 						if(barlist.equals("")){
 							barlist = o[0].toString();
 							if(o[1] != null)
 								bean.setBarcodeDateTime(sdf1.format((Date)o[1]));
 							else
 								bean.setBarcodeDateTime("");
 						}else{
 							barlist = barlist +" , "+o[0].toString();
 						}
 					}
 					bean.setBarcodeNo(barlist);
 					
 				}catch(Exception e){
 					e.printStackTrace();
 				}
 				try{
 					ArrayList<Object[]> al = getSubmissionForHisto(samp.getSampleId());
 					
 					for (Object[] o : al) {
 						if(o[0]!=null){
 							if(o[0].toString().equals("Frozen")){
 								Date date =sdfdb.parse(o[1].toString());
 								bean.setFrozen(sdf1.format(date));
 							}else if(o[0].toString().equals("Processing")){
 								Date date =sdfdb.parse(o[1].toString());
 								bean.setProcessing(sdf1.format(date));
 							}else if(o[0].toString().equals("Enbedding/Cutting/St")) {
 								Date date =sdfdb.parse(o[1].toString());
 								bean.setEmbeddingCuttingStaging(sdf1.format(date));
 							}else if(o[0].toString().equals("Submission") && o[2]!=null && !o[2].toString().equals("")){
 								Date date =sdfdb.parse(o[1].toString());
 								bean.setSubmission(sdf1.format(date));
 								bean.setPathologist(o[2].toString());
 								
 								Long employeeId = util.getEmployeeId(o[2].toString());
 								session.beginTransaction();
 								String fullName = "";
 								List<EmpDetailsTbl> empList	= 	session.createQuery("from EmpDetailsTbl e where e.employeeId ='"+employeeId+"'").list();			
 								for (EmpDetailsTbl Empbean : empList) {
 									if(Empbean.getMasterTitleTbl()!=null && Empbean.getMasterTitleTbl().getTitleDesc()!=null){fullName = fullName+" "+Empbean.getMasterTitleTbl().getTitleDesc();}
 									if(Empbean.getFirstName()!=null){fullName = fullName+" "+Empbean.getFirstName();}
 									if(Empbean.getMiddleName()!=null){fullName = fullName+" "+Empbean.getMiddleName();}
 									if(Empbean.getLastName()!=null){fullName = fullName+" "+Empbean.getLastName();}
 								}
 								session.getTransaction().commit();
 								if(fullName != null && !fullName.equals(""))
 									bean.setPathologist(fullName);
 								
 							}else if(o[0].toString().equals("Re-Submission") && o[3]!=null && !o[3].toString().equals("")){
 								Date date =sdfdb.parse(o[1].toString());
 								bean.setReSubmission(sdf1.format(date));
 								bean.setRePathologist(o[3].toString());
 								
 								Long employeeId = util.getEmployeeId(o[3].toString());
 								session.beginTransaction();
 								String fullName = "";
 								List<EmpDetailsTbl> empList	= 	session.createQuery("from EmpDetailsTbl e where e.employeeId ='"+employeeId+"'").list();			
 								for (EmpDetailsTbl Empbean : empList) {
 									if(Empbean.getMasterTitleTbl()!=null && Empbean.getMasterTitleTbl().getTitleDesc()!=null){fullName = fullName+" "+Empbean.getMasterTitleTbl().getTitleDesc();}
 									if(Empbean.getFirstName()!=null){fullName = fullName+" "+Empbean.getFirstName();}
 									if(Empbean.getMiddleName()!=null){fullName = fullName+" "+Empbean.getMiddleName();}
 									if(Empbean.getLastName()!=null){fullName = fullName+" "+Empbean.getLastName();}
 								}
 								session.getTransaction().commit();
 								if(fullName != null && !fullName.equals(""))
 									bean.setRePathologist(fullName);
 								
 							}else if(o[0].toString().equals("Report for Typing")){
 								Date date =sdfdb.parse(o[1].toString());
 								bean.setReportForTyping(sdf1.format(date));
 							}
 						}
 					}
 				}catch(Exception e){
 					e.printStackTrace();
 				}
 				flist.add(bean);
 			} 
 		}catch(Exception e){			
 			util.printStackTraceMessage(e);
 			log.error(e);
 		}
 		finally {
          if(session.isOpen()){session.close();}
 		}
 		return flist;
 	}
 	
 	
 	public ArrayList<Object[]> getGeneratedDateForHisto(Long sampleID){
 		
 		ArrayList<Object[]> list					=	new ArrayList<Object[]>();
 		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
 		try{
 			session.beginTransaction();
 			Query qry = session.createQuery("select  h.sampleGenId,h.generatedTime from LabHistoSampleGenTbl h where h.labSampleMcTbl.sampleId='"+sampleID+"'");
 			list = (ArrayList<Object[]>) qry.list();
 			session.getTransaction().commit();
 		}catch(Exception e){
 			session.getTransaction().rollback();
 			util.printStackTraceMessage(e);
 			log.error(e);
 		}
 		finally {
          if(session.isOpen()){session.close();}
 		}
 		return list;
 	}
 	
 	public ArrayList<Object[]> getSubmissionForHisto(Long sampleID){
 		
 		ArrayList<Object[]> list					=	new ArrayList<Object[]>();
 		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
 		try{
 			session.beginTransaction();
 			Query qry = session.createQuery("select h.pstatus,h.generatedTime,h.submitedTo,h.reSubmitedTo from HistoPStatusTbl h where h.labSampleMcTbl.sampleId='"+sampleID+"'");
 			list = (ArrayList<Object[]>) qry.list();
 			session.getTransaction().commit();
 		}catch(Exception e){
 			session.getTransaction().rollback();
 			util.printStackTraceMessage(e);
 			log.error(e);
 		}
 		finally {
          if(session.isOpen()){session.close();}
 		}
 		return list;
 	}
 	
 	/*end of histo sample report*/
 	
  //*** searchPositiveCultureReport added by Sunayana Mehar ***
 	
	 public ArrayList searchPositiveCultureReport(Date fromDate,Date toDate){
		  
		  ArrayList<LabOrganResultTbl> list			=	new ArrayList<LabOrganResultTbl>();
		  Session session  							=	HibernateUtil.getSessionFactory().getCurrentSession();	
		  SimpleDateFormat sdf						=	new SimpleDateFormat(util.getDateFormat());
		  try{
			  StringBuffer queryBuf  		        =    new StringBuffer("select concat(lor.labResultMcTbl.patientDetailsTbl.firstName,concat(' ',lor.labResultMcTbl.patientDetailsTbl.lastName))," 
									                            +" lor.labResultMcTbl.patientDetailsTbl.patientId,"
																+" lor.labResultMcTbl.episodeDetailsTbl.episodeId,"
																+" lor.labResultMcTbl.episodeServiceRenderedTbl.masterDepartmentTbl.departmentDesc,"
																+" concat(lor.labResultMcTbl.episodeDetailsTbl.empDetailsTbl.firstName,concat(' ',lor.labResultMcTbl.episodeDetailsTbl.empDetailsTbl.lastName)),"
																//+" lor.labResultMcTbl.authorizedBy,"
																+" (select mr.rateTypeDesc from MasterRateTypeTbl mr  where mr.rateTypeId=lor.labResultMcTbl.episodeServiceRenderedTbl.msServicePackRateTbl.masterRateTypeTbl.rateTypeId ),"
																+" lor.labResultMcTbl.episodeServiceRenderedTbl.orderId,"
																+" lor.labResultMcTbl.episodeServiceRenderedTbl.generatedTime,"
																+" lor.labResultMcTbl.generatedTime,"
																+" lor.labResultMcTbl.generatedTime,"
																+" lor.labResultMcTbl.episodeServiceRenderedTbl.serviceAlias," 
																+" lor.masterOrganismTbl.organismDesc,"
																+" lor.masterAntibioticsTbl.antibioticsDesc,"
																+" lor.result,lor.labResultMcTbl.resultId from LabOrganResultTbl lor  where lor.labResultMcTbl.authorization='1' ");
												
			    Calendar cal 	= 	Calendar.getInstance();
				cal.setTime(toDate);
				cal.add(Calendar.DAY_OF_YEAR, 1);
				Date toDate1	=	cal.getTime();
				if(fromDate != null && toDate!=null) {										
					queryBuf.append(" and lor.labResultMcTbl.generatedDate >= "+"'"+sdf.format(fromDate)+"' and lor.labResultMcTbl.generatedDate < "+"'"+sdf.format(toDate1)+"'");
				}
				queryBuf.append(" order by lor.labOrganResultId,lor.labResultMcTbl.resultId,lor.masterOrganismTbl.organismId ");
				session.beginTransaction();
				Query qry = session.createQuery(queryBuf.toString());
				list = (ArrayList<LabOrganResultTbl>) qry.list();
		   }catch(Exception e){
			   util.printStackTraceMessage(e);
			   log.error(e);
			   session.getTransaction().rollback();			
		 }finally{
			  if(session.isOpen()){session.close();}
			  }
        return list;
    }
	 //Added by raunak
	 public ArrayList searchLabSummaryReport(Date fromDate,Date toDate){
 		
 		ArrayList list		=	new ArrayList();
 		SimpleDateFormat sdf =	new SimpleDateFormat(util.getDateFormat());
 		Session session 	 = 	HibernateUtil.getSessionFactory().getCurrentSession();
 		try{
			session.beginTransaction();
			sdf       = new SimpleDateFormat("yyyy-MM-dd");
			String S1 = "";
			String S2 = "";
			if(fromDate!=null && toDate!=null){
				S1		    =	sdf.format(fromDate);
				S2		    =	sdf.format(toDate);
				Query query =   session.createSQLQuery("select * from table(lab_sample_report_new11('"+S1+"','"+S2+"'))"); 
				list	    =	(ArrayList)query.list();
			}
		}catch(Exception e){
			session.getTransaction().rollback();
			util.printStackTraceMessage(e);
			log.error(e);
		}
		finally {
	     if(session.isOpen()){session.close();}               
		}
		return list;
 	}
    //Added By Varshini 
	public ArrayList searchTatReport(Date fromDate,Date toDate){
	 		
	 		ArrayList list				=	new ArrayList();
	 		SimpleDateFormat sdf		=	new SimpleDateFormat(util.getDateFormat());
	 		Session session 	        = 	HibernateUtil.getSessionFactory().getCurrentSession();
	 		try{
				session.beginTransaction();
				sdf       = new SimpleDateFormat("yyyy-MM-dd");
				String S1 ="";
				String S2 ="";
				if(fromDate!=null && toDate!=null){
					S1		    =	sdf.format(fromDate);
					S2		    =	sdf.format(toDate);
					Query query = session.createSQLQuery("select * from table(tat_report('"+S1+"','"+S2+"'))"); 
					list	    =	(ArrayList)query.list();
				}
			}catch(Exception e){
				session.getTransaction().rollback();
				util.printStackTraceMessage(e);
				log.error(e);
			}
			finally {
		     if(session.isOpen()){session.close();}               
			}
			return list;
	 }
	//added by varshini
	public ArrayList getlabscrollReport(Date fromDate,Date toDate){
		
		ArrayList list					=	new ArrayList();
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		SimpleDateFormat sdf2           =	new SimpleDateFormat("yyyy-MM-dd");
		try{
			session.beginTransaction();
			String S1="";
			String S2="";
			if(fromDate!=null && toDate!=null){
				S1		    =	sdf2.format(fromDate);
				S2		    =	sdf2.format(toDate);
				Query query =   session.createSQLQuery(" select * from table (lab_scroll_rpt('"+S1+"','"+S2+"'))");
			   list     	=	(ArrayList)query.list();
			   session.getTransaction().commit();
		}}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
         if(session.isOpen()){session.close();}               
		}
		return list;
	}
	
	//Added By Ashok
@SuppressWarnings({ "rawtypes", "unchecked" })
public ArrayList searchCytoHistoCorrelation(Date fromDate,Date toDate,String deptId1,String deptId2) {

		Session session 			        = 	HibernateUtil.getSessionFactory().openSession();
		FinaldischargeVO finVo = null;
		ArrayList<Object[]> listA	=	new ArrayList<Object[]>();
		ArrayList<Object[]> listB	=	new ArrayList<Object[]>();
		ArrayList 	fnList		=	new		ArrayList();
		try {
			session.beginTransaction();
			SimpleDateFormat sdf  = new SimpleDateFormat("yyyy-MM-dd");
			SimpleDateFormat sdf11  = new SimpleDateFormat("dd-MM-yyyy");
			String S1="";
			String S2="";
			if(fromDate!=null && toDate!=null){
				S1		=	sdf.format(fromDate);
				S2		=	sdf.format(toDate);
			}
			listA = (ArrayList<Object[]>) session  
					.createQuery(" select i.patientDetailsTbl.patientId,i.episodeDetailsTbl.episodeId,i.manualResult,i.resultId,i.generatedDate,i.episodeServiceRenderedTbl.masterDepartmentTbl.departmentDesc,i.labSampleMcTbl.labUniqueVal,i.patientDetailsTbl.firstName,i.patientDetailsTbl.lastName,i.patientDetailsTbl.dob,i.patientDetailsTbl.masterGenderTbl.genderDesc  from LabResultMcTbl i where i.generatedDate>='"+S1+"' and i.generatedDate <= '"+S2+"' and i.episodeServiceRenderedTbl.masterDepartmentTbl.deptId= '"+deptId1+"'").list();
			
			if(listA!=null){
				String patid = "";
					for(Object[] ccObj:listA){
						finVo = new FinaldischargeVO();
						if(ccObj.length>0 &&  ccObj[0]!=null){
							finVo.setPatientId(ccObj[0].toString());
							 patid = ccObj[0].toString();
						}else{
							finVo.setPatientId("");
						}
						if(ccObj.length>1 &&  ccObj[1]!=null){
							finVo.setEpisodeid(ccObj[1].toString());
						}else{
							finVo.setEpisodeid("");
						}
						if(ccObj.length>2 && ccObj[2]!=null){
							String fd = ccObj[2].toString().toLowerCase();
							if(fd.contains("impression")){
								String[] s1 = fd.split("impression");
								
								if(s1!=null && s1[1]!=null && !s1[1].equals("")){
									String s3  = s1[1];
									String s4 = s3.replace(":", "");
									String s5 = s4.replace("'", "");
									String s6 = s5.replace("?", "");
									String s7 = s6.replace("/", "");
									String s8 = s7.replace("<br>", "");
									String s9 = s8.replace("</br>", "");  
									String s10 = s9.replace("<br", "");
									String s11 = s10.replace("<tr height", "");
									String s12 = s11.replace("</tr>", "");
									String s13 = s12.replace("height:", "");
									String s14 = s13.replace("width:", "");
									String s15 = s14.replace("<style>", "");
									String s16 = s15.replace("</span>", "");
									String s17 = s16.replace("<span>", "");
									String s18 = s17.replace("<td>", "");
									String s19 = s18.replace("</td>", "");
									String s20 = s19.replace("<tr>", "");
									String s21 = s20.replace("&nbsp", "");
									String s22 = s21.replace(";", "");
									String s23 = s22.replace("<p>", "");//Ashok for impression filter
									String s24 = s23.replace("</p>", "");
									String s25 = s24.replace("<b>", "");
									String s26 = s25.replace("<font>", "");
									String s27 = s26.replace("<ul>", "");
									String s28 = s27.replace("<li>", "");
									String s29 = s28.replace("<tbody>", "");
									String s30 = s29.replace("text-align center", "");
									String s31 = s30.replace(">", "");
									String s32 = s31.replaceAll("\\r\\n|\\r|\\n"," ");
									finVo.setDescriptionForCyto(s32);
									
							}
						}else{
							finVo.setDescriptionForCyto("");
						}}else{
							finVo.setDescriptionForCyto("");
						}
						if(ccObj.length>3 &&  ccObj[3]!=null){
							finVo.setGender(ccObj[3].toString());
						}else{
							finVo.setGender("");
						}
						if(ccObj.length>4 &&  ccObj[4]!=null){
							finVo.setResultdate(sdf11.format((Date)ccObj[4]));
						}else{
							finVo.setResultdate("");
						}
						if(ccObj.length>5 &&  ccObj[5]!=null){
							finVo.setDeptname(ccObj[5].toString());
						}else{
							finVo.setDeptname("");
						}
						if(ccObj.length>6 &&  ccObj[6]!=null){
							finVo.setCytonumber(ccObj[6].toString());
						}else{
							finVo.setCytonumber("");
						}
						if(ccObj.length>7 &&  ccObj[7]!=null && ccObj.length>8 &&  ccObj[8]!=null){
							finVo.setPatientname(ccObj[7].toString().concat(" ").concat(ccObj[8].toString()));
						}else{
							finVo.setPatientname("");
						}
						if(ccObj.length>9 &&  ccObj[9]!=null){
							String age=util.convertDatetoAge(sdf.format(ccObj[9]));
							finVo.setAge(age);
							//finVo.setAge(sdf1.format((Date)ccObj[9]));
						}else{
							finVo.setAge("");
						}
						if(ccObj.length>10 &&  ccObj[10]!=null){
							finVo.setGender(ccObj[10].toString());
						}else{
							finVo.setGender("");
						}
						if(patid!=null && !patid.equals("") && deptId2!=null && !deptId2.equals("")){
							listB = (ArrayList<Object[]>) session  
									.createQuery(" select i.manualResult,i.labSampleMcTbl.labUniqueVal  from LabResultMcTbl i where i.patientDetailsTbl.patientId='"+patid+"' and i.episodeServiceRenderedTbl.masterDepartmentTbl.deptId= '"+deptId2+"' ").list();
						}
						if(listB!=null && listB.size()>0){
								for(Object[] ccObj1:listB){
									if(ccObj1.length>0 && ccObj1[0]!=null){
										String fd1 = ccObj1[0].toString().toLowerCase();
										if(fd1.contains("impression")){
											String[] s1 = fd1.split("impression");
											
											if(s1!=null && s1[1]!=null && !s1[1].equals("")){
												String s3  = s1[1];
												String s4 = s3.replace(":", "");
												String s5 = s4.replace("'", "");
												String s6 = s5.replace("?", "");
												String s7 = s6.replace("/", "");
												String s8 = s7.replace("<br>", "");
												String s9 = s8.replace("</br>", "");  
												String s10 = s9.replace("<br", "");
												String s11 = s10.replace("<tr height", "");
												String s12 = s11.replace("</tr>", "");
												String s13 = s12.replace("height:", "");
												String s14 = s13.replace("width:", "");
												String s15 = s14.replace("style=", "");
												String s16 = s15.replace("<span", "");
												String s17 = s16.replace("</span>", "");
												String s18 = s17.replace("<td>", "");
												String s19 = s18.replace("</td>", "");
												String s20 = s19.replace("<tr>", "");
												String s21 = s20.replace("&nbsp", "");
												String s22 = s21.replace(";", "");
												String s23 = s22.replace("<p>", "");//Ashok for impression filter
												String s24 = s23.replace("</p>", "");
												String s25 = s24.replace("<b>", "");
												String s26 = s25.replace("<ul>", "");
												String s27 = s26.replace("<li>", "");
												String s28 = s27.replace("<tbody>", "");
												String s29 = s28.replace("<font>", "");
												String s30 = s29.replace("text-align center", "");
												String s31 = s30.replace(">", "");
												String s32 = s31.replaceAll("\\r\\n|\\r|\\n"," ");
												finVo.setDescriptionForHisto(s32);
												
										}
									}else{
										finVo.setDescriptionForHisto("");
									}
								}
								if(ccObj1.length>1 &&  ccObj1[1]!=null){
									finVo.setHistonumber(ccObj1[1].toString());
								}else{
									finVo.setHistonumber("");
								}
							}
						}else{
							finVo.setDescriptionForHisto("");
							finVo.setHistonumber("");
						}
						fnList.add(finVo);
					}
				}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		finally {
	     if(session.isOpen()){
	    	 session.clear();session.close();
	    	 }
		}
		return fnList;
	}
}
