package com.cgsl.neura.clinical;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

import javax.servlet.http.HttpServletRequest;

import org.apache.log4j.Logger;
import org.hibernate.Session;

import com.cgsl.neura.bean.AssignParametersTbl;
import com.cgsl.neura.bean.BloodBagTestTbl;
import com.cgsl.neura.bean.BookBedTbl;
import com.cgsl.neura.bean.CashierWorkListVO;
import com.cgsl.neura.bean.DiscountHeaderTbl;
import com.cgsl.neura.bean.EpisodeDetailsTbl;
import com.cgsl.neura.bean.EpisodePayerPlanTbl;
import com.cgsl.neura.bean.EpisodeServiceRenderedTbl;
import com.cgsl.neura.bean.LabResultTbl;
import com.cgsl.neura.bean.LabSampleTbl;
import com.cgsl.neura.bean.LabTestTbl;
import com.cgsl.neura.bean.LabUploadImagesTbl;
import com.cgsl.neura.bean.MasterGenderTbl;
import com.cgsl.neura.bean.MasterTestTbl;
import com.cgsl.neura.bean.MasterTestgroupTbl;
import com.cgsl.neura.bean.MasterTestgroupTestTbl;
import com.cgsl.neura.bean.MasterVendorTbl;
import com.cgsl.neura.bean.ParametersValueTbl;
import com.cgsl.neura.bean.PatientDetailsTbl;
import com.cgsl.neura.bean.PatientPaymentApportionmentTbl;
import com.cgsl.neura.bean.RefundHeaderTbl;
import com.cgsl.neura.bean.SampleCollectionSearchInputVO;
import com.cgsl.neura.bean.SampleCollectionSearchOutputVO;
import com.cgsl.neura.bean.SaveAcknowledgeSampleVO;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.dao.UtilityDAO;
import com.cgsl.neura.login.ExpiryDateCheck;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.Utility;
//import com.cgsl.neura.bean.MsLaboratorySpTbl;

/**
 * Nov 26, 2012
 * @author anil.kumar
 * @version
 */
@SuppressWarnings({"unchecked","unlikely-arg-type","rawtypes","static-access"})

public class LabDAO {
	Utility util 					= 	Utility.getInstance();
	UtilityDAO udao 				= 	 UtilityDAO.getInstance();
	org.apache.log4j.Logger log		=	Logger.getLogger(LabDAO.class);
	//START OF LAB SAMPLE COLLECTION METHODS
	
	/**
	 * @param inputVO
	 * @param request
	 * @return list
	 */
	public ArrayList sampleSearchPending(SampleCollectionSearchInputVO inputVO,HttpServletRequest request) {
		
		
		ArrayList list 				= 	new ArrayList();
		Session session 			=	HibernateUtil.getSessionFactory().openSession();
		try {
			SimpleDateFormat sdf	=	new SimpleDateFormat(util.getDateFormat());
			SimpleDateFormat sdf1	=	new SimpleDateFormat("dd/MM/yyyy");
			String patientID 		= 	inputVO.getPatientID();
			String dateFrom 		= 	sdf.format(sdf1.parse(inputVO.getDateFrom()));
			String dateTo 			= 	sdf.format(sdf1.parse(inputVO.getDateTo()));
			String testID 			= 	inputVO.getTestID();
			String episodeType		=	inputVO.getEpisodeType();
			String deptId			=	inputVO.getDeptId();
			session.beginTransaction();
			ArrayList epList		=	new ArrayList();
			ArrayList bList			=	new ArrayList();
			String query 			= 	"";
			String query1			=	"";
			
			query					=	"from EpisodeServiceRenderedTbl e where e.serviceAvail=0 and e.masterMaterialGroupSpTbl.materialGroupSpId=29 and e.deleteFlag=1 and e.serviceRenderedId not in "+
					                    "(select l.episodeServiceRenderedTbl.serviceRenderedId from LabSampleTbl l where l.patientDetailsTbl.patientId=e.patientDetailsTbl.patientId and l.isRejected!=1)";
			if(!episodeType.equals("")){
				query				= query+" and  e.episodeDetailsTbl.episodeType='" + episodeType + "'";
				
			}
			if (!patientID.equals("")){
				query 							= query + " and e.patientDetailsTbl.patientId='" + patientID + "'";
			}
			if (!deptId.equals("")){
				
				query 							= query + " and e.masterDepartmentTbl.deptId='" + deptId + "'";
			}
			if (!dateFrom.equals("")) {
				query 				=	query+ " and "+util.getDateFunction()+"(e.generatedDate) between '"+ dateFrom	+ "' and '"	+ dateTo+ "'";
			}
			if (!testID.equals("")) {
				  query 			=	query+ " and e.msMatServiceHeaderSpTbl.materialServiceSpId in (select t.msMatServiceHeaderSpTbl.materialServiceSpId from MasterTestTbl t where t.testId="+ testID+ ") or"+
						                    " e.msMatServiceHeaderSpTbl.materialServiceSpId in  (select tg.msMatServiceHeaderSpTbl.materialServiceSpId from MasterTestgroupTbl tg where tg.testgroupId="+ testID+ ")";
			}
		
			
			epList					=	(ArrayList)session.createQuery(query).list();
			 
			
			Iterator epit			=	epList.iterator();
			SampleCollectionSearchOutputVO outputVO =	null;
			while(epit.hasNext()) {
				String fName="";
				String lName="";
				EpisodeServiceRenderedTbl ep	=	(EpisodeServiceRenderedTbl)epit.next();
				outputVO 						=	new SampleCollectionSearchOutputVO();
				outputVO.setUniqueID(ep.getServiceRenderedId().toString());
				outputVO.setSampleID("-");
				outputVO.setDateOfCollection("-");
				outputVO.setPriority(ep.getPriority().toString());
				String age = "0";
				if(ep.getPatientDetailsTbl()!=null){
					outputVO.setPatientID(ep.getPatientDetailsTbl().getPatientId());
					if(ep.getPatientDetailsTbl().getFirstName()!=null){
						fName	=	ep.getPatientDetailsTbl().getFirstName();
					}
					if(ep.getPatientDetailsTbl().getLastName()!=null){
						lName	=	ep.getPatientDetailsTbl().getLastName();
					}
					outputVO.setPatientName(fName+" "+lName);
					if(ep.getPatientDetailsTbl().getMasterGenderTbl()!=null){
						outputVO.setGender(ep.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc());
					}
					if (ep.getPatientDetailsTbl().getDob() != null){
						age 	= 	util.convertDatetoAge(sdf.format(ep.getPatientDetailsTbl().getDob()));
					}
					outputVO.setDOB(age);
				}
				if(ep.getEpisodeDetailsTbl()!=null){
					outputVO.setEpisodeID(ep.getEpisodeDetailsTbl().getEpisodeId());
				}
				outputVO.setStatus("Pending");
				outputVO.setDateOfCollection(util.convertDateFormat(new Date()));
				outputVO.setTime(util.getCurrentTime());
				//Bom name
				if(ep.getMatServiceHeaderSpTblForBOM()!=null && ep.getMatServiceHeaderSpTblForBOM().getMaterialDesc()!=null){
					outputVO.setBomName(ep.getMatServiceHeaderSpTblForBOM().getMaterialDesc());
					
				}
				//here we are adding the testtype
				if(ep.getMsMatServiceHeaderSpTbl()!=null && ep.getMsMatServiceHeaderSpTbl().getMtposMara()!=null && !ep.getMsMatServiceHeaderSpTbl().getMtposMara().equals("")){
					outputVO.setType(ep.getMsMatServiceHeaderSpTbl().getMtposMara());
					
				}
				if(ep.getEpisodeDetailsTbl().getEpisodeType().equalsIgnoreCase("opd") || ep.getEpisodeDetailsTbl().getEpisodeType().equalsIgnoreCase("hlck") || ep.getEpisodeDetailsTbl().getEpisodeType().equalsIgnoreCase("proc") || ep.getEpisodeDetailsTbl().getEpisodeType().equalsIgnoreCase("diag")){
					if(ep.getPaymentFlag()==1){
						String serviceID 			=	ep.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().toString();
						
						String[] arr 				=	udao.getTestnLabNameFromServiceID(serviceID);
						if(arr[4]!=null && !arr[4].equals("noValue")){
							if (arr[0] != null)
								outputVO.setContainerTypeID(arr[0]);
							if (arr[1] != null)
								outputVO.setContainerTypeDesc(arr[1]);
							if (arr[2] != null){
								outputVO.setVolumeRequired(arr[2]);
							}	
							if (arr[3] != null)
								outputVO.setTestID(arr[3]);
							if (arr[4] != null)
								outputVO.setTestName(arr[4]);
							if (arr[5] != null)
								outputVO.setSampleTypeID(arr[5]);
							if (arr[6] != null)
								outputVO.setSampleType(arr[6]);
							list.add(outputVO);
						}	
					}
				}else{
					String serviceID 			=	ep.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().toString();
					
					String[] arr 				=	udao.getTestnLabNameFromServiceID(serviceID);
					if(arr[4]!=null && !arr[4].equals("noValue")){
						if (arr[0] != null)
							outputVO.setContainerTypeID(arr[0]);
						if (arr[1] != null)
							outputVO.setContainerTypeDesc(arr[1]);
						if (arr[2] != null){
							outputVO.setVolumeRequired(arr[2]);
						}
						if(arr[3]!=null)
							outputVO.setTestID(arr[3]);
						if(arr[4]!=null)
							outputVO.setTestName(arr[4]);
						if (arr[5] != null)
							outputVO.setSampleTypeID(arr[5]);
						if (arr[6] != null)
							outputVO.setSampleType(arr[6]);
						list.add(outputVO);
					}
				}
			} //end of while
			
			session.getTransaction().commit();
			//Start of Fetching Samples Blood Bank
			  query1				=	" from BloodBagTestTbl b where b.masterMaterialGroupSpTbl.materialGroupSpId=29 and b.serviceAvail=0 and b.bloodBagTestId not in (select l.episodeServiceRenderedTbl.serviceRenderedId from LabSampleTbl l where l.donorDetailsTbl.donarId=b.donorDetailsTbl.donarId and l.isRejected!=1)";
			if (!patientID.equals(""))
				query1 			= 	query1 + " and b.donorDetailsTbl.donarId='"+patientID+"'";
			if (!testID.equals("")) {
				  query1			=	query1+ " and b.msMatServiceHeaderSpTbl.materialServiceSpId in (select msMatServiceHeaderSpTbl.materialServiceSpId from MasterTestTbl where testId="+ testID+ ") or"	+
						                " b.msMatServiceHeaderSpTbl.materialServiceSpId in (select msMatServiceHeaderSpTbl.materialServiceSpId from MasterTestgroupTbl where testgroupId="+ testID+ ")";
			}
			Session session1 	=	HibernateUtil.getSessionFactory().openSession();
			session1.beginTransaction();
			
			bList				=	(ArrayList)session1.createQuery(query1).list();
			session1.getTransaction().commit();
			
			Iterator bit		=	bList.iterator();
			while (bit.hasNext()) {
				BloodBagTestTbl bTest		=	(BloodBagTestTbl)bit.next();
				outputVO 					=	new SampleCollectionSearchOutputVO();
				outputVO.setUniqueID(bTest.getBloodBagTestId().toString());
				outputVO.setSampleID("-");
				outputVO.setDateOfCollection("-");
				outputVO.setPatientID(bTest.getDonorDetailsTbl().getDonarId());
				outputVO.setPatientName(bTest.getDonorDetailsTbl().getFirstName()+" "+bTest.getDonorDetailsTbl().getLastName());
				outputVO.setEpisodeID(bTest.getBloodBagDetailsTbl().getBagId());
				outputVO.setStatus("Pending");
				outputVO.setGender(bTest.getDonorDetailsTbl().getMasterGenderTbl().getGenderDesc());
				outputVO.setDateOfCollection(util.convertDateFormat(new Date()));
				outputVO.setTime(util.getCurrentTime());
				String age 					= 	"0";
				if (bTest.getDonorDetailsTbl().getDob() != null)
					age 					= 	util.convertDatetoAge(sdf.format(bTest.getDonorDetailsTbl().getDob()));
				outputVO.setDOB(age);
				String serviceID 			= 	bTest.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().toString();
				String[] arr 				= 	udao.getTestnLabNameFromServiceID(serviceID);
				if(!arr[4].equals("noValue")){
					if (arr[0] != null)
						outputVO.setContainerTypeID(arr[0]);
					if (arr[1] != null)
						outputVO.setContainerTypeDesc(arr[1]);
					if (arr[2] != null){
						outputVO.setVolumeRequired(arr[2]);
					}
					if(arr[3]!=null)
						outputVO.setTestID(arr[3]);
					if(arr[4]!=null)
						outputVO.setTestName(arr[4]);
					if(arr[5]!=null)
						outputVO.setLabID(arr[5]);
					if (arr[6] != null)
						outputVO.setLabName(arr[6]);
					if (arr[7] != null)
						outputVO.setSampleTypeID(arr[7]);
					if (arr[8] != null)
						outputVO.setSampleType(arr[8]);
						list.add(outputVO);
					
				}
			} //end of while
			
			
			//End  of Fetching Samples Blood Bank
		} catch(Exception e){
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
	public ArrayList sampleCollectedSearch(	SampleCollectionSearchInputVO inputVO,HttpServletRequest request) {
		
		ArrayList list 				= 	new ArrayList();
		ArrayList labList			=	new ArrayList();
		SimpleDateFormat sdf		=	new SimpleDateFormat(util.getDateFormat());
		SimpleDateFormat sdf1		=	new SimpleDateFormat("dd/MM/yyyy");
		SimpleDateFormat hsdf		=	new SimpleDateFormat("hh:mm:ss");
		Session session 		=	HibernateUtil.getSessionFactory().openSession();
		try {
			String patientID 		= 	inputVO.getPatientID();
			String dateFrom 		= 	sdf.format(sdf1.parse(inputVO.getDateFrom()));
			String dateTo 			= 	sdf.format(sdf1.parse(inputVO.getDateTo()));
			String episodeType		=	inputVO.getEpisodeType();
			String testID 			= 	inputVO.getTestID();
			String deptId			=	inputVO.getDeptId();			
			session.beginTransaction();
			String query 			= 	"";
			query					=	"from LabSampleTbl l where l.isAcknowledged=0 and l.isRejected=0";
			if (!patientID.equals(""))
				query 				= 	query + " and l.patientDetailsTbl.patientId='" + patientID + "'";
			if(!episodeType.equals("")){
				query				= query+" and  l.episodeServiceRenderedTbl.episodeDetailsTbl.episodeType='" + episodeType + "'";
				
			}
			if (!deptId.equals("")){
				
				query 							= query + " and l.episodeServiceRenderedTbl.masterDepartmentTbl.deptId='" + deptId + "'";
			}
			if (!dateFrom.equals("")) {
				query 				=	query+ " and "+util.getDateFunction()+"(l.dateOfCollection)  between '"+ dateFrom	+ "' and '"	+ dateTo+ "'";
			}
			if (!testID.equals("")) {
				query 				=	query	+ " and ((l.masterTestTbl.testId="+ testID+ "and l.masterTestgroupTbl.testgroupId is null) or l.masterTestgroupTbl.testgroupId="+ testID+ ")";
			}
			
			labList					=	(ArrayList)session.createQuery(query).list();
			
			Iterator it				=	labList.iterator();
			while (it.hasNext()) {
				LabSampleTbl lab	=	(LabSampleTbl)it.next();
				String test_ID 				=	"";
				String test_Name 			= 	"";
				String fName				=	"";
				String lName				=	"";
				//Main returing OBject 
				SampleCollectionSearchOutputVO outputVO 	=	new SampleCollectionSearchOutputVO();
				if(lab.getMasterTestgroupTbl()!=null){
					test_ID 		= 	lab.getMasterTestgroupTbl().getTestgroupId().toString();
					test_Name 		= 	lab.getMasterTestgroupTbl().getTestGroupDesc();
				}else{
					test_ID 		= 	lab.getMasterTestTbl().getTestId().toString();
					test_Name 		= 	lab.getMasterTestTbl().getTestDesc();
				}
				outputVO.setUniqueID(lab.getSampleId());
				outputVO.setSampleID(lab.getSampleId());
				outputVO.setDateOfCollection(sdf1.format(lab.getDateOfCollection())+" "+hsdf.format(lab.getTimeOfCollection()));
				outputVO.setTime(lab.getTimeOfCollection().toString());
				outputVO.setTestID(test_ID);
				outputVO.setTestName(test_Name);
				if(lab.getMasterSpecimenSpTbl()!=null){
					outputVO.setSampleTypeID(lab.getMasterSpecimenSpTbl().getSpecimenSpId().toString());
					outputVO.setSampleType(lab.getMasterSpecimenSpTbl().getSpecimenSpDesc().toString());
				}
				if(lab.getMasterContainerTypeTbl()!=null){
					outputVO.setContainerTypeID(lab.getMasterContainerTypeTbl().getContainerTypeId().toString());
					outputVO.setContainerTypeDesc(lab.getMasterContainerTypeTbl().getContainerTypeDesc());
				}
				//bom
				if(lab.getEpisodeServiceRenderedTbl()!=null && lab.getEpisodeServiceRenderedTbl().getMatServiceHeaderSpTblForBOM()!=null && lab.getEpisodeServiceRenderedTbl().getMatServiceHeaderSpTblForBOM().getMaterialDesc()!=null){
					outputVO.setBomName(lab.getEpisodeServiceRenderedTbl().getMatServiceHeaderSpTblForBOM().getMaterialDesc());
					
				}
				if(lab.getEpisodeServiceRenderedTbl()!=null && lab.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl()!=null && lab.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMtposMara()!=null && !lab.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMtposMara().equals("")){
					outputVO.setType(lab.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMtposMara());
					
				}
				
				if(lab.getPatientDetailsTbl()!=null){
					outputVO.setPatientID(lab.getPatientDetailsTbl().getPatientId());
					if(lab.getPatientDetailsTbl().getFirstName()!=null && !lab.getPatientDetailsTbl().getFirstName().equals("")){
						fName	=	lab.getPatientDetailsTbl().getFirstName();
					}
					if(lab.getPatientDetailsTbl().getLastName()!=null && !lab.getPatientDetailsTbl().getLastName().equals("")){
						lName	=	lab.getPatientDetailsTbl().getLastName();
					}
					outputVO.setPatientName(fName+" "+lName);
				}
				if(lab.getEpisodeDetailsTbl()!=null){
					outputVO.setEpisodeID(lab.getEpisodeDetailsTbl().getEpisodeId());
				}
				outputVO.setStatus("Collected");
				list.add(outputVO);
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
		return list;
	}
	
	
	/**
	 * @param savetest
	 * @param user
	 */
	public void insertdbTest(LabTestTbl savetest,UserProfilesTbl user,String testType) {
		
		
		Session session 				=	HibernateUtil.getSessionFactory().openSession();
		try {			
			session.beginTransaction();
			MasterTestTbl test				=	new MasterTestTbl();
			String test_id 					= 	savetest.getTestID();
			
			
			int year 						=	Calendar.getInstance().get(Calendar.YEAR);
			String id 						= 	"";
			ArrayList list					=	new ArrayList();
			if(testType.equals("ZER1")){
				list						=	(ArrayList)session.createQuery("from MasterTestgroupTestTbl t where t.masterTestgroupTbl.testgroupId="+test_id+"").list();
				session.getTransaction().commit();
				Iterator it 				=	list.iterator();
				while (it.hasNext()) {
					MasterTestgroupTestTbl te	=	(MasterTestgroupTestTbl)it.next();
					savetest.setMasterTestTbl(te.getMasterTestTbl());
					savetest.setMasterTestgroupTbl(te.getMasterTestgroupTbl());
					id						=	util.getCurrentRunningNumber(1027,year,user.getMasterServiceEntityTbl().getServiceEntityId());
					if (id != null && id != "") {
						savetest.setTestRenderedId(id);
						util.save(savetest);
						util.updateCurrentRunningNumber(1027,year,user.getMasterServiceEntityTbl().getServiceEntityId(),id);
					}
				}
			} else {
				id							=	util.getCurrentRunningNumber(1027,year,user.getMasterServiceEntityTbl().getServiceEntityId());
				if (id != null && id != "") {
					test.setTestId(Integer.parseInt(test_id));
					savetest.setMasterTestTbl(test);
					savetest.setTestRenderedId(id);
					util.save(savetest);
					util.updateCurrentRunningNumber(1027,year,user.getMasterServiceEntityTbl().getServiceEntityId(),id);
				}
			}
		} catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
		         if(session.isOpen()){
			session.close();
		         }
		}
	}
	//methods copied from cashier worklist dao
	/**
	 * @param cwvo
	 * @return list
	 */
	public ArrayList getPateintDetails1(CashierWorkListVO cwvo){
		
		SimpleDateFormat sdf				=	new SimpleDateFormat(util.getDateFormat());
		SimpleDateFormat sdf1				=	new SimpleDateFormat("dd/MM/yyyyy");
		ArrayList list						=	new ArrayList();
		ArrayList epList					=	new ArrayList();
		Session session 					= 	HibernateUtil.getSessionFactory().openSession();
		try{
			double service=0;
			if(cwvo.getFromDate()!=null && cwvo.getToDate()!=null){
				cwvo.setFromDate(sdf.format(sdf1.parse(cwvo.getFromDate())));
				cwvo.setToDate(sdf.format(sdf1.parse(cwvo.getToDate())));
			}			
			session.beginTransaction();
			
			String s			=	"from EpisodeServiceRenderedTbl e where "+util.getDateFunction()+"(e.generatedDate) between '"+cwvo.getFromDate()+"' and '"+cwvo.getToDate()+"'"+
					                 "and e.episodeDetailsTbl.status='open' and e.masterMaterialGroupSpTbl.materialGroupSpId=29 ";
			if(cwvo.getEpisodeType()!=null && !cwvo.getEpisodeType().equals("")){
				s				=	s+" and e.episodeDetailsTbl.episodeType='"+cwvo.getEpisodeType()+"'";
			}
			s					=	s+" order by e.patientDetailsTbl.patientId";
			epList				=	(ArrayList)session.createQuery(s).list();
			Iterator it			=	epList.iterator();
			while(it.hasNext()){
				EpisodeServiceRenderedTbl ep	=	(EpisodeServiceRenderedTbl)it.next();
				CashierWorkListVO ca			=	new CashierWorkListVO();
				if(ep.getMsMatServiceHeaderSpTbl()!=null){
					ca.setServiceID(ep.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().toString());
				}
				ca.setDate(ep.getGeneratedDate().toString());
				if(ep.getEpisodeDetailsTbl()!=null){
					ca.setEpisodeID(ep.getEpisodeDetailsTbl().getEpisodeId());
					ca.setEpisodeType(ep.getEpisodeDetailsTbl().getEpisodeType());
				}
				if(ep.getPatientDetailsTbl()!=null){
					ca.setPatientID(ep.getPatientDetailsTbl().getPatientId());
				}
			
				if(ep.getMasterMaterialGroupSpTbl()!=null){
					ca.setServiceGroup(ep.getMasterMaterialGroupSpTbl().getMaterialGroupSpId().toString());
				}
				if(ep.getMasterDepartmentTbl()!=null){
					ca.setDepartment(ep.getMasterDepartmentTbl().getDeptId().toString());
				}
				ca.setServiceRenderId(ep.getServiceRenderedId().toString());
				ca.setServicePrice(ep.getServicePrice());
				if(ep.getServicePrice()!=null && ep.getQuantity()!=null){
					service=ep.getServicePrice()*ep.getQuantity();
					ca.setServicePrice(service);
				}
				ca.setMinAmount(ep.getServicePrice());						
				ca.setAmountPaid(0);
				list.add(ca);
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
	/**
	 * @param cwvo
	 * @return list
	 */
	public ArrayList getServiceRender2(CashierWorkListVO cwvo){
		
		ArrayList list						=	new ArrayList();
		ArrayList eList						=	new ArrayList();
		SimpleDateFormat sdf				=	new SimpleDateFormat("yyyy-MM-dd");
		Session session 					= 	HibernateUtil.getSessionFactory().openSession();
		try{
			double service=0;			
			session.beginTransaction();
			String s						="from EpisodeServiceRenderedTbl e where e.patientDetailsTbl.patientId='"+cwvo.getPatientID()+"' and e.episodeDetailsTbl.status='open' and e.confirmedQty>=0 and deleteFlag=1 order by e.confirmedQty desc,e.generatedDate ";
			
			eList							=	(ArrayList)session.createQuery(s).list();
			
			Iterator it						=	eList.iterator();
			while(it.hasNext()){
				EpisodeServiceRenderedTbl e	=	(EpisodeServiceRenderedTbl)it.next();
				CashierWorkListVO ca		=	new CashierWorkListVO();
				ca.setServiceID(e.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId());
				ca.setDate(sdf.format(e.getGeneratedDate()));
				ca.setEpisodeID(e.getEpisodeDetailsTbl().getEpisodeId());
				ca.setPatientID(e.getPatientDetailsTbl().getPatientId());
				ca.setEpisodeType(e.getEpisodeDetailsTbl().getEpisodeType());										
				ca.setServiceAvail(e.getServiceAvail().toString());		
				ca.setServiceGroup(e.getMasterMaterialGroupSpTbl().getMaterialGroupSpId().toString());
				ca.setDepartment(e.getMasterDepartmentTbl().getDeptId().toString());
				ca.setServiceRenderId(e.getServiceRenderedId().toString());
				ca.setConfirmedQty(e.getConfirmedQty());
				ca.setServicePrice(e.getServicePrice());
				
				service						=	e.getServicePrice()*e.getQuantity();
				ca.setServicePrice(service);				
				ca.setMinAmount(service);
				
				ca.setAmountPaid(0);
				list.add(ca);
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
	/**
	 * @param patientid
	 * @param episodeid
	 * @param confimedQuan
	 * @param minAmount
	 * @return total amount
	 */
	public double getPayment1(String patientid,String episodeid,int confimedQuan,double minAmount){
		
		ArrayList list						=	new ArrayList();
		double d=0;
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();
			String s						=	"select sum(totalAmount) from PaymentDetailsTbl t where t.patientDetailsTbl.patientId='"+patientid+"' and t.episodeDetailsTbl.episodeId='"+episodeid+"'";
			
			list							=	(ArrayList)session.createQuery(s).list();
			
			if(list!=null && list.size()>0){
				if(list.get(0)!=null){
					d						=	Double.parseDouble(list.get(0).toString());
				}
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
		return d;
	}
	/**
	 * @param patientid
	 * @param episodeid
	 * @return credit limit
	 */
	public double getCreditLimt1(String patientid,String episodeid){
		
		ArrayList list						=	new ArrayList();
		double d							=	0;
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();
			String s						= 	"from EpisodePayerPlanTbl e where e.patientDetailsTbl.patientId='"+patientid+"' and e.episodeDetailsTbl.episodeId='"+episodeid+"'";
			list							=	(ArrayList)session.createQuery(s).list();
			
			Iterator it 					=	list.iterator();
			while(it.hasNext()){
				EpisodePayerPlanTbl ep		=	(EpisodePayerPlanTbl)it.next();
				CashierWorkListVO cvo		=	new CashierWorkListVO();
				
				if(ep.getMsCustomerSpTbl()!=null){
					if(ep.getMsCustomerSpTbl().getMsCustAcctGrpSpTbl()!=null){
						cvo.setDescription(ep.getMsCustomerSpTbl().getMsCustAcctGrpSpTbl().getCustAcctGrpSpDesc());
					}
					
				}
				
				if((cvo.getDescription()!="")&&(cvo.getDescription()!=null) && (cvo.getDescription().equalsIgnoreCase("self"))||(cvo.getDescription().equalsIgnoreCase("Corperate"))){
					cvo.setCreditLimit(ep.getCreditLimit());
					d						=	cvo.getCreditLimit();
				}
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
		return d;
	}
	/**
	 * @param patientid
	 * @param episodeid
	 * @param sid
	 * @return amount
	 */
	public double getPayerContribution(String patientid,String episodeid,String sid){
		
		ArrayList list						=	new ArrayList();
		double d							=	0;
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();
			String s						=	"from PatientPaymentApportionmentTbl p where p.episodeServiceRenderedTbl.serviceRenderedId="+sid+" and p.patientDetailsTbl.patientId='"+patientid+"' and p.episodeDetailsTbl.episodeId='"+episodeid+"'";
			list							=	(ArrayList)session.createQuery(s).list();
			
			
			Iterator it						=	list.iterator();
			while(it.hasNext()){
				CashierWorkListVO cvo		=	new CashierWorkListVO();
				PatientPaymentApportionmentTbl pay	=	(PatientPaymentApportionmentTbl)it.next();
				cvo.setAuthorizationAmount(pay.getTpa1Contribution()+pay.getTpa2Contribution()+pay.getTpa3Contribution());
				d							=	cvo.getAuthorizationAmount();
				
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
		return d;
	}
	/**
	 * @param patientid
	 * @param episodeid
	 * @return multiple discount
	 */
	public String getDiscountHeader(String patientid,String episodeid){
		
		ArrayList list						=	new ArrayList();
		String q							=	"";
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();
			String s						=	"from DiscountHeaderTbl d where d.patientDetailsTbl.patientId='"+patientid+"' and d.episodeDetailsTbl.episodeId='"+episodeid+"'";
			list							=	(ArrayList)session.createQuery(s).list();
			
			
			Iterator it 					=	list.iterator();
			while(it.hasNext()){
				DiscountHeaderTbl dis		=	(DiscountHeaderTbl)it.next();
				CashierWorkListVO cvo		=	new CashierWorkListVO();
				cvo.setTotalDiscountAmount(dis.getTotalDiscountAmount());
				cvo.setMultipleDiscount(dis.getIsMultipleDiscount());
				String mm					=	new Double(cvo.getTotalDiscountAmount()).toString();
				String i					=	new Integer(cvo.getMultipleDiscount()).toString();
				if(cvo.getTotalDiscountAmount()!=0){
					mm						=	mm.concat(",");
					q						=	mm.concat(i);
				}else{
					mm						=	"";
					i						=	"";
					q						=	mm.concat(i);
				}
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
		return q;
	}
	/**
	 * @param patientid
	 * @param episodeid
	 * @param serviceId
	 * @return service discount
	 */
	public double getDiscountDetailed(String patientid,String episodeid,String serviceId){
		
		ArrayList list						=	new ArrayList();
		double d=0;
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();
			String s						=	"select d.discountAmount from DiscountServiceDetailsTbl d where d.discountHeaderTbl.patientDetailsTbl.patientId='"+patientid+"' and d.discountHeaderTbl.episodeDetailsTbl.episodeId='"+episodeid+"' and d.masterMaterialServiceHeaderTbl.materialServiceId="+serviceId+"";
			list							=	(ArrayList)session.createQuery(s).list();
			if(list!=null && list.size()>0){
				CashierWorkListVO cvo		=	new CashierWorkListVO();
				cvo.setServiceDiscountAmount(Double.parseDouble(list.get(0).toString()));
				if(cvo.getServiceDiscountAmount()!=0){
					d						=	cvo.getServiceDiscountAmount();
				}
			}
			session.getTransaction().commit();
		}
		catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
		         if(session.isOpen()){
			session.close();
		         }
		}
		return d;
	}
	/**
	 * @param patientid
	 * @param episodeid
	 * @return refund
	 */
	public String getRefundHeader(String patientid,String episodeid){
		
		ArrayList list						=	new ArrayList();
		String q							=	"";
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();
			String s						=	"from RefundHeaderTbl r where r.patientDetailsTbl.patientId='"+patientid+"' and r.episodeDetailsTbl.episodeId='"+episodeid+"'";
			list							=	(ArrayList)session.createQuery(s).list();
			Iterator it						=	list.iterator();
			while(it.hasNext()){
				RefundHeaderTbl ref			=	(RefundHeaderTbl)it.next();
				CashierWorkListVO cvo		=	new CashierWorkListVO();
				cvo.setTotalRefundAmount(ref.getTotalRefundAmount());
				cvo.setMultipleRefund(ref.getIsMultipleRefund());
				String mm					=	new Double(cvo.getTotalRefundAmount()).toString();
				String i					=	new Integer(cvo.getMultipleRefund()).toString();
				if(cvo.getTotalRefundAmount()!=0){
					mm						=	mm.concat(",");
					q						=	mm.concat(i);
				}else{
					mm						=	"";
					i						=	"";
					q						=	mm.concat(",");
				}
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
		return q;
	}
	/**
	 * @param patientid
	 * @param episodeid
	 * @param serviceId
	 * @return refund amount
	 */
	public double getRefundDetailed(String patientid,String episodeid,String serviceId){
		
		ArrayList list						=	new ArrayList();
		double d							=	0;
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();
			String s						=	"select refundAmount from RefundServiceDetailsTbl r where r.refundHeaderTbl.patientDetailsTbl.patientId='"+patientid+"' and r.refundHeaderTbl.episodeDetailsTbl.episodeId='"+episodeid+"' and r.episodeServiceRenderedTbl.serviceRenderedId="+serviceId+""; 
			list							=	(ArrayList)session.createQuery(s).list();
			if(list!=null && list.size()>0){
				CashierWorkListVO cvo		=	new CashierWorkListVO();
				cvo.setServiceRefundAmount(Double.parseDouble(list.get(0).toString()));
				if(cvo.getServiceRefundAmount()!=0){
					d						=	cvo.getServiceRefundAmount();
				}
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
		return d;
	}
	/**
	 * @param sampleID
	 * @return list
	 */
	public ArrayList getSampleViewDetails(String sampleID) {
		
		ArrayList list 						= 	new ArrayList();
		ArrayList paList					=	new ArrayList();
		SimpleDateFormat sdf				=	new SimpleDateFormat("yyyy-MM-dd");
		Session session 					=	HibernateUtil.getSessionFactory().openSession();
		try {
			Set sampleSET 					= 	new HashSet();
			Set groupSET 					= 	new HashSet();			
			session.beginTransaction();
			String query 					= 	"";
			query							=	"from LabSampleTbl l where l.sampleId='"+sampleID+"'";
			
			paList							=	(ArrayList)session.createQuery(query).list();
			Iterator it1 					=	paList.iterator();
			while (it1.hasNext()) {
				LabSampleTbl lab			=	(LabSampleTbl)it1.next();
				String test_group_id ="0";
				String test_ID = "0";
				if(lab.getMasterTestgroupTbl()!=null){
					test_group_id 			= 	lab.getMasterTestgroupTbl().getTestgroupId().toString();
				}
				if(lab.getMasterTestTbl()!=null){
					test_ID 				= 	lab.getMasterTestTbl().getTestId().toString();
				}
				String test_Name 			= 	"";
				
				if (lab.getMasterTestTbl()!=null && lab.getMasterTestTbl().getTestDesc()!=null ) {
					test_Name 				= 	lab.getMasterTestTbl().getTestDesc();
				}
				
				String sampleid 			= 	lab.getSampleId();
				if (sampleSET.contains(sampleid)) {
					if (groupSET.contains(test_group_id)) {
						
					} else {
						//newly added code
						if(list!=null){
						Iterator it 		= 	list.iterator();
						while (it.hasNext()) {
							SampleCollectionSearchOutputVO dummyVO 	=	(SampleCollectionSearchOutputVO) it.next();
							if (sampleid.equalsIgnoreCase(dummyVO.getSampleID())) {
								list.remove(dummyVO);
								dummyVO.setTestID(dummyVO.getTestID() + "," + test_ID);
								dummyVO.setTestName(dummyVO.getTestName() + "," + test_Name);
								list.add(dummyVO);
								break;
							}
						}
						}
					}
				} else {
					sampleSET.add(sampleid);
					if (test_group_id.equalsIgnoreCase("0")) {
						test_Name 			= 	lab.getMasterTestTbl().getTestDesc();
					} else {
						groupSET.add(test_group_id);
						test_Name 			=	lab.getMasterTestgroupTbl().getTestGroupDesc();
					}

					SampleCollectionSearchOutputVO sampleCollectionVO 	=	new SampleCollectionSearchOutputVO();
					sampleCollectionVO.setUniqueID(lab.getSampleId());
					if(lab.getPatientDetailsTbl()!=null){
						sampleCollectionVO.setPatientID(lab.getPatientDetailsTbl().getPatientId());
						sampleCollectionVO.setGender(lab.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc());
						if(lab.getPatientDetailsTbl().getDob()!=null){
							sampleCollectionVO.setDOB(sdf.format(lab.getPatientDetailsTbl().getDob()));
						}
						if(lab.getPatientDetailsTbl().getFirstName()!=null && lab.getPatientDetailsTbl().getLastName()!=null){
							sampleCollectionVO.setPatientName(lab.getPatientDetailsTbl().getFirstName()+" "+lab.getPatientDetailsTbl().getLastName());
						}
					}
					if(lab.getDonorDetailsTbl()!=null){
						sampleCollectionVO.setPatientID(lab.getDonorDetailsTbl().getDonarId());
						sampleCollectionVO.setGender(lab.getDonorDetailsTbl().getMasterGenderTbl().getGenderDesc());
						sampleCollectionVO.setDOB(sdf.format(lab.getDonorDetailsTbl().getDob()));
						sampleCollectionVO.setPatientName(lab.getDonorDetailsTbl().getFirstName()+" "+lab.getDonorDetailsTbl().getLastName());
					}
					sampleCollectionVO.setEpisodeID(lab.getEpisodeDetailsTbl().getEpisodeId());
					sampleCollectionVO.setSampleID(lab.getSampleId());
					sampleCollectionVO.setTestName(test_Name);
					sampleCollectionVO.setDateOfCollection(sdf.format(lab.getDateOfCollection()));
					sampleCollectionVO.setTime(lab.getTimeOfCollection().toString());
					sampleCollectionVO.setVolumeRequired(lab.getVolumeRequried());
					sampleCollectionVO.setPriority(lab.getPriority());
					sampleCollectionVO.setConsentTaken(lab.getConsentTaken());
					sampleCollectionVO.setRemarks(lab.getRemarks());
					sampleCollectionVO.setFasting(lab.getFasting());
					if(lab.getFastingHours()!=null){
						sampleCollectionVO.setFastingHours(lab.getFastingHours());
					}
					if(lab.getMasterCollectionSiteTbl()!=null){
						sampleCollectionVO.setCollectionSiteID(lab.getMasterCollectionSiteTbl().getCollectionSiteId().toString());
					}
					if(lab.getMasterCollectionRouteTbl()!=null){
						sampleCollectionVO.setCollectionRouteID(lab.getMasterCollectionRouteTbl().getCollectionRouteId().toString());
					}
					if(lab.getMasterCollectionMethodTbl()!=null){
						sampleCollectionVO.setCollectionMethodID(lab.getMasterCollectionMethodTbl().getCollectionMethodId().toString());
					}
					sampleCollectionVO.setVolumeCollected(lab.getVolumeCollected());
					sampleCollectionVO.setSampleType(lab.getMasterSpecimenSpTbl().getSpecimenSpDesc());
					sampleCollectionVO.setContainerTypeDesc(lab.getMasterContainerTypeTbl().getContainerTypeDesc());
					list.add(sampleCollectionVO);

				}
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
		return list;
	}
	
	//end methods copied from cashier worklist dao
	//End of Sample Collection methods
	// Start of lab sample collection
	
	/**
	 * @param inputVO
	 * @param request
	 * @return list
	 */
	public ArrayList acknowledgewaitingsearch(SampleCollectionSearchInputVO inputVO,HttpServletRequest request) {
		
		ArrayList list 					= 	new ArrayList();
		ArrayList ackPatList			=	new ArrayList();
		Session session 			=	HibernateUtil.getSessionFactory().openSession();
		try {
			
			SimpleDateFormat sdf		=	new SimpleDateFormat(util.getDateFormat());
			SimpleDateFormat sdf1		=	new SimpleDateFormat("dd/MM/yyyy");
			SimpleDateFormat hsdf		=	new SimpleDateFormat("hh:mm:ss");
			String patientID 			= 	inputVO.getPatientID();
			String dateFrom 			= 	sdf.format(sdf1.parse(inputVO.getDateFrom()));
			String dateTo 				= 	sdf.format(sdf1.parse(inputVO.getDateTo()));
			String testID 				= 	inputVO.getTestID();
			String deptId				=	inputVO.getDeptId();			
			session.beginTransaction();
			String query 				= 	"";
			query="from LabSampleTbl l where l.isAcknowledged=0 and l.isRejected=0";
			if (!patientID.equals("")) {
				if(patientID.contains("CH") || patientID.contains("EXT")){
					query 				= 	query + " and l.patientDetailsTbl.patientId='"+patientID+"'";
				}else if(patientID.contains("DRGN")){
					query 				=	 query + " and l.donorDetailsTbl.donarId='" + patientID + "'";
				}
			}
			if (!deptId.equals("")){
				
				query 							= query + " and l.episodeServiceRenderedTbl.masterDepartmentTbl.deptId='" + deptId + "'";
			}
			if (!dateFrom.equals("")) {
				query 					=	query+ " and l.dateOfCollection between '"+dateFrom+ "' and '"	+dateTo+"'";
			}
			if (!testID.equals("")) {
				query 					=	query+ " and ((l.masterTestTbl.testId="+ testID+ " and l.masterTestgroupTbl.testgroupId is null ) or l.masterTestgroupTbl.testgroupId="+ testID+ ")";
			}
			
			ackPatList					=	(ArrayList)session.createQuery(query).list();
			
			session.getTransaction().commit();
			Iterator it					=	ackPatList.iterator();
			
			while (it.hasNext()) {
				String test_Name 			= 	"";
				String test_ID				= 	"";
				String test_Group_ID 		= 	"";
				String test_Group_Name 		= 	"";
				String fName				=	"";
				String lName				=	"";
				LabSampleTbl lab		=	(LabSampleTbl)it.next();
				if(lab.getMasterTestTbl()!=null){
					test_ID = lab.getMasterTestTbl().getTestId().toString();
					test_Name = lab.getMasterTestTbl().getTestDesc();
				}
				if(lab.getMasterTestgroupTbl()!=null){
					test_Group_ID 		=	lab.getMasterTestgroupTbl().getTestgroupId().toString();
					test_Group_Name 	=	lab.getMasterTestgroupTbl().getTestGroupDesc();
				}
				SaveAcknowledgeSampleVO acknowledgeVO 	=	new SaveAcknowledgeSampleVO();
				acknowledgeVO.setUniqueID(lab.getSampleId());
				if(lab.getEpisodeServiceRenderedTbl()!=null){
				    acknowledgeVO.setPriority(lab.getEpisodeServiceRenderedTbl().getPriority().toString());
				}
				
				if(lab.getPatientDetailsTbl()!=null){
					if(lab.getPatientDetailsTbl().getPatientId()!=null && !lab.getPatientDetailsTbl().getPatientId().equals("")){
						acknowledgeVO.setPatientID(lab.getPatientDetailsTbl().getPatientId());
					}
					if(lab.getPatientDetailsTbl().getFirstName()!=null && !lab.getPatientDetailsTbl().getFirstName().equals("")){
						fName=lab.getPatientDetailsTbl().getFirstName();
					}
					if(lab.getPatientDetailsTbl().getLastName()!=null && !lab.getPatientDetailsTbl().getLastName().equals("")){
						lName=lab.getPatientDetailsTbl().getLastName();
					}
					acknowledgeVO.setPatientName(fName+ "   "+lName);
				}else{
					acknowledgeVO.setPatientID(lab.getDonorDetailsTbl().getDonarId());
					acknowledgeVO.setPatientName(lab.getDonorDetailsTbl().getFirstName()+ " "+lab.getDonorDetailsTbl().getLastName());
				}
				acknowledgeVO.setEpisodeID(lab.getEpisodeDetailsTbl().getEpisodeId());
				acknowledgeVO.setSampleID(lab.getSampleId());
				acknowledgeVO.setDateOfCollection(sdf.format(lab.getDateOfCollection())+" "+hsdf.format(lab.getTimeOfCollection()));
				acknowledgeVO.setStatus("Collected");
				if (test_Group_ID.equalsIgnoreCase("")) {
					acknowledgeVO.setTestID(test_ID);
					acknowledgeVO.setTestName(test_Name);
					long sec 			= 	24 * 60 * 60 * 10;
					Date d 				= 	new Date();
					int td				=	0;
					if(lab.getMasterTestTbl()!=null){
						if(lab.getMasterTestTbl().getExpectedTimeDays()!=null){
							td			=	lab.getMasterTestTbl().getExpectedTimeDays();
							acknowledgeVO.setExpected(lab.getMasterTestTbl().getExpectedTimeDays().toString());
						}
					}
					sec 				=	(sec + d.getTime())* (td);
					Date newd 			= 	new Date();
					newd.setTime(sec);
				} else {
					if(lab.getMasterTestgroupTbl()!=null){
						if(test_Group_ID!=null && !test_Group_ID.equals("")){
							acknowledgeVO.setTestID(test_Group_ID);
						}
						if(test_Group_Name!=null && !test_Group_Name.equals("")){
							acknowledgeVO.setTestName(test_Group_Name);
						}
						if(test_ID!=null && !test_ID.equals("")){
							acknowledgeVO.setTestID(test_ID);
						}
						if(test_Name!=null && !test_Name.equals("")){
							acknowledgeVO.setTestName(test_Name);
						}
						if(lab.getMasterTestgroupTbl().getExceptedTimeDays()!=null){
							acknowledgeVO.setExpected(lab.getMasterTestgroupTbl().getExceptedTimeDays().toString());
						}
					}
				}
				acknowledgeVO.setAcknowledge(lab.getIsAcknowledged());
				acknowledgeVO.setOutsourcing(lab.getIsOutsource());
				if(lab.getMasterVendorTbl()!=null){
					acknowledgeVO.setVendorid(lab.getMasterVendorTbl().getVendorId());
				}
				//bom
				if(lab.getEpisodeServiceRenderedTbl()!=null && lab.getEpisodeServiceRenderedTbl().getMatServiceHeaderSpTblForBOM()!=null && lab.getEpisodeServiceRenderedTbl().getMatServiceHeaderSpTblForBOM().getMaterialDesc()!=null){
					acknowledgeVO.setBomName(lab.getEpisodeServiceRenderedTbl().getMatServiceHeaderSpTblForBOM().getMaterialDesc());
				}
				if(lab.getEpisodeServiceRenderedTbl()!=null && lab.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl()!=null && lab.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMtposMara()!=null && !lab.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMtposMara().equals("")){
					acknowledgeVO.setType(lab.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMtposMara());
					
				}
				acknowledgeVO.setReason("-");
				list.add(acknowledgeVO);
			}
		} catch(Exception e){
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
	/**
	 * @param inputVO
	 * @param request
	 * @return list
	 */
	public ArrayList acknowledgeacknowledgesearch(SampleCollectionSearchInputVO inputVO,HttpServletRequest request) {
		
		ArrayList list 				= 	new ArrayList();
		ArrayList patAckList		=	new ArrayList();
		SimpleDateFormat sdf		=	new SimpleDateFormat(util.getDateFormat());
		SimpleDateFormat sdf1		=	new SimpleDateFormat("dd/MM/yyyy");
		SimpleDateFormat hsdf		=	new SimpleDateFormat("hh:mm:ss");
		Session session 			=	HibernateUtil.getSessionFactory().openSession();
		try {
			String patientID 		= 	inputVO.getPatientID();
			String dateFrom 		= 	sdf.format(sdf1.parse(inputVO.getDateFrom()));
			String dateTo 			= 	sdf.format(sdf1.parse(inputVO.getDateTo()));
			String testID 			= 	inputVO.getTestID();
			String deptId			=	inputVO.getDeptId();			
			session.beginTransaction();
			String query 			= 	"";
			query="from LabSampleTbl l where l.isAcknowledged=1 and l.sampleId not in (select m.labSampleTbl.sampleId from LabResultTbl m where  m.reVerification!=1)";
			if (!patientID.equals("")) {
				query 				= 	query + " and l.patientDetailsTbl.patientId='"+patientID+"'";
			}
			if (!deptId.equals("")){
				
				query 							= query + " and l.episodeServiceRenderedTbl.masterDepartmentTbl.deptId='" + deptId + "'";
			}
			if (!dateFrom.equals("")) {
				query 				=	query+ " and l.dateOfCollection between '"+dateFrom+ "' and '"	+dateTo+"'";
			}
			if (!testID.equals("")) {
				query 				=	query+ " and (l.masterTestTbl.testId="+ testID+ " or l.masterTestgroupTbl.testgroupId="+ testID+ ")";
			}
			patAckList				=	(ArrayList)session.createQuery(query).list();
			Iterator it				=	patAckList.iterator();
			while (it.hasNext()) {
				String test_Name 		= 	"";
				String test_ID 			= 	"";
				String test_Group_ID 	= 	"";
				String test_Group_Name 	= 	"";
				String fName			=	"";
				String lName			=	"";
				LabSampleTbl lab	=	(LabSampleTbl)it.next();
				if(lab.getMasterTestTbl()!=null){
					test_ID 		=	lab.getMasterTestTbl().getTestId().toString();
					test_Name 		= 	lab.getMasterTestTbl().getTestDesc();
				}
				if(lab.getMasterTestgroupTbl()!=null){
					test_Group_ID 	=	lab.getMasterTestgroupTbl().getTestgroupId().toString();
					test_Group_Name =	lab.getMasterTestgroupTbl().getTestGroupDesc();
				}
				SaveAcknowledgeSampleVO acknowledgeVO =	new SaveAcknowledgeSampleVO();
				acknowledgeVO.setUniqueID(lab.getSampleId());
				if(lab.getPatientDetailsTbl()!=null){
					acknowledgeVO.setPatientID(lab.getPatientDetailsTbl().getPatientId());
					if(lab.getPatientDetailsTbl().getFirstName()!=null && !lab.getPatientDetailsTbl().getFirstName().equals("")){
						fName=lab.getPatientDetailsTbl().getFirstName();
					}
					if(lab.getPatientDetailsTbl().getLastName()!=null && !lab.getPatientDetailsTbl().getLastName().equals("")){
						lName=lab.getPatientDetailsTbl().getLastName();
					}
					acknowledgeVO.setPatientName(fName+ "   "+lName);
				}else{
					acknowledgeVO.setPatientID(lab.getDonorDetailsTbl().getDonarId());
					acknowledgeVO.setPatientName(lab.getDonorDetailsTbl().getFirstName()+" "+lab.getDonorDetailsTbl().getLastName());
				}
				if(lab.getEpisodeDetailsTbl()!=null){
					acknowledgeVO.setEpisodeID(lab.getEpisodeDetailsTbl().getEpisodeId());
				}
				acknowledgeVO.setSampleID(lab.getSampleId());
				acknowledgeVO.setDateOfCollection(sdf.format(lab.getDateOfCollection())+" "+hsdf.format(lab.getTimeOfCollection()));
				if (test_Group_ID.equalsIgnoreCase("")) {
					acknowledgeVO.setTestID(test_ID);
					acknowledgeVO.setTestName(test_Name);
				} else {
					acknowledgeVO.setTestID(test_Group_ID);
					acknowledgeVO.setTestName(test_Group_Name);

				}
				//bom
				if(lab.getEpisodeServiceRenderedTbl()!=null && lab.getEpisodeServiceRenderedTbl().getMatServiceHeaderSpTblForBOM()!=null && lab.getEpisodeServiceRenderedTbl().getMatServiceHeaderSpTblForBOM().getMaterialDesc()!=null){
					acknowledgeVO.setBomName(lab.getEpisodeServiceRenderedTbl().getMatServiceHeaderSpTblForBOM().getMaterialDesc());
				}
				if(lab.getEpisodeServiceRenderedTbl()!=null && lab.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl()!=null && lab.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMtposMara()!=null && !lab.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMtposMara().equals("")){
					acknowledgeVO.setType(lab.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMtposMara());
					
				}
				acknowledgeVO.setAcknowledge(lab.getIsAcknowledged());
				acknowledgeVO.setOutsourcing(lab.getIsOutsource());
				if(lab.getMasterVendorTbl()!=null){
					acknowledgeVO.setVendorid(lab.getMasterVendorTbl().getVendorId());
				}
				acknowledgeVO.setStatus("Acknowledged");
				acknowledgeVO.setReason("-");
				acknowledgeVO.setExpected("-");
				list.add(acknowledgeVO);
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
		return list;
	}

	/**
	 * @param inputVO
	 * @param request
	 * @return list
	 */
	public ArrayList acknowledgerejectedsearch(SampleCollectionSearchInputVO inputVO,HttpServletRequest request) {
		
		ArrayList list 				= 	new ArrayList();
		ArrayList patAckRejList		=	new ArrayList();
		SimpleDateFormat sdf		=	new SimpleDateFormat(util.getDateFormat());
		SimpleDateFormat sdf1		=	new SimpleDateFormat("dd/MM/yyyy");
		SimpleDateFormat hsdf		=	new SimpleDateFormat("hh:mm:ss");
		Session session 			=	HibernateUtil.getSessionFactory().openSession();
		try {
			String patientID 		= 	inputVO.getPatientID();
			String dateFrom 		= 	sdf.format(sdf1.parse(inputVO.getDateFrom()));
			String dateTo 			= 	sdf.format(sdf1.parse(inputVO.getDateTo()));
			String testID 			= 	inputVO.getTestID();
			String deptId 			= 	inputVO.getDeptId();
			session.beginTransaction();
			String query 			= 	"";
			query="from LabSampleTbl l where l.isRejected=1 and l.sampleId not in (select m.labSampleTbl.sampleId from LabResultTbl m)";
			if (!patientID.equals("")) {
				query 				= 	query + " and l.patientDetailsTbl.patientId='"+patientID+"'";
			}
			if (!deptId.equals("")){
				
				query 							= query + " and l.episodeServiceRenderedTbl.masterDepartmentTbl.deptId='" + deptId + "'";
			}
			if (!dateFrom.equals("")) {
				query 				=	query+ " and l.dateOfCollection between '"+dateFrom+ "' and '"	+dateTo+"'";
			}
			if (!testID.equals("")) {
				query 				=	query+ " and (l.masterTestTbl.testId="+ testID+ " or l.masterTestgroupTbl.testgroupId="+ testID+ ")";
			}
			patAckRejList			=	(ArrayList)session.createQuery(query).list();
			Iterator it				=	patAckRejList.iterator();
			while (it.hasNext()) {
				String test_Name 		= 	"";
				String test_ID 			= 	"";
				String test_Group_ID 	= 	"";
				String test_Group_Name 	= 	"";
				String fName			=	"";
				String lName			=	"";
				LabSampleTbl lab	=	(LabSampleTbl)it.next();
				if(lab.getMasterTestTbl()!=null){
					test_ID 		= 	lab.getMasterTestTbl().getTestId().toString();
					test_Name 		= 	lab.getMasterTestTbl().getTestDesc();
				}
				if(lab.getMasterTestgroupTbl()!=null){
					test_Group_ID 	= 	lab.getMasterTestgroupTbl().getTestgroupId().toString();
					test_Group_Name = 	lab.getMasterTestgroupTbl().getTestGroupDesc();
				}
				SaveAcknowledgeSampleVO acknowledgeVO 	=	new SaveAcknowledgeSampleVO();
				acknowledgeVO.setUniqueID(lab.getSampleId());
				if(lab.getPatientDetailsTbl()!=null){
					acknowledgeVO.setPatientID(lab.getPatientDetailsTbl().getPatientId());
					if(lab.getPatientDetailsTbl().getFirstName()!=null && !lab.getPatientDetailsTbl().getFirstName().equals("")){
						fName=lab.getPatientDetailsTbl().getFirstName();
					}
					if(lab.getPatientDetailsTbl().getLastName()!=null && !lab.getPatientDetailsTbl().getLastName().equals("")){
						lName=lab.getPatientDetailsTbl().getLastName();
					}
					acknowledgeVO.setPatientName(fName+ "   "+lName);
				}else{
					acknowledgeVO.setPatientID(lab.getDonorDetailsTbl().getDonarId());
					acknowledgeVO.setPatientName(lab.getDonorDetailsTbl().getFirstName()+" "+lab.getDonorDetailsTbl().getLastName());
				}
				if(lab.getEpisodeDetailsTbl()!=null){
					acknowledgeVO.setEpisodeID(lab.getEpisodeDetailsTbl().getEpisodeId());
				}
				acknowledgeVO.setSampleID(lab.getSampleId());
				acknowledgeVO.setDateOfCollection(sdf.format(lab.getDateOfCollection())+" "+hsdf.format(lab.getTimeOfCollection()));
				if (test_Group_ID.equalsIgnoreCase("")) {
					acknowledgeVO.setTestID(test_ID);
					acknowledgeVO.setTestName(test_Name);
				} else {
					acknowledgeVO.setTestID(test_Group_ID);
					acknowledgeVO.setTestName(test_Group_Name);
				}
				//bom
				if(lab.getEpisodeServiceRenderedTbl()!=null && lab.getEpisodeServiceRenderedTbl().getMatServiceHeaderSpTblForBOM()!=null && lab.getEpisodeServiceRenderedTbl().getMatServiceHeaderSpTblForBOM().getMaterialDesc()!=null){
					acknowledgeVO.setBomName(lab.getEpisodeServiceRenderedTbl().getMatServiceHeaderSpTblForBOM().getMaterialDesc());
				}
				if(lab.getEpisodeServiceRenderedTbl()!=null && lab.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl()!=null && lab.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMtposMara()!=null && !lab.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMtposMara().equals("")){
					acknowledgeVO.setType(lab.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMtposMara());
					
				}
				acknowledgeVO.setStatus("Rejected");
				acknowledgeVO.setOutsourcing(lab.getIsOutsource());
				if(lab.getMasterVendorTbl()!=null){
					acknowledgeVO.setVendorid(lab.getMasterVendorTbl().getVendorId());
				}
				acknowledgeVO.setReason(lab.getReasonForRejection());
				acknowledgeVO.setExpected("-");
				list.add(acknowledgeVO);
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
		return list;
	}
	/**
	 * @param inputVO
	 * @param request
	 * @return list
	 */
	public ArrayList acknowledgeoutsourcesearch(SampleCollectionSearchInputVO inputVO,HttpServletRequest request) {
		
		ArrayList list 			= 	new ArrayList();
		ArrayList patAckOutList	=	new ArrayList();
		SimpleDateFormat sdf	=	new SimpleDateFormat(util.getDateFormat());
		SimpleDateFormat sdf1	=	new SimpleDateFormat("dd/MM/yyyy");
		SimpleDateFormat hsdf	=	new SimpleDateFormat("hh:mm:ss");
		Session session 		=	HibernateUtil.getSessionFactory().openSession();
		try {
			String patientID 	= 	inputVO.getPatientID();
			String dateFrom 	= 	sdf.format(sdf1.parse(inputVO.getDateFrom()));
			String dateTo 		= 	sdf.format(sdf1.parse(inputVO.getDateTo()));
			String testID 		= 	inputVO.getTestID();
			String deptId 		= 	inputVO.getDeptId();
			session.beginTransaction();
			String query 		= 	"";
			query				=	"from LabSampleTbl l where l.isOutsource=1 ";
			if (!patientID.equals("")) {
				query 			= 	query + " and l.patientDetailsTbl.patientId='"+patientID+"'";
			}
			if (!deptId.equals("")){
				
				query 							= query + " and l.episodeServiceRenderedTbl.masterDepartmentTbl.deptId='" + deptId + "'";
			}
			if (!dateFrom.equals("")) {
				query 			=	query+ " and l.dateOfCollection between '"+dateFrom+ "' and '"	+dateTo+"'";
			}
			if (!testID.equals("")) {
				query 			=	query+ " and (l.masterTestTbl.testId="+ testID+ " or l.masterTestgroupTbl.testgroupId="+ testID+ ")";
			}
			patAckOutList			=	(ArrayList)session.createQuery(query).list();
			Iterator it				=	patAckOutList.iterator();
			while (it.hasNext()) {
				String test_Name 		= 	"";
				String test_ID 			= 	"";
				String test_Group_ID 	= 	"";
				String test_Group_Name 	= 	"";
				String fName			=	"";
				String lName			=	"";
				LabSampleTbl lab	=	(LabSampleTbl)it.next();
				if(lab.getMasterTestTbl()!=null){
					test_ID 		= 	lab.getMasterTestTbl().getTestId().toString();
					test_Name 		= 	lab.getMasterTestTbl().getTestDesc();
				}
				if(lab.getMasterTestgroupTbl()!=null){
					test_Group_ID 	= lab.getMasterTestgroupTbl().getTestgroupId().toString();
					test_Group_Name = lab.getMasterTestgroupTbl().getTestGroupDesc();
				}
				SaveAcknowledgeSampleVO acknowledgeVO =	new SaveAcknowledgeSampleVO();
				acknowledgeVO.setUniqueID(lab.getSampleId());
				if(lab.getPatientDetailsTbl()!=null){
					acknowledgeVO.setPatientID(lab.getPatientDetailsTbl().getPatientId());
					if(lab.getPatientDetailsTbl().getFirstName()!=null && !lab.getPatientDetailsTbl().getFirstName().equals("")){
						fName=lab.getPatientDetailsTbl().getFirstName();
					}
					if(lab.getPatientDetailsTbl().getLastName()!=null && !lab.getPatientDetailsTbl().getLastName().equals("")){
						lName=lab.getPatientDetailsTbl().getLastName();
					}
					acknowledgeVO.setPatientName(fName+ "   "+lName);
				}else{
					acknowledgeVO.setPatientID(lab.getDonorDetailsTbl().getDonarId());
					acknowledgeVO.setPatientName(lab.getDonorDetailsTbl().getFirstName()+" "+lab.getDonorDetailsTbl().getLastName());
				}
				if(lab.getEpisodeDetailsTbl()!=null){
					acknowledgeVO.setEpisodeID(lab.getEpisodeDetailsTbl().getEpisodeId());
				}
				acknowledgeVO.setSampleID(lab.getSampleId());
				acknowledgeVO.setDateOfCollection(sdf.format(lab.getDateOfCollection())+" "+hsdf.format(lab.getTimeOfCollection()));
				if (test_Group_ID.equalsIgnoreCase("")) {
					acknowledgeVO.setTestID(test_ID);
					acknowledgeVO.setTestName(test_Name);
				} else {
					acknowledgeVO.setTestID(test_Group_ID);
					acknowledgeVO.setTestName(test_Group_Name);
				}
				//bom
				if(lab.getEpisodeServiceRenderedTbl()!=null && lab.getEpisodeServiceRenderedTbl().getMatServiceHeaderSpTblForBOM()!=null && lab.getEpisodeServiceRenderedTbl().getMatServiceHeaderSpTblForBOM().getMaterialDesc()!=null){
					acknowledgeVO.setBomName(lab.getEpisodeServiceRenderedTbl().getMatServiceHeaderSpTblForBOM().getMaterialDesc());
				}
				if(lab.getEpisodeServiceRenderedTbl()!=null && lab.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl()!=null && lab.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMtposMara()!=null && !lab.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMtposMara().equals("")){
					acknowledgeVO.setType(lab.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMtposMara());
					
				}
				acknowledgeVO.setStatus("OutSourced");
				acknowledgeVO.setOutsourcing(lab.getIsOutsource());
				if(lab.getMasterVendorTbl()!=null){
					acknowledgeVO.setVendorid(lab.getMasterVendorTbl().getVendorId());
					acknowledgeVO.setVendorName(lab.getMasterVendorTbl().getVendorDesc());
				}
				acknowledgeVO.setReason(lab.getReasonForRejection());
				acknowledgeVO.setExpected("-");
				list.add(acknowledgeVO);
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
		return list;
	}
	/**
	 * @param ack
	 * @return i
	 */
	
	public int updateDb(SaveAcknowledgeSampleVO ack) {
		
		Calendar cal 				= 	Calendar.getInstance();
		ArrayList list 				= 	new ArrayList();
		LabSampleTbl lab			=	new LabSampleTbl();
		int i 						= 	0;
		MasterVendorTbl ven			=	new MasterVendorTbl();
		Session session 			=	HibernateUtil.getSessionFactory().openSession();
		try {			
			session.beginTransaction();
			lab						=	(LabSampleTbl)session.createQuery("from LabSampleTbl l where l.sampleId='"+ack.getSampleID()+"'").uniqueResult();
			session.getTransaction().commit();
			if(lab!=null){
				
				lab.setIsAcknowledged(ack.isAcknowledge());
				lab.setReasonForRejection(ack.getReason());
				lab.setIsOutsource(ack.isOutsourcing());
				lab.setIsRejected(ack.isRejection());
				//date of ack is saving
				lab.setDateOfAck(cal.getTime());
				
				if(ack.getVendorid()!=null && !ack.getVendorid().equals("")){
					ven.setVendorId(ack.getVendorid());
					lab.setMasterVendorTbl(ven);
				}
				util.update(lab);
				
				Session session1 		=	HibernateUtil.getSessionFactory().openSession();
				session1.beginTransaction();
				list					=	(ArrayList)session1.createQuery("from LabTestTbl t where t.labSampleTbl.sampleId='"+ack.getSampleID()+"'").list();
				session1.getTransaction().commit();
				Iterator it				=	list.iterator();
				while(it.hasNext()){
					
					LabTestTbl test		=	(LabTestTbl)it.next();
					test.setAcknowledgement(ack.isAcknowledge());
					test.setReasonForRejection(ack.getReason());
					test.setOutsourcing(ack.isOutsourcing());
					test.setRejection(ack.isRejection());
					if(ack.getVendorid()!=null && !ack.getVendorid().equals("")){
						ven.setVendorId(ack.getVendorid());
						test.setMasterVendorTbl(ven);
					}
					boolean flag		=	util.update(test);
					
					if(flag){
						i				=	1;
					}
				}
			}
		} catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
		         if(session.isOpen()){
			session.close();
		         }
		}
		return i;
	}
	//End of sample Acknowledgement
	//START OF RESULT ENTRY METHODS
	
	/**
	 * @param inputVO
	 * @param criteria
	 * @return acknowledged list
	 */
	public ArrayList resultacknowledgesearch(SampleCollectionSearchInputVO inputVO,int criteria) {
		
		ArrayList list 				= 	new ArrayList();
		ArrayList labList 			= 	new ArrayList();
		SimpleDateFormat sdf		=	new SimpleDateFormat(util.getDateFormat());
		SimpleDateFormat sdf1		=	new SimpleDateFormat("dd/MM/yyyy");
		Session session 		=	HibernateUtil.getSessionFactory().openSession();
		try {
			String patientID 		= 	inputVO.getPatientID();
			String dateFrom 		= 	sdf.format(sdf1.parse(inputVO.getDateFrom()));
			String dateTo 			= 	sdf.format(sdf1.parse(inputVO.getDateTo()));
			String testID 			= 	inputVO.getTestID();
			String deptId			=	inputVO.getDeptId();		
			session.beginTransaction();
			String query 			= 	"";
			
			query					=	" from LabSampleTbl l where l.isAcknowledged=1 and l.isRejected=0 and l.sampleId not in (select r.labSampleTbl.sampleId from LabResultTbl r,LabTestTbl t where r.labTestTbl.testRenderedId=t.testRenderedId  and r.reVerification!=1)";
			if (!patientID.equals("")) {
				query 				= 	query + " and l.patientDetailsTbl.patientId='"+patientID+"'";
			}
			
			if (!deptId.equals("")){
				
				query 							= query + " and l.episodeServiceRenderedTbl.masterDepartmentTbl.deptId='" + deptId + "'";
			}
			if (!dateFrom.equals("")) {
				query 				=	query+ " and l.dateOfCollection between '"+dateFrom+ "' and '"	+dateTo+"'";
			}
			if (!testID.equals("")) {
				query 				=	query+ " and (l.masterTestTbl.testId="+ testID+ " or l.masterTestgroupTbl.testgroupId="+ testID+ ")";
			}
			
			labList					=	(ArrayList)session.createQuery(query).list();
			
			Iterator it				=	labList.iterator(); 
			while (it.hasNext()) {
				LabSampleTbl lab	=	(LabSampleTbl)it.next();
				int xx 				= 	1;
				LabResultTbl resultVO 	= 	new LabResultTbl();
				resultVO.setPatientDetailsTbl(lab.getPatientDetailsTbl());
				resultVO.setEpisodeDetailsTbl(lab.getEpisodeDetailsTbl());
				resultVO.setLabSampleTbl(lab);
				resultVO.setStatus("Acknowledged");
				resultVO.setCriteria("0");
				resultVO.setMasterTestTbl(lab.getMasterTestTbl());
				if(lab.getEpisodeServiceRenderedTbl()!=null){
					resultVO.setPriority(lab.getEpisodeServiceRenderedTbl().getPriority().toString());
				}
				resultVO.setMasterTestgroupTbl(lab.getMasterTestgroupTbl());
				ArrayList imageList=new ArrayList();
				int testGId			=	0;
				
				if(lab.getMasterTestgroupTbl()!=null){
					testGId			=	lab.getMasterTestgroupTbl().getTestgroupId();
				}else{
					if(lab.getMasterTestTbl()!=null){
					testGId			=	lab.getMasterTestTbl().getTestId();
					}
				}
				String qry			=	"from LabUploadImagesTbl u where u.patientDetailsTbl.patientId='"+lab.getPatientDetailsTbl().getPatientId()+"' "+
										" and u.episodeDetailsTbl.episodeId='"+lab.getEpisodeDetailsTbl().getEpisodeId()+"' and u.labSampleTbl.sampleId='"+lab.getSampleId()+"' and (u.masterTestgroupTbl.testgroupId='"+testGId+"' or u.masterTestTbl.testId="+testGId+")";
				imageList			=	(ArrayList)session.createQuery(qry).list();
				if(imageList!=null && imageList.size()>0){
					resultVO.setNo_image("Images");
				}else{
					resultVO.setNo_image("-");
				}
				list.add(resultVO);
				xx++;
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
		return list;
	}
	
	
	/**
	 * @param inputVO
	 * @return result list
	 */
	public ArrayList resultenteredsearch(SampleCollectionSearchInputVO inputVO) {
		
		ArrayList list 				= 	new ArrayList();
		ArrayList rsList			=	new ArrayList();
		ArrayList pathList			=	new ArrayList();
		ArrayList finalList	=	new ArrayList();
		SimpleDateFormat sdf		=	new SimpleDateFormat(util.getDateFormat());
		SimpleDateFormat sdf1		=	new SimpleDateFormat("dd/MM/yyyy");
		Session session 			=	HibernateUtil.getSessionFactory().openSession();
		try {
			String patientID 		= 	inputVO.getPatientID();
			String dateFrom 		= 	sdf.format(sdf1.parse(inputVO.getDateFrom()));
			String dateTo 			= 	sdf.format(sdf1.parse(inputVO.getDateTo()));
			String testID 			= 	inputVO.getTestID();
			String deptId			=	inputVO.getDeptId();			
			session.beginTransaction();
			boolean firstClause 	= 	true;			
			StringBuffer queryBuf  	= new StringBuffer(" select l.patientDetailsTbl.patientId,(select p.firstName from PatientDetailsTbl p where p.patientId=l.patientDetailsTbl.patientId),l.episodeDetailsTbl.episodeId,l.labSampleTbl.sampleId,l.masterTestgroupTbl.testgroupId,(select testGroupDesc from MasterTestgroupTbl where testgroupId=l.masterTestgroupTbl.testgroupId) from LabResultTbl l ");
			if(!patientID.equals("")){	
				queryBuf.append(" where l.patientDetailsTbl.patientId='"+patientID+"'");
	            firstClause 		= 	false;
			}
			if (!deptId.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append("  l.labSampleTbl.episodeServiceRenderedTbl.masterDepartmentTbl.deptId='"+deptId+"'");
				 firstClause 		= 	false;
			}
   				
			if(!dateFrom.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
		  		queryBuf.append("  "+util.getDateFunction()+"(l.generatedDate) between '"+dateFrom+ "' and '"	+dateTo+"'");
		        firstClause 		= 	false;
			}
			
			if(!dateFrom.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
		  		queryBuf.append(" l.masterTestgroupTbl.testgroupId is not null");
		        firstClause 		= 	false;
			}
			
			if(!testID.equals("")){	
				queryBuf.append(firstClause ? " where " : " and ");
		  		queryBuf.append(" (  l.masterTestTbl.testId="+ testID+ " or l.masterTestgroupTbl.testgroupId="+ testID+ ")");
		        firstClause 		= 	false;
			}
			queryBuf.append(" group by l.patientDetailsTbl.patientId,l.episodeDetailsTbl.episodeId,l.labSampleTbl.sampleId,l.masterTestgroupTbl.testgroupId");
			String hqlQuery 		= 	queryBuf.toString();
			rsList					=	(ArrayList)session.createQuery(hqlQuery).list();
			
			
			
			ArrayList rsList1		=	new ArrayList();
			boolean firstClause1	=	true;
			StringBuffer queryBuf1  	= new StringBuffer(" select l.patientDetailsTbl.patientId,(select p.firstName from PatientDetailsTbl p where p.patientId=l.patientDetailsTbl.patientId),l.episodeDetailsTbl.episodeId,l.labSampleTbl.sampleId,l.masterTestTbl.testId,(select testDesc from MasterTestTbl where testId=l.masterTestTbl.testId) from LabResultTbl l ");
			if(!patientID.equals("")){	
				queryBuf1.append(" where l.patientDetailsTbl.patientId='"+patientID+"'");
				firstClause1 		= 	false;
			}
			if (!deptId.equals("")){
				queryBuf1.append(firstClause1 ? " where " : " and ");
				queryBuf1.append("  l.labSampleTbl.episodeServiceRenderedTbl.masterDepartmentTbl.deptId='"+deptId+"'");
				firstClause1 		= 	false;
			}
   				
			if(!dateFrom.equals("")){
				queryBuf1.append(firstClause1 ? " where " : " and ");
				queryBuf1.append("  "+util.getDateFunction()+"(l.generatedDate) between '"+dateFrom+ "' and '"	+dateTo+"'");
		  		firstClause1 		= 	false;
			}
			
			if(!dateFrom.equals("")){
				queryBuf1.append(firstClause1 ? " where " : " and ");
				queryBuf1.append(" l.masterTestgroupTbl.testgroupId is null");
		  		firstClause1 		= 	false;
			}
			
			if(!testID.equals("")){	
				queryBuf1.append(firstClause1 ? " where " : " and ");
				queryBuf1.append(" (  l.masterTestTbl.testId="+ testID+ " or l.masterTestgroupTbl.testgroupId="+ testID+ ")");
		  		firstClause1 		= 	false;
			}
			queryBuf1.append(" group by l.patientDetailsTbl.patientId,l.episodeDetailsTbl.episodeId,l.labSampleTbl.sampleId,l.masterTestTbl.testId");
			String hqlQuery1 		= 	queryBuf1.toString();
			rsList1					=	(ArrayList)session.createQuery(hqlQuery1).list();
			
			session.getTransaction().commit();
			
			Iterator it 			= 	rsList.iterator();
			while (it.hasNext()) {
				Object[] obj=(Object[])it.next();
				LabResultTbl resultVO	=	new LabResultTbl();
				LabSampleTbl sample=new LabSampleTbl();
				PatientDetailsTbl pat=new PatientDetailsTbl();
				EpisodeDetailsTbl epd=new EpisodeDetailsTbl();
				MasterTestgroupTbl testGroup=new MasterTestgroupTbl();
				if(obj[0]!=null){
					pat.setPatientId(obj[0].toString());
				}
				if(obj[1]!=null){
					pat.setFirstName(obj[1].toString());
				}
				resultVO.setPatientDetailsTbl(pat);
				if(obj[2]!=null){
					epd.setEpisodeId(obj[2].toString());
					resultVO.setEpisodeDetailsTbl(epd);
				}
				if(obj[3]!=null){
					sample.setSampleId(obj[3].toString());
					resultVO.setLabSampleTbl(sample);
				}
				if(obj[4]!=null){
					testGroup.setTestgroupId(Integer.parseInt(obj[4].toString()));
					if(obj[5]!=null){
						testGroup.setTestGroupDesc(obj[5].toString());
					}
					resultVO.setMasterTestgroupTbl(testGroup);
				}
				resultVO.setStatus("Result Entered");
				list.add(resultVO);
			}
			
			
			Iterator it1 			= 	rsList1.iterator();
			while (it1.hasNext()) {
				Object[] obj=(Object[])it1.next();
				LabResultTbl resultVO	=	new LabResultTbl();
				LabSampleTbl sample=new LabSampleTbl();
				PatientDetailsTbl pat=new PatientDetailsTbl();
				EpisodeDetailsTbl epd=new EpisodeDetailsTbl();
				MasterTestTbl test=new MasterTestTbl();
				if(obj[0]!=null){
					pat.setPatientId(obj[0].toString());
				}
				if(obj[1]!=null){
					pat.setFirstName(obj[1].toString());
				}
				resultVO.setPatientDetailsTbl(pat);
				if(obj[2]!=null){
					epd.setEpisodeId(obj[2].toString());
					resultVO.setEpisodeDetailsTbl(epd);
				}
				if(obj[3]!=null){
					sample.setSampleId(obj[3].toString());
					resultVO.setLabSampleTbl(sample);
				}
				if(obj[4]!=null){
					test.setTestId(Integer.parseInt(obj[4].toString()));
					if(obj[5]!=null){
						test.setTestDesc(obj[5].toString());
					}
					resultVO.setMasterTestTbl(test);
				}
				resultVO.setStatus("Result Entered");
				list.add(resultVO);
				
			}
			
			
			Iterator it2 			= 	list.iterator();
			while (it2.hasNext()) {
				LabResultTbl resultVO	=	(LabResultTbl)it2.next();
				int testGId			=	0;
				if(resultVO.getMasterTestgroupTbl()!=null){
					testGId			=	resultVO.getMasterTestgroupTbl().getTestgroupId();
				}else{
					testGId=resultVO.getMasterTestTbl().getTestId();
				}
				Session session1 		=	HibernateUtil.getSessionFactory().openSession();
				session1.beginTransaction();
				String pathQuery	=	"select u.path from LabUploadImagesTbl u where u.patientDetailsTbl.patientId='"+resultVO.getPatientDetailsTbl().getPatientId()+"' " +
										" and u.episodeDetailsTbl.episodeId='"+resultVO.getEpisodeDetailsTbl().getEpisodeId()+"' and u.labSampleTbl.sampleId='"+resultVO.getLabSampleTbl().getSampleId()+"'" +
										" and (u.masterTestgroupTbl.testgroupId="+testGId+" or u.masterTestTbl.testId="+testGId+")";
				pathList			=	(ArrayList)session1.createQuery(pathQuery).list(); 
				session1.getTransaction().commit();
				
				Iterator pit		=	pathList.iterator();
				String image		= 	"-";
				String path 		= 	"-";
				int no_image 		= 	1;
				while (pit.hasNext()) {
					String img	=	(String)pit.next();
					if (image.equals("-")) {
						path 		=	img;
						image 		= 	"Image" + no_image;
					} else {
						path 		= 	path + "," + img;
						image 		= 	image + "," + "Image" + no_image;
					}
					no_image++;
				}
				resultVO.setPath(path);
				resultVO.setNo_image(image);
				finalList.add(resultVO);
				
			}
		} catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
		         if(session.isOpen()){
			session.close();
		         }
		}
		return finalList;
	}
	
	
	public ArrayList resulReverifiedsearch(SampleCollectionSearchInputVO inputVO) {
		
		
		ArrayList list 				= 	new ArrayList();
		ArrayList rsList			=	new ArrayList();
		ArrayList pathList			=	new ArrayList();
		SimpleDateFormat sdf		=	new SimpleDateFormat(util.getDateFormat());
		SimpleDateFormat sdf1		=	new SimpleDateFormat("dd/MM/yyyy");
		Session session 		=	HibernateUtil.getSessionFactory().openSession();
		try {
			String patientID 		= 	inputVO.getPatientID();
			String dateFrom 		= 	sdf.format(sdf1.parse(inputVO.getDateFrom()));
			String dateTo 			= 	sdf.format(sdf1.parse(inputVO.getDateTo()));
			String testID 			= 	inputVO.getTestID();
			String deptId 			= 	inputVO.getDeptId();
			session.beginTransaction();
			
			StringBuffer queryBuf  	= new StringBuffer(" from LabResultTbl l where l.reVerification=1");
			if(!patientID.equals("")){	
				queryBuf.append(" and l.patientDetailsTbl.patientId='"+patientID+"'");
			}
			if (!deptId.equals("")){
				
				queryBuf.append(" and l.labSampleTbl.episodeServiceRenderedTbl.masterDepartmentTbl.deptId='"+deptId+"'");
			}
   				
			if(!dateFrom.equals("")){
		  		queryBuf.append(" and "+util.getDateFunction()+"(l.generatedDate) between '"+dateFrom+ "' and '"	+dateTo+"'");
			}
			if(!testID.equals("")){	
		  		queryBuf.append(" ( and l.masterTestTbl.testId="+ testID+ " or l.masterTestgroupTbl.testgroupId="+ testID+ ")");
			}
			String hqlQuery 		= 	queryBuf.toString();
			rsList					=	(ArrayList)session.createQuery(hqlQuery).list();
			
			Iterator it 			= 	rsList.iterator();
			while (it.hasNext()) {
				LabResultTbl resultVO	=	(LabResultTbl)it.next();
				resultVO.setStatus("ReVerification");
				
				int testGId			=	0;
				if(resultVO.getMasterTestgroupTbl()!=null){
					testGId			=	resultVO.getMasterTestgroupTbl().getTestgroupId();
				}else{
					testGId=resultVO.getMasterTestTbl().getTestId();
				}
				String pathQuery	=	"select u.path from LabUploadImagesTbl u where u.patientDetailsTbl.patientId='"+resultVO.getPatientDetailsTbl().getPatientId()+"' " +
										" and u.episodeDetailsTbl.episodeId='"+resultVO.getEpisodeDetailsTbl().getEpisodeId()+"' and u.labSampleTbl.sampleId='"+resultVO.getLabSampleTbl().getSampleId()+"'" +
										" and (u.masterTestgroupTbl.testgroupId="+testGId+" or u.masterTestTbl.testId="+testGId+")";
				pathList			=	(ArrayList)session.createQuery(pathQuery).list(); 
				
				Iterator pit		=	pathList.iterator();
				String image		= 	"-";
				String path 		= 	"-";
				int no_image 		= 	1;
				while (pit.hasNext()) {
					String obj	=	(String)pit.next();
					if (image.equals("-")) {
						path 		=	obj;
						image 		= 	"Image" + no_image;
					} else {
						path 		= 	path + "," + obj;
						image 		= 	image + "," + "Image" + no_image;
					}
					no_image++;
				}
				resultVO.setPath(path);
				resultVO.setNo_image(image);
				list.add(resultVO);
				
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
	/**
	 * @param pid
	 * @param eid
	 * @param sid
	 * @param tid
	 * @param testID
	 * @return count
	 */
	public int selectImage(String pid, String eid, String sid,String tid, String testID) {
		
		int count 					= 	0;
		ArrayList list				=	new ArrayList();
		Session session 			=	HibernateUtil.getSessionFactory().openSession();
		try {			
			session.beginTransaction();
            String qry				=	"from LabUploadImagesTbl u where u.patientDetailsTbl.patientId='"+pid+"' and u.episodeDetailsTbl.episodeId='"+eid+"' and u.labSampleTbl.sampleId='"+sid+"' and (u.masterTestgroupTbl.testgroupId='"+tid+"' or u.masterTestTbl.testId="+testID+")";
            list					=	(ArrayList)session.createQuery(qry).list();
            if (list!=null && list.size()>0) {
				count 				=	list.size();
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
		return count;
	}
	
	
	/**
	 * @param pid
	 * @param eid
	 * @param sid
	 * @param imid
	 * @param path
	 * @param tid
	 * @param testid
	 * @return flag
	 */
	public boolean updateImage(String pid,String eid,String sid,int imid,String path, String tid,String testid) {
		
		boolean flag 				= 	true;		
		try {
			LabUploadImagesTbl labUp=	new LabUploadImagesTbl();
			PatientDetailsTbl pat	=	new PatientDetailsTbl();
			EpisodeDetailsTbl epd	=	new EpisodeDetailsTbl();
			LabSampleTbl lab		=	new LabSampleTbl();
			MasterTestgroupTbl tg	=	new MasterTestgroupTbl();
			MasterTestTbl test		=	new MasterTestTbl();
			if(pid!=null && !pid.equals("")){
				pat.setPatientId(pid);
				labUp.setPatientDetailsTbl(pat);
			}
			if(eid!=null && !eid.equals("")){
				epd.setEpisodeId(eid);
				labUp.setEpisodeDetailsTbl(epd);
			}
			if(sid!=null && !sid.equals("")){
				lab.setSampleId(sid);
				labUp.setLabSampleTbl(lab);
			}	
			if(tid!=null && !tid.equals("") && !tid.equalsIgnoreCase("0")){
				tg.setTestgroupId(Integer.parseInt(tid));
				labUp.setMasterTestgroupTbl(tg);
			}
			if(testid!=null && !testid.equals("") && !testid.equalsIgnoreCase("0")){
				test.setTestId(Integer.parseInt(testid));
				labUp.setMasterTestTbl(test);
			}
			labUp.setImageId(imid);
			labUp.setPath(path);
			util.save(labUp);
		} catch(Exception e){			
			log.error(e);
		}		
       return flag;
	}
	/**
	 * @param tgrpID
	 * @param tID
	 * @param patID
	 * @param sampID
	 * @param episodeID
	 * @param labID
	 * @return test params list
	 */
	public ArrayList getTestDetails(String tgrpID, String tID,String patID,String sampID,String episodeID,String gender,int age,Date PatientDOB){
	  	
		
		ArrayList  testList 	= 	new ArrayList();
		Session  session 		= 	HibernateUtil.getSessionFactory().openSession();
	  	try{	  		
	  		session.beginTransaction();
	  		if(!tID.equals("0")){
	  			ArrayList tList		=	new ArrayList();
	  			tList				=	(ArrayList)session.createQuery("from AssignParametersTbl a where a.masterTestTbl.testId="+tID+"").list();
	  			
	  			if(tList!=null && tList.size()>0){
	  				Iterator tit	=	tList.iterator();
	  				while(tit.hasNext()){
	  					AssignParametersTbl as	=	(AssignParametersTbl)tit.next();
	  					LabResultTbl re			=	new LabResultTbl();
	  					PatientDetailsTbl pat	=	new PatientDetailsTbl();
	  					pat.setPatientId(patID);
		  				re.setPatientDetailsTbl(pat);
	  					LabSampleTbl labs		=	new LabSampleTbl();
	  					labs.setSampleId(sampID);
	  					re.setLabSampleTbl(labs);
		  				EpisodeDetailsTbl epd	=	new EpisodeDetailsTbl();
		  				epd.setEpisodeId(episodeID);
		  				re.setEpisodeDetailsTbl(epd);
		  				re.setMasterTestTbl(as.getMasterTestTbl());
		  				re.setMasterTestParametersTbl(as.getMasterTestParametersTbl());
		  				if(as.getMasterTestParametersTbl()!=null && as.getMasterTestParametersTbl().getResultType()!=null && as.getMasterTestParametersTbl().getResultType().equalsIgnoreCase("value")){
		  					re.setQuantitative(true);
		  				}else if(as.getMasterTestParametersTbl()!=null && as.getMasterTestParametersTbl().getResultType()!=null && as.getMasterTestParametersTbl().getResultType().equalsIgnoreCase("Fixed")){
		  					re.setQualitative(true);
		  				}
		  				if(as.getMasterTestParametersTbl().getMasterUomSpTbl()!=null){
		  					re.setUom(as.getMasterTestParametersTbl().getMasterUomSpTbl().getUomSpDesc());
		  				}
		  				re.setResult(as.getMasterTestParametersTbl().getQualitativeResult());
		  				ArrayList<ParametersValueTbl> paramList	= (ArrayList<ParametersValueTbl>)session.createQuery("from ParametersValueTbl a where a.masterTestParametersTbl.testParamId="+as.getMasterTestParametersTbl().getTestParamId()).list();
		  				
		  				
		  				ArrayList<ParametersValueTbl> finalParamList	= 	new ArrayList<ParametersValueTbl>();
		  				Iterator it =	paramList.iterator();
		  				while (it.hasNext()) {
		  					long fromAge	=	0;
		  					long toAge		=	0;
		  					ParametersValueTbl type = (ParametersValueTbl) it.next();
		  					
		  					
		  				    ExpiryDateCheck  edc  =  new   ExpiryDateCheck();
		  				    Long diffDays  =  edc.dateDifference(PatientDOB);
		  				   
		  				    if(type!=null && type.getUnitFromAge()!=null && type.getUnitToAge()!=null){
			  				    if(type.getUnitFromAge().equalsIgnoreCase("day(s)")){
			  				    	fromAge	=	type.getFromAge();
			  				    	
			  				    }
			  				    if(type.getUnitFromAge().equalsIgnoreCase("week(s)")){
			  				    	fromAge	=	type.getFromAge()*7;
			  				    	
			  				    }
			  				    if(type.getUnitFromAge().equalsIgnoreCase("month(s)")){
			  				    	fromAge	=	type.getFromAge()*30;
			  				    	
			  				    }
			  				    if(type.getUnitFromAge().equalsIgnoreCase("year(s)")){
			  				    	fromAge	=	type.getFromAge()*30*12;
			  				    	
			  				    }
			  				    if(type.getUnitToAge().equalsIgnoreCase("day(s)")){
			  				    	toAge	=	type.getToAge();
			  				    	
			  				    }
			  				    if(type.getUnitToAge().equalsIgnoreCase("week(s)")){
			  				
			  				    	toAge	=	type.getToAge()*7;
			  				    	
			  				    }
			  				    if(type.getUnitToAge().equalsIgnoreCase("month(s)")){
			  				    	toAge	=	type.getToAge()*30;
			  				   	
			  				    }
			  				    if(type.getUnitToAge().equalsIgnoreCase("year(s)")){
			  				    	toAge	=	type.getToAge()*30*12;
			  				    	
			  				    }
		  				    }    
		  				    if((fromAge<diffDays && diffDays<toAge) || (type!=null && type.getMasterHumanTypeTbl()!=null)){
		  				    	if(type!=null && type.getMasterHumanTypeTbl()!=null){
		  				    		
		  				    		
		  				    		
		  				    		if(type.getMasterHumanTypeTbl().getHumanTypeDesc().equalsIgnoreCase(gender)){
		  				    			
		  				    			finalParamList.add(type);
		  				    		}else if(fromAge>=(18*30*12 ) &&  type.getMasterHumanTypeTbl().getHumanTypeDesc().equalsIgnoreCase("Adult")){
		  				    			
		  				    			finalParamList.add(type);
		  				    		}else if(fromAge<=30 && type.getMasterHumanTypeTbl().getHumanTypeDesc().equalsIgnoreCase("Newborn") ){
		  				    			
		  				    			finalParamList.add(type);
		  				    		}else if((fromAge>=31 && fromAge<=(30*12)) &&  type.getMasterHumanTypeTbl().getHumanTypeDesc().equalsIgnoreCase("Infant") ){
		  				    			
		  				    			finalParamList.add(type);
		  				    		}else if((fromAge>(30*12) && fromAge<(18*12*30)) && type.getMasterHumanTypeTbl().getHumanTypeDesc().equalsIgnoreCase("Children")){
		  				    			
		  				    			finalParamList.add(type);
		  				    		}
		  				    	}else{
		  				    		
		  				    		finalParamList.add(type);
		  				    	}
		  				    }else{
		  				    	
		  				    	finalParamList.add(type);
		  				   } 
		  				  
						}
		  				
		  				if(finalParamList!=null && !finalParamList.equals("")){
		  					re.setParamValuesList(finalParamList);
		  				}
		  				
		  				testList.add(re);
		  				
		  			}
	  			}
	  		}else if(!tgrpID.equals("0")){
	  			
	  			ArrayList tgList				=	new ArrayList();
	  			tgList							=	(ArrayList)session.createQuery("from MasterTestgroupTestTbl t where t.masterTestgroupTbl.testgroupId="+tgrpID+" order by t.testgroupTestId").list();
	  			
	  			if(tgList!=null && tgList.size()>0){
	  				Iterator tgit				=	tgList.iterator();
	  				while(tgit.hasNext()){
	  					MasterTestgroupTestTbl tgt	=	(MasterTestgroupTestTbl)tgit.next();
	  					LabResultTbl re				=	new LabResultTbl();
	  					PatientDetailsTbl pat		=	new PatientDetailsTbl();
	  					pat.setPatientId(patID);
		  				re.setPatientDetailsTbl(pat);
		  				LabSampleTbl labs			=	new LabSampleTbl();
	  					labs.setSampleId(sampID);
	  					re.setLabSampleTbl(labs);
		  				EpisodeDetailsTbl epd		=	new EpisodeDetailsTbl();
		  				epd.setEpisodeId(episodeID);
		  				re.setEpisodeDetailsTbl(epd);
		  				re.setMasterTestgroupTbl(tgt.getMasterTestgroupTbl());
		  				re.setMasterTestTbl(tgt.getMasterTestTbl());
		  				ArrayList paramList			=	new ArrayList();
		  				paramList					=	(ArrayList)session.createQuery("from AssignParametersTbl a where a.masterTestTbl.testId="+tgt.getMasterTestTbl().getTestId()+"").list();
	  					
	  					
		  				Iterator teIt				=	paramList.iterator();
	  					while(teIt.hasNext()){
	  						AssignParametersTbl asgn=	(AssignParametersTbl)teIt.next();
	  						re.setMasterTestParametersTbl(asgn.getMasterTestParametersTbl());
	  						if(asgn.getMasterTestParametersTbl()!=null && asgn.getMasterTestParametersTbl().getResultType()!=null && asgn.getMasterTestParametersTbl().getResultType().equalsIgnoreCase("value")){
			  					re.setQuantitative(true);
			  				}else if(asgn.getMasterTestParametersTbl()!=null && asgn.getMasterTestParametersTbl().getResultType()!=null && asgn.getMasterTestParametersTbl().getResultType().equalsIgnoreCase("Fixed")){
			  					re.setQualitative(true);
			  				}
			  				if(asgn.getMasterTestParametersTbl().getMasterUomSpTbl()!=null){
			  					re.setUom(asgn.getMasterTestParametersTbl().getMasterUomSpTbl().getUomSpDesc());
			  				}
			  				re.setResult(asgn.getMasterTestParametersTbl().getQualitativeResult());
			  				ArrayList<ParametersValueTbl> paramList1	= (ArrayList<ParametersValueTbl>)session.createQuery("from ParametersValueTbl a where a.masterTestParametersTbl.testParamId="+asgn.getMasterTestParametersTbl().getTestParamId()).list();
			  				
			  				
			  				ArrayList<ParametersValueTbl> finalParamList	= 	new ArrayList<ParametersValueTbl>();
			  				Iterator it =	paramList1.iterator();
			  				while (it.hasNext()) {
			  					long fromAge	=	0;
			  					long toAge		=	0;
			  					ParametersValueTbl type = (ParametersValueTbl) it.next();
			  					
			  				    ExpiryDateCheck  edc  =  new   ExpiryDateCheck();
			  				    Long diffDays  =  edc.dateDifference(PatientDOB);
			  				    
			  				    
			  				  if(type!=null && type.getUnitFromAge()!=null && type.getUnitToAge()!=null){
				  				    if(type.getUnitFromAge().equalsIgnoreCase("day(s)")){
				  				    	fromAge	=	type.getFromAge();
				  				    	
				  				    }
				  				    if(type.getUnitFromAge().equalsIgnoreCase("week(s)")){
				  				    	fromAge	=	type.getFromAge()*7;
				  				    	
				  				    }
				  				    if(type.getUnitFromAge().equalsIgnoreCase("month(s)")){
				  				    	fromAge	=	type.getFromAge()*30;
				  				    	
				  				    }
				  				    if(type.getUnitFromAge().equalsIgnoreCase("year(s)")){
				  				    	fromAge	=	type.getFromAge()*30*12;
				  				    	
				  				    }
				  				    if(type.getUnitToAge().equalsIgnoreCase("day(s)")){
				  				    	toAge	=	type.getToAge();
				  				    	
				  				    }
				  				    if(type.getUnitToAge().equalsIgnoreCase("week(s)")){
				  				
				  				    	toAge	=	type.getToAge()*7;
				  				    	
				  				    }
				  				    if(type.getUnitToAge().equalsIgnoreCase("month(s)")){
				  				    	toAge	=	type.getToAge()*30;
				  				   	
				  				    }
				  				    if(type.getUnitToAge().equalsIgnoreCase("year(s)")){
				  				    	toAge	=	type.getToAge()*30*12;
				  				    	
				  				    }
			  				    }    
			  				    if((fromAge<diffDays && diffDays<toAge) || (type!=null && type.getMasterHumanTypeTbl()!=null)){
			  				    	if(type!=null && type.getMasterHumanTypeTbl()!=null){
			  				    		
			  				    		
			  				    		
			  				    		if(type.getMasterHumanTypeTbl().getHumanTypeDesc().equalsIgnoreCase(gender)){
			  				    			
			  				    			finalParamList.add(type);
			  				    		}else if(fromAge>=(18*30*12 ) &&  type.getMasterHumanTypeTbl().getHumanTypeDesc().equalsIgnoreCase("Adult")){
			  				    			
			  				    			finalParamList.add(type);
			  				    		}else if(fromAge<=30 && type.getMasterHumanTypeTbl().getHumanTypeDesc().equalsIgnoreCase("Newborn") ){
			  				    			
			  				    			finalParamList.add(type);
			  				    		}else if((fromAge>=31 && fromAge<=(30*12)) &&  type.getMasterHumanTypeTbl().getHumanTypeDesc().equalsIgnoreCase("Infant") ){
			  				    			
			  				    			finalParamList.add(type);
			  				    		}else if((fromAge>(30*12) && fromAge<(18*12*30)) && type.getMasterHumanTypeTbl().getHumanTypeDesc().equalsIgnoreCase("Children")){
			  				    			
			  				    			finalParamList.add(type);
			  				    		}
			  				    	}else{
			  				    		
			  				    		finalParamList.add(type);
			  				    	}
			  				    }else{
			  				    	
			  				    	finalParamList.add(type);
			  				    }
							}
			  				
			  				re.setParamValuesList(finalParamList);
	  						testList.add(re);
	  					}
	  				}
	  				
	  			}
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
	  	return testList;
	  }
	   /**
	 * @param patientID
	 * @param sampleID
	 * @param testgroupID
	 * @param testID
	 * @param episodeID
	 * @return test rendered list
	 */
	public ArrayList testRenderedList(String patientID,String sampleID,String testgroupID,String testID,String episodeID){
		
		ArrayList list					=	new ArrayList();
		   ArrayList testRenList 		=	 new ArrayList();
		   Session session 				= 	HibernateUtil.getSessionFactory().openSession();
	   	 	try{	   	 		
	   	 		session.beginTransaction();
String qry="select l.testRenderedId from LabTestTbl l where l.labSampleTbl.patientDetailsTbl.patientId='"+patientID+"' "+
	   	 				" and l.labSampleTbl.episodeDetailsTbl.episodeId='"+episodeID+"' and l.labSampleTbl.sampleId='"+sampleID+"' "+
	   	 			  	" and (l.masterTestgroupTbl.testgroupId="+testgroupID+" or l.masterTestTbl.testId="+testID+")"; 
	   	 		list						=	(ArrayList)session.createQuery(qry).list();
	   	 		Iterator it					=	list.iterator();
	   	 		while(it.hasNext()){
	   	 			String obj				=	(String)it.next();  
	   	 			testRenList.add(obj);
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
	   	 return testRenList;
	}
	   /**
	 * @param result
	 */
	public void getUpdateLabTestDetails(LabResultTbl result) {
		
		Session session			=	HibernateUtil.getSessionFactory().openSession();
		try {	
			session.beginTransaction();
			session.createQuery("update  LabTestTbl l set l.resultFlag=true  where l.testRenderedId='"+result.getLabTestTbl().getTestRenderedId()+"'").executeUpdate();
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
	}
	/**
	 * @param tgrpID
	 * @param tID
	 * @param patID
	 * @param sampID
	 * @param episodeID
	 * @param labID
	 * @return test list
	 */
	public ArrayList showTestDetails(String tgrpID, String tID,String patID,String sampID,String episodeID,String resultid){
		
		ArrayList testList 			= 	new ArrayList();
		Session  session = HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();
			boolean firstClause 	= 	true;
			StringBuffer queryBuf  	= new StringBuffer(" from LabResultTbl l");
			if(!patID.equals("")){	
				queryBuf.append(" where l.patientDetailsTbl.patientId='"+patID+"'");
	            firstClause 		= 	false;
			}
			if(!episodeID.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" l.episodeDetailsTbl.episodeId='"+episodeID+"'");
	            firstClause 		= 	false;
			}
			if(!sampID.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" l.labSampleTbl.sampleId='"+sampID+"'");
	            firstClause 		= 	false;
			}
   			if(!tgrpID.equals("")){	
				queryBuf.append(firstClause ? " where " : " and ");
		  		queryBuf.append(" (l.masterTestTbl.testId="+ tID+ " or l.masterTestgroupTbl.testgroupId="+ tgrpID+ ")");
		        firstClause 		= 	false;
			}
			
			if(!resultid.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
		  		queryBuf.append(" l.resultId='"+resultid+"'");
		        firstClause 		= 	false;
			} 
			String hqlQuery 		= 	queryBuf.toString();      
	  		testList=(ArrayList)session.createQuery(hqlQuery).list();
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
		return testList;
	}
	//End of Lab result Entry
	
	
	//Start of result authorization
	
	/**
	 * @param inputVO
	 * @return list
	 */
	public ArrayList resultauthorisedenteredsearch(SampleCollectionSearchInputVO inputVO) {
		
		ArrayList list 				= 	new ArrayList();
		ArrayList tglist 			= 	new ArrayList();
		ArrayList tlist 			= 	new ArrayList();
		SimpleDateFormat sdf		=	new SimpleDateFormat(util.getDateFormat());
		SimpleDateFormat sdf1		=	new SimpleDateFormat("dd/MM/yyyy");
		Session session 			=	HibernateUtil.getSessionFactory().openSession();
		try {
			String patientID 		= 	inputVO.getPatientID();
			String dateFrom 		= 	sdf.format(sdf1.parse(inputVO.getDateFrom()));
			String dateTo 			= 	sdf.format(sdf1.parse(inputVO.getDateTo()));
			String testID 			= 	inputVO.getTestID();
			String deptId			=	inputVO.getDeptId();			
			session.beginTransaction();
			String query 			= 	"";
			
			query					=	"select l.patientDetailsTbl.patientId," +
					"(select p.firstName from PatientDetailsTbl p where p.patientId=l.patientDetailsTbl.patientId)," +
					"(select p.dob from PatientDetailsTbl p where p.patientId=l.patientDetailsTbl.patientId)," +
					"(select p.masterGenderTbl.genderId from PatientDetailsTbl p where p.patientId=l.patientDetailsTbl.patientId)," +
					"(select p.masterGenderTbl.genderDesc from PatientDetailsTbl p where p.patientId=l.patientDetailsTbl.patientId)," +
					"l.episodeDetailsTbl.episodeId," +
					"l.labSampleTbl.sampleId," +
					"l.masterTestgroupTbl.testgroupId," +
					"(select testGroupDesc from MasterTestgroupTbl where testgroupId=l.masterTestgroupTbl.testgroupId)," +
					"l.status, l.labSampleTbl.episodeServiceRenderedTbl.priority from LabResultTbl l  where l.authorization=0 and l.deAuthorization=0 and l.reVerification!=1";
			if (!patientID.equals("")) {
				if(patientID.contains("CH") || patientID.contains("EXT")){
					query 				= 	query + " and l.patientDetailsTbl.patientId='"+patientID+"'";
				}else if(patientID.contains("DRGN")){
					query 				=	 query + " and l.donorDetailsTbl.donarId='" + patientID + "'";
				}
			}
			if (!deptId.equals("")){
				query 							= query + " and l.labSampleTbl.episodeServiceRenderedTbl.masterDepartmentTbl.deptId='" + deptId + "'";
			}
			if (!dateFrom.equals("")) {
				query 				=	query+ " and "+util.getDateFunction()+"(l.generatedDate) between '"+ dateFrom	+ "' and '"	+ dateTo+ "'";
			}
			if (!testID.equals("")) {
				query 				=	query+ " and (l.masterTestTbl.testId="+ testID+ " or l.masterTestgroupTbl.testgroupId="+ testID+ ")";
			}
			query 				=	query+" and l.masterTestgroupTbl.testgroupId is not null ";
			query					=	query+" group by l.patientDetailsTbl.patientId,l.episodeDetailsTbl.episodeId,l.labSampleTbl.sampleId,l.masterTestgroupTbl.testgroupId,l.status,l.labSampleTbl.episodeServiceRenderedTbl.priority";
			tglist					=	(ArrayList)session.createQuery(query).list();
			Iterator it 			= 	tglist.iterator();
			while (it.hasNext()) {
				Object[] obj=(Object[])it.next();
				LabResultTbl resultVO	=	new LabResultTbl();
				LabSampleTbl sample=new LabSampleTbl();
				PatientDetailsTbl pat=new PatientDetailsTbl();
				EpisodeDetailsTbl epd=new EpisodeDetailsTbl();
				MasterTestgroupTbl testGroup=new MasterTestgroupTbl();
				MasterGenderTbl gender=new MasterGenderTbl();
				if(obj[0]!=null){
					pat.setPatientId(obj[0].toString());
				}
				if(obj[1]!=null){
					pat.setFirstName(obj[1].toString());
				}
				if(obj[2]!=null){
					pat.setDob((Date)obj[2]);
				}
				if(obj[3]!=null){
					gender.setGenderId(Integer.parseInt(obj[3].toString()));
				}
				if(obj[4]!=null){
					gender.setGenderDesc(obj[4].toString());
				}
				pat.setMasterGenderTbl(gender);
				resultVO.setPatientDetailsTbl(pat);
				if(obj[5]!=null){
					epd.setEpisodeId(obj[5].toString());
					resultVO.setEpisodeDetailsTbl(epd);
				}
				if(obj[6]!=null){
					sample.setSampleId(obj[6].toString());
					resultVO.setLabSampleTbl(sample);
				}
				if(obj[7]!=null){
					testGroup.setTestgroupId(Integer.parseInt(obj[7].toString()));
					if(obj[8]!=null){
						testGroup.setTestGroupDesc(obj[8].toString());
					}
					resultVO.setMasterTestgroupTbl(testGroup);
				}
				resultVO.setStatus(obj[9].toString());
				//for priority
				resultVO.setPriority(obj[10].toString());
				list.add(resultVO);
			}
			
			
			String query1 			= 	"";
			
			query1					=	"select l.patientDetailsTbl.patientId," +
					"(select p.firstName from PatientDetailsTbl p where p.patientId=l.patientDetailsTbl.patientId)," +
					"(select p.dob from PatientDetailsTbl p where p.patientId=l.patientDetailsTbl.patientId)," +
					"(select p.masterGenderTbl.genderId from PatientDetailsTbl p where p.patientId=l.patientDetailsTbl.patientId)," +
					"(select p.masterGenderTbl.genderDesc from PatientDetailsTbl p where p.patientId=l.patientDetailsTbl.patientId)," +
					"l.episodeDetailsTbl.episodeId," +
					"l.labSampleTbl.sampleId," +
					"l.masterTestTbl.testId," +
					"(select testDesc from MasterTestTbl where testId=l.masterTestTbl.testId)," +
					"l.status,l.labSampleTbl.episodeServiceRenderedTbl.priority from LabResultTbl l  where l.authorization=0 and l.deAuthorization=0 and l.reVerification!=1";
			if (!patientID.equals("")) {
				if(patientID.contains("CH") || patientID.contains("EXT")){
					query1 				= 	query1 + " and l.patientDetailsTbl.patientId='"+patientID+"'";
				}else if(patientID.contains("DRGN")){
					query1 				=	 query1 + " and l.donorDetailsTbl.donarId='" + patientID + "'";
				}
			}
			if (!deptId.equals("")){
				query1 							= query1 + " and l.labSampleTbl.episodeServiceRenderedTbl.masterDepartmentTbl.deptId='" + deptId + "'";
			}
			if (!dateFrom.equals("")) {
				query1 				=	query1+ " and "+util.getDateFunction()+"(l.generatedDate) between '"+ dateFrom	+ "' and '"	+ dateTo+ "'";
			}
			if (!testID.equals("")) {
				query1 				=	query1+ " and (l.masterTestTbl.testId="+ testID+ " or l.masterTestgroupTbl.testgroupId="+ testID+ ")";
			}
			query1					=	query1+	" and l.masterTestgroupTbl.testgroupId is null ";
			query1					=	query1+" group by l.patientDetailsTbl.patientId,l.episodeDetailsTbl.episodeId,l.labSampleTbl.sampleId,l.masterTestTbl.testId,l.status,l.labSampleTbl.episodeServiceRenderedTbl.priority";
			tlist					=	(ArrayList)session.createQuery(query1).list();
			Iterator it1 			= 	tlist.iterator();
			while (it1.hasNext()) {
				Object[] obj=(Object[])it1.next();
				LabResultTbl resultVO	=	new LabResultTbl();
				LabSampleTbl sample=new LabSampleTbl();
				PatientDetailsTbl pat=new PatientDetailsTbl();
				EpisodeDetailsTbl epd=new EpisodeDetailsTbl();
				MasterGenderTbl gender=new MasterGenderTbl();
				MasterTestTbl test=new MasterTestTbl();
				if(obj[0]!=null){
					pat.setPatientId(obj[0].toString());
				}
				if(obj[1]!=null){
					pat.setFirstName(obj[1].toString());
				}
				if(obj[2]!=null){
					pat.setDob((Date)obj[2]);
				}
				if(obj[3]!=null){
					gender.setGenderId(Integer.parseInt(obj[3].toString()));
				}
				if(obj[4]!=null){
					gender.setGenderDesc(obj[4].toString());
				}
				pat.setMasterGenderTbl(gender);
				resultVO.setPatientDetailsTbl(pat);
				if(obj[5]!=null){
					epd.setEpisodeId(obj[5].toString());
					resultVO.setEpisodeDetailsTbl(epd);
				}
				if(obj[6]!=null){
					sample.setSampleId(obj[6].toString());
					resultVO.setLabSampleTbl(sample);
				}
				if(obj[7]!=null){
					test.setTestId(Integer.parseInt(obj[7].toString()));
					if(obj[8]!=null){
						test.setTestDesc(obj[8].toString());
					}
					resultVO.setMasterTestTbl(test);
				}
				resultVO.setStatus(obj[9].toString());
				//for priority
				resultVO.setPriority(obj[10].toString());
				list.add(resultVO);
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
		return list;
	}
	/**
	 * @param inputVO
	 * @return list
	 */
	public ArrayList resultauthorised(SampleCollectionSearchInputVO inputVO) {
		
		ArrayList list 				= 	new ArrayList();
		ArrayList tglist 			= 	new ArrayList();
		ArrayList tlist 			= 	new ArrayList();
		SimpleDateFormat sdf		=	new SimpleDateFormat(util.getDateFormat());
		SimpleDateFormat sdf1		=	new SimpleDateFormat("dd/MM/yyyy");
		Session session 		=	HibernateUtil.getSessionFactory().openSession();
		try {
			String patientID 		= 	inputVO.getPatientID();
			String dateFrom 		= 	sdf.format(sdf1.parse(inputVO.getDateFrom()));
			String dateTo 			= 	sdf.format(sdf1.parse(inputVO.getDateTo()));
			String testID 			= 	inputVO.getTestID();
			String deptId 			= 	inputVO.getDeptId();
			session.beginTransaction();			
			String query 			= 	"";
			query					=	"select l.patientDetailsTbl.patientId," +
					"(select p.firstName from PatientDetailsTbl p where p.patientId=l.patientDetailsTbl.patientId)," +
					"(select p.dob from PatientDetailsTbl p where p.patientId=l.patientDetailsTbl.patientId)," +
					"(select p.masterGenderTbl.genderId from PatientDetailsTbl p where p.patientId=l.patientDetailsTbl.patientId)," +
					"(select p.masterGenderTbl.genderDesc from PatientDetailsTbl p where p.patientId=l.patientDetailsTbl.patientId)," +
					"l.episodeDetailsTbl.episodeId," +
					"l.labSampleTbl.sampleId," +
					"l.masterTestgroupTbl.testgroupId," +
					"(select testGroupDesc from MasterTestgroupTbl where testgroupId=l.masterTestgroupTbl.testgroupId)," +
					"l.status from LabResultTbl l  where l.authorization=1 and l.reVerification!=1 ";
			if (!patientID.equals("")) {
				if(patientID.contains("CH") || patientID.contains("EXT")){
					query 				= 	query + " and l.patientDetailsTbl.patientId='"+patientID+"'";
				}else if(patientID.contains("DRGN")){
					query 				=	 query + " and l.donorDetailsTbl.donarId='" + patientID + "'";
				}
			}
			if (!deptId.equals("")){
				query 							= query + " and l.labSampleTbl.episodeServiceRenderedTbl.masterDepartmentTbl.deptId='" + deptId + "'";
			}
			if (!dateFrom.equals("")) {
				query 				=	query+ " and "+util.getDateFunction()+"(l.generatedDate) between '"+ dateFrom	+ "' and '"	+ dateTo+ "'";
			}
			if (!testID.equals("")) {
				query 				=	query+ " and (l.masterTestTbl.testId="+ testID+ " or l.masterTestgroupTbl.testgroupId="+ testID+ ")";
			}
			query 				=	query+" and l.masterTestgroupTbl.testgroupId is not null ";
			query					=	query+" group by l.patientDetailsTbl.patientId,l.episodeDetailsTbl.episodeId,l.labSampleTbl.sampleId,l.masterTestgroupTbl.testgroupId,l.status";
			tglist					=	(ArrayList)session.createQuery(query).list();
			Iterator it 			= 	tglist.iterator();
			while (it.hasNext()) {
				Object[] obj=(Object[])it.next();
				LabResultTbl resultVO	=	new LabResultTbl();
				LabSampleTbl sample=new LabSampleTbl();
				PatientDetailsTbl pat=new PatientDetailsTbl();
				EpisodeDetailsTbl epd=new EpisodeDetailsTbl();
				MasterTestgroupTbl testGroup=new MasterTestgroupTbl();
				MasterGenderTbl gender=new MasterGenderTbl();
				if(obj[0]!=null){
					pat.setPatientId(obj[0].toString());
				}
				if(obj[1]!=null){
					pat.setFirstName(obj[1].toString());
				}
				if(obj[2]!=null){
					pat.setDob((Date)obj[2]);
				}
				if(obj[3]!=null){
					gender.setGenderId(Integer.parseInt(obj[3].toString()));
				}
				if(obj[4]!=null){
					gender.setGenderDesc(obj[4].toString());
				}
				pat.setMasterGenderTbl(gender);
				resultVO.setPatientDetailsTbl(pat);
				if(obj[5]!=null){
					epd.setEpisodeId(obj[5].toString());
					resultVO.setEpisodeDetailsTbl(epd);
				}
				if(obj[6]!=null){
					sample.setSampleId(obj[6].toString());
					resultVO.setLabSampleTbl(sample);
				}
				if(obj[7]!=null){
					testGroup.setTestgroupId(Integer.parseInt(obj[7].toString()));
					if(obj[8]!=null){
						testGroup.setTestGroupDesc(obj[8].toString());
					}
					resultVO.setMasterTestgroupTbl(testGroup);
				}
				resultVO.setStatus(obj[9].toString());
				list.add(resultVO);
			}
			
			
			String query1 			= 	"";
			query1					=	"select l.patientDetailsTbl.patientId," +
					"(select p.firstName from PatientDetailsTbl p where p.patientId=l.patientDetailsTbl.patientId)," +
					"(select p.dob from PatientDetailsTbl p where p.patientId=l.patientDetailsTbl.patientId)," +
					"(select p.masterGenderTbl.genderId from PatientDetailsTbl p where p.patientId=l.patientDetailsTbl.patientId)," +
					"(select p.masterGenderTbl.genderDesc from PatientDetailsTbl p where p.patientId=l.patientDetailsTbl.patientId)," +
					"l.episodeDetailsTbl.episodeId," +
					"l.labSampleTbl.sampleId," +
					"l.masterTestTbl.testId," +
					"(select testDesc from MasterTestTbl where testId=l.masterTestTbl.testId)," +
					"l.status from LabResultTbl l  where l.authorization=1 and l.reVerification!=1 ";
			if (!patientID.equals("")) {
				if(patientID.contains("CH") || patientID.contains("EXT")){
					query1 				= 	query1 + " and l.patientDetailsTbl.patientId='"+patientID+"'";
				}else if(patientID.contains("DRGN")){
					query1 				=	 query1 + " and l.donorDetailsTbl.donarId='" + patientID + "'";
				}
			}
			if (!deptId.equals("")){
				query1 							= query1 + " and l.labSampleTbl.episodeServiceRenderedTbl.masterDepartmentTbl.deptId='" + deptId + "'";
			}
			if (!dateFrom.equals("")) {
				query1 				=	query1+ " and "+util.getDateFunction()+"(l.generatedDate) between '"+ dateFrom	+ "' and '"	+ dateTo+ "'";
			}
			if (!testID.equals("")) {
				query1 				=	query1+ " and (l.masterTestTbl.testId="+ testID+ " or l.masterTestgroupTbl.testgroupId="+ testID+ ")";
			}
			query1					=	query1+	" and l.masterTestgroupTbl.testgroupId is null ";
			query1					=	query1+" group by l.patientDetailsTbl.patientId,l.episodeDetailsTbl.episodeId,l.labSampleTbl.sampleId,l.masterTestTbl.testId,l.status";
			tlist					=	(ArrayList)session.createQuery(query1).list();
			Iterator it1 			= 	tlist.iterator();
			while (it1.hasNext()) {
				Object[] obj=(Object[])it1.next();
				LabResultTbl resultVO	=	new LabResultTbl();
				LabSampleTbl sample=new LabSampleTbl();
				PatientDetailsTbl pat=new PatientDetailsTbl();
				EpisodeDetailsTbl epd=new EpisodeDetailsTbl();
				MasterGenderTbl gender=new MasterGenderTbl();
				MasterTestTbl test=new MasterTestTbl();
				if(obj[0]!=null){
					pat.setPatientId(obj[0].toString());
				}
				if(obj[1]!=null){
					pat.setFirstName(obj[1].toString());
				}
				if(obj[2]!=null){
					pat.setDob((Date)obj[2]);
				}
				if(obj[3]!=null){
					gender.setGenderId(Integer.parseInt(obj[3].toString()));
				}
				if(obj[4]!=null){
					gender.setGenderDesc(obj[4].toString());
				}
				pat.setMasterGenderTbl(gender);
				resultVO.setPatientDetailsTbl(pat);
				if(obj[5]!=null){
					epd.setEpisodeId(obj[5].toString());
					resultVO.setEpisodeDetailsTbl(epd);
				}
				if(obj[6]!=null){
					sample.setSampleId(obj[6].toString());
					resultVO.setLabSampleTbl(sample);
				}
				if(obj[7]!=null){
					test.setTestId(Integer.parseInt(obj[7].toString()));
					if(obj[8]!=null){
						test.setTestDesc(obj[8].toString());
					}
					resultVO.setMasterTestTbl(test);
				}
				resultVO.setStatus(obj[9].toString());
				list.add(resultVO);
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
		return list;
	}
	/**
	 * @param inputVO
	 * @return list
	 */
	public ArrayList resultunauthorised(SampleCollectionSearchInputVO inputVO) {
		
		SimpleDateFormat sdf		=	new SimpleDateFormat(util.getDateFormat());
		SimpleDateFormat sdf1		=	new SimpleDateFormat("dd/MM/yyyy");
		ArrayList tglist 			= 	new ArrayList();
		ArrayList tlist 			= 	new ArrayList();
		ArrayList list 				= 	new ArrayList();
		Session session 		=	HibernateUtil.getSessionFactory().openSession();
		try {
			String patientID 		= 	inputVO.getPatientID();
			String dateFrom 		= 	sdf.format(sdf1.parse(inputVO.getDateFrom()));
			String dateTo 			= 	sdf.format(sdf1.parse(inputVO.getDateTo()));
			String testID 			= 	inputVO.getTestID();
			String deptId 			= 	inputVO.getDeptId();
			session.beginTransaction();
			
			String query 			= 	"";
			query					=	"select l.patientDetailsTbl.patientId," +
					"(select p.firstName from PatientDetailsTbl p where p.patientId=l.patientDetailsTbl.patientId)," +
					"(select p.dob from PatientDetailsTbl p where p.patientId=l.patientDetailsTbl.patientId)," +
					"(select p.masterGenderTbl.genderId from PatientDetailsTbl p where p.patientId=l.patientDetailsTbl.patientId)," +
					"(select p.masterGenderTbl.genderDesc from PatientDetailsTbl p where p.patientId=l.patientDetailsTbl.patientId)," +
					"l.episodeDetailsTbl.episodeId," +
					"l.labSampleTbl.sampleId," +
					"l.masterTestgroupTbl.testgroupId," +
					"(select testGroupDesc from MasterTestgroupTbl where testgroupId=l.masterTestgroupTbl.testgroupId)," +
					"l.status from LabResultTbl l  where l.deAuthorization=1 and l.reVerification!=1 ";
			if (!patientID.equals("")) {
				if(patientID.contains("CH") || patientID.contains("EXT")){
					query 				= 	query + " and l.patientDetailsTbl.patientId='"+patientID+"'";
				}else if(patientID.contains("DRGN")){
					query 				=	 query + " and l.donorDetailsTbl.donarId='" + patientID + "'";
				}
			}
			if (!deptId.equals("")){
				query 							= query + " and l.labSampleTbl.episodeServiceRenderedTbl.masterDepartmentTbl.deptId='" + deptId + "'";
			}
			if (!dateFrom.equals("")) {
				query 				=	query+ " and "+util.getDateFunction()+"(l.generatedDate) between '"+ dateFrom	+ "' and '"	+ dateTo+ "'";
			}
			if (!testID.equals("")) {
				query 				=	query+ " and (l.masterTestTbl.testId="+ testID+ " or l.masterTestgroupTbl.testgroupId="+ testID+ ")";
			}
			query 				=	query+" and l.masterTestgroupTbl.testgroupId is not null ";
			query					=	query+" group by l.patientDetailsTbl.patientId,l.episodeDetailsTbl.episodeId,l.labSampleTbl.sampleId,l.masterTestgroupTbl.testgroupId,l.status";
			tglist					=	(ArrayList)session.createQuery(query).list();
			Iterator it 			= 	tglist.iterator();
			while (it.hasNext()) {
				Object[] obj=(Object[])it.next();
				LabResultTbl resultVO	=	new LabResultTbl();
				LabSampleTbl sample=new LabSampleTbl();
				PatientDetailsTbl pat=new PatientDetailsTbl();
				EpisodeDetailsTbl epd=new EpisodeDetailsTbl();
				MasterTestgroupTbl testGroup=new MasterTestgroupTbl();
				MasterGenderTbl gender=new MasterGenderTbl();
				if(obj[0]!=null){
					pat.setPatientId(obj[0].toString());
				}
				if(obj[1]!=null){
					pat.setFirstName(obj[1].toString());
				}
				if(obj[2]!=null){
					pat.setDob((Date)obj[2]);
				}
				if(obj[3]!=null){
					gender.setGenderId(Integer.parseInt(obj[3].toString()));
				}
				if(obj[4]!=null){
					gender.setGenderDesc(obj[4].toString());
				}
				pat.setMasterGenderTbl(gender);
				resultVO.setPatientDetailsTbl(pat);
				if(obj[5]!=null){
					epd.setEpisodeId(obj[5].toString());
					resultVO.setEpisodeDetailsTbl(epd);
				}
				if(obj[6]!=null){
					sample.setSampleId(obj[6].toString());
					resultVO.setLabSampleTbl(sample);
				}
				if(obj[7]!=null){
					testGroup.setTestgroupId(Integer.parseInt(obj[7].toString()));
					if(obj[8]!=null){
						testGroup.setTestGroupDesc(obj[8].toString());
					}
					resultVO.setMasterTestgroupTbl(testGroup);
				}
				resultVO.setStatus(obj[9].toString());
				list.add(resultVO);
			}
			
			
			String query1 			= 	"";
			query1					=	"select l.patientDetailsTbl.patientId," +
					"(select p.firstName from PatientDetailsTbl p where p.patientId=l.patientDetailsTbl.patientId)," +
					"(select p.dob from PatientDetailsTbl p where p.patientId=l.patientDetailsTbl.patientId)," +
					"(select p.masterGenderTbl.genderId from PatientDetailsTbl p where p.patientId=l.patientDetailsTbl.patientId)," +
					"(select p.masterGenderTbl.genderDesc from PatientDetailsTbl p where p.patientId=l.patientDetailsTbl.patientId)," +
					"l.episodeDetailsTbl.episodeId," +
					"l.labSampleTbl.sampleId," +
					"l.masterTestTbl.testId," +
					"(select testDesc from MasterTestTbl where testId=l.masterTestTbl.testId)," +
					"l.status from LabResultTbl l  where l.deAuthorization=1 and l.reVerification!=1 ";
			if (!patientID.equals("")) {
				if(patientID.contains("CH") || patientID.contains("EXT")){
					query1 				= 	query1 + " and l.patientDetailsTbl.patientId='"+patientID+"'";
				}else if(patientID.contains("DRGN")){
					query1 				=	 query1 + " and l.donorDetailsTbl.donarId='" + patientID + "'";
				}
			}
			if (!deptId.equals("")){
				query1 							= query1 + " and l.labSampleTbl.episodeServiceRenderedTbl.masterDepartmentTbl.deptId='" + deptId + "'";
			}
			if (!dateFrom.equals("")) {
				query1 				=	query1+ " and "+util.getDateFunction()+"(l.generatedDate) between '"+ dateFrom	+ "' and '"	+ dateTo+ "'";
			}
			if (!testID.equals("")) {
				query1 				=	query1+ " and (l.masterTestTbl.testId="+ testID+ " or l.masterTestgroupTbl.testgroupId="+ testID+ ")";
			}
			query1					=	query1+	" and l.masterTestgroupTbl.testgroupId is null ";
			query1					=	query1+" group by l.patientDetailsTbl.patientId,l.episodeDetailsTbl.episodeId,l.labSampleTbl.sampleId,l.masterTestTbl.testId,l.status";
			tlist					=	(ArrayList)session.createQuery(query1).list();
			Iterator it1 			= 	tlist.iterator();
			while (it1.hasNext()) {
				Object[] obj=(Object[])it1.next();
				LabResultTbl resultVO	=	new LabResultTbl();
				LabSampleTbl sample=new LabSampleTbl();
				PatientDetailsTbl pat=new PatientDetailsTbl();
				EpisodeDetailsTbl epd=new EpisodeDetailsTbl();
				MasterGenderTbl gender=new MasterGenderTbl();
				MasterTestTbl test=new MasterTestTbl();
				if(obj[0]!=null){
					pat.setPatientId(obj[0].toString());
				}
				if(obj[1]!=null){
					pat.setFirstName(obj[1].toString());
				}
				if(obj[2]!=null){
					pat.setDob((Date)obj[2]);
				}
				if(obj[3]!=null){
					gender.setGenderId(Integer.parseInt(obj[3].toString()));
				}
				if(obj[4]!=null){
					gender.setGenderDesc(obj[4].toString());
				}
				pat.setMasterGenderTbl(gender);
				resultVO.setPatientDetailsTbl(pat);
				if(obj[5]!=null){
					epd.setEpisodeId(obj[5].toString());
					resultVO.setEpisodeDetailsTbl(epd);
				}
				if(obj[6]!=null){
					sample.setSampleId(obj[6].toString());
					resultVO.setLabSampleTbl(sample);
				}
				if(obj[7]!=null){
					test.setTestId(Integer.parseInt(obj[7].toString()));
					if(obj[8]!=null){
						test.setTestDesc(obj[8].toString());
					}
					resultVO.setMasterTestTbl(test);
				}
				resultVO.setStatus(obj[9].toString());
				list.add(resultVO);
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
		return list;
	}
	/**
	 * @param patID
	 * @param episodeID
	 * @param sampID
	 * @param tgrpID
	 * @param tID
	 * @param labID
	 * @return testList
	 */
	public ArrayList getlabResultEntryDetais(String patID, String episodeID,String sampID,String tgrpID,String tID,String resultid,int age,String gender,Date PatientDOB){
		
		ArrayList  testList 		= 	new ArrayList();
		ArrayList  resultList 		= 	new ArrayList();
		String qry 					= 	"";
		Session  session 		= 	HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();
			qry						=	"from LabResultTbl l where l.patientDetailsTbl.patientId='"+patID+"' and l.episodeDetailsTbl.episodeId='"+episodeID+"' and l.labSampleTbl.sampleId='"+sampID+"' "+
										" and (l.masterTestTbl.testId="+ tID+ " or l.masterTestgroupTbl.testgroupId="+tgrpID+") and l.authorization=0 and l.deAuthorization=0";
			if(!resultid.equalsIgnoreCase("")){
				qry=qry+"  and l.resultId='"+resultid+"'"; 
			}
			
			testList				=	(ArrayList)session.createQuery(qry).list();
			Iterator it	=	testList.iterator();
			
			while(it.hasNext()){
				LabResultTbl lab	=	(LabResultTbl)it.next();
				if(lab.getMasterTestParametersTbl()!=null && lab.getMasterTestParametersTbl().getResultType()!=null && lab.getMasterTestParametersTbl().getResultType().equalsIgnoreCase("value")){
					lab.setQuantitative(true);
				}else if(lab.getMasterTestParametersTbl()!=null && lab.getMasterTestParametersTbl().getResultType()!=null && lab.getMasterTestParametersTbl().getResultType().equalsIgnoreCase("Fixed")){
					lab.setQualitative(true);
				}
				ArrayList<ParametersValueTbl> paramList1	= (ArrayList<ParametersValueTbl>)session.createQuery("from ParametersValueTbl a where a.masterTestParametersTbl.testParamId="+lab.getMasterTestParametersTbl().getTestParamId()).list();
				ArrayList<ParametersValueTbl> finalParamList	= 	new ArrayList<ParametersValueTbl>();
				Iterator itPar =	paramList1.iterator();
				while (itPar.hasNext()) {
					long fromAge	=	0;
					long toAge		=	0;
					ParametersValueTbl type = (ParametersValueTbl) itPar.next();
					
				    ExpiryDateCheck  edc  =  new   ExpiryDateCheck();
				    Long diffDays  =  edc.dateDifference(PatientDOB);
				    if(type!=null && type.getUnitFromAge()!=null && type.getUnitToAge()!=null){
	  				    if(type.getUnitFromAge().equalsIgnoreCase("day(s)")){
	  				    	fromAge	=	type.getFromAge();
	  				    	
	  				    }
	  				    if(type.getUnitFromAge().equalsIgnoreCase("week(s)")){
	  				    	fromAge	=	type.getFromAge()*7;
	  				    	
	  				    }
	  				    if(type.getUnitFromAge().equalsIgnoreCase("month(s)")){
	  				    	fromAge	=	type.getFromAge()*30;
	  				    	
	  				    }
	  				    if(type.getUnitFromAge().equalsIgnoreCase("year(s)")){
	  				    	fromAge	=	type.getFromAge()*30*12;
	  				    	
	  				    }
	  				    if(type.getUnitToAge().equalsIgnoreCase("day(s)")){
	  				    	toAge	=	type.getToAge();
	  				    	
	  				    }
	  				    if(type.getUnitToAge().equalsIgnoreCase("week(s)")){
	  				
	  				    	toAge	=	type.getToAge()*7;
	  				    	
	  				    }
	  				    if(type.getUnitToAge().equalsIgnoreCase("month(s)")){
	  				    	toAge	=	type.getToAge()*30;
	  				   	
	  				    }
	  				    if(type.getUnitToAge().equalsIgnoreCase("year(s)")){
	  				    	toAge	=	type.getToAge()*30*12;
	  				    	
	  				    }
  				    }
				    if((fromAge<diffDays && diffDays<toAge) || (type!=null && type.getMasterHumanTypeTbl()!=null)){
  				    	if(type!=null && type.getMasterHumanTypeTbl()!=null){
  				    		
  				    		
  				    		
  				    		if(type.getMasterHumanTypeTbl().getHumanTypeDesc().equalsIgnoreCase(gender)){
  				    			
  				    			finalParamList.add(type);
  				    		}else if(fromAge>=(18*30*12 ) &&  type.getMasterHumanTypeTbl().getHumanTypeDesc().equalsIgnoreCase("Adult")){
  				    			
  				    			finalParamList.add(type);
  				    		}else if(fromAge<=30 && type.getMasterHumanTypeTbl().getHumanTypeDesc().equalsIgnoreCase("Newborn") ){
  				    			
  				    			finalParamList.add(type);
  				    		}else if((fromAge>=31 && fromAge<=(30*12)) &&  type.getMasterHumanTypeTbl().getHumanTypeDesc().equalsIgnoreCase("Infant") ){
  				    			
  				    			finalParamList.add(type);
  				    		}else if((fromAge>(30*12) && fromAge<(18*12*30)) && type.getMasterHumanTypeTbl().getHumanTypeDesc().equalsIgnoreCase("Children")){
  				    			
  				    			finalParamList.add(type);
  				    		}
  				    	}else{
  				    		
  				    		finalParamList.add(type);
  				    	}
  				    }else{
  				    	
  				    	finalParamList.add(type);
  				    }
				}
			//	
				lab.setParamValuesList(finalParamList);
				resultList.add(lab);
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
		return resultList;
	}
	
	/**
	 * @param patID
	 * @param episodeID
	 * @param sampID
	 * @param tgrpID
	 * @param tID
	 * @param labID
	 * @return testList
	 */
	public ArrayList displayResultAuthorizationForAuthorized(String patID, String episodeID,String sampID,String tgrpID,String tID,String resultid,int age,String gender,Date PatientDOB){
		
		ArrayList  testList 		= 	new ArrayList();
		ArrayList  resultList 		= 	new ArrayList();
		String qry 					= 	"";
		Session  session 		= 	HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();
			qry						=	"from LabResultTbl l where l.patientDetailsTbl.patientId='"+patID+"' and l.episodeDetailsTbl.episodeId='"+episodeID+"' and l.labSampleTbl.sampleId='"+sampID+"' "+
										" and (l.masterTestTbl.testId="+ tID+ " or l.masterTestgroupTbl.testgroupId="+tgrpID+") and l.authorization=1";
			if(!resultid.equalsIgnoreCase("")){
				qry=qry+"  and l.resultId='"+resultid+"'"; 
			}
			
			testList				=	(ArrayList)session.createQuery(qry).list();
			Iterator it	=	testList.iterator();
			
			while(it.hasNext()){
				LabResultTbl lab	=	(LabResultTbl)it.next();
				if(lab.getMasterTestParametersTbl()!=null && lab.getMasterTestParametersTbl().getResultType()!=null && lab.getMasterTestParametersTbl().getResultType().equalsIgnoreCase("value")){
					lab.setQuantitative(true);
				}else if(lab.getMasterTestParametersTbl()!=null && lab.getMasterTestParametersTbl().getResultType()!=null && lab.getMasterTestParametersTbl().getResultType().equalsIgnoreCase("Fixed")){
					lab.setQualitative(true);
				}
				ArrayList<ParametersValueTbl> paramList1	= (ArrayList<ParametersValueTbl>)session.createQuery("from ParametersValueTbl a where a.masterTestParametersTbl.testParamId="+lab.getMasterTestParametersTbl().getTestParamId()).list();
				ArrayList<ParametersValueTbl> finalParamList	= 	new ArrayList<ParametersValueTbl>();
				Iterator itPar =	paramList1.iterator();
				while (itPar.hasNext()) {
					long fromAge	=	0;
					long toAge		=	0;
					ParametersValueTbl type = (ParametersValueTbl) itPar.next();
					
					
				    ExpiryDateCheck  edc  =  new   ExpiryDateCheck();
				    Long diffDays  =  edc.dateDifference(PatientDOB);
				    if(type!=null && type.getUnitFromAge()!=null && type.getUnitToAge()!=null){
	  				    if(type.getUnitFromAge().equalsIgnoreCase("day(s)")){
	  				    	fromAge	=	type.getFromAge();
	  				    	
	  				    }
	  				    if(type.getUnitFromAge().equalsIgnoreCase("week(s)")){
	  				    	fromAge	=	type.getFromAge()*7;
	  				    	
	  				    }
	  				    if(type.getUnitFromAge().equalsIgnoreCase("month(s)")){
	  				    	fromAge	=	type.getFromAge()*30;
	  				    	
	  				    }
	  				    if(type.getUnitFromAge().equalsIgnoreCase("year(s)")){
	  				    	fromAge	=	type.getFromAge()*30*12;
	  				    	
	  				    }
	  				    if(type.getUnitToAge().equalsIgnoreCase("day(s)")){
	  				    	toAge	=	type.getToAge();
	  				    	
	  				    }
	  				    if(type.getUnitToAge().equalsIgnoreCase("week(s)")){
	  				
	  				    	toAge	=	type.getToAge()*7;
	  				    	
	  				    }
	  				    if(type.getUnitToAge().equalsIgnoreCase("month(s)")){
	  				    	toAge	=	type.getToAge()*30;
	  				   	
	  				    }
	  				    if(type.getUnitToAge().equalsIgnoreCase("year(s)")){
	  				    	toAge	=	type.getToAge()*30*12;
	  				    	
	  				    }
  				    }
				    if((fromAge<diffDays && diffDays<toAge) || (type!=null && type.getMasterHumanTypeTbl()!=null)){
  				    	if(type!=null && type.getMasterHumanTypeTbl()!=null){
  				    		
  				    		
  				    		
  				    		if(type.getMasterHumanTypeTbl().getHumanTypeDesc().equalsIgnoreCase(gender)){
  				    			
  				    			finalParamList.add(type);
  				    		}else if(fromAge>=(18*30*12 ) &&  type.getMasterHumanTypeTbl().getHumanTypeDesc().equalsIgnoreCase("Adult")){
  				    			
  				    			finalParamList.add(type);
  				    		}else if(fromAge<=30 && type.getMasterHumanTypeTbl().getHumanTypeDesc().equalsIgnoreCase("Newborn") ){
  				    			
  				    			finalParamList.add(type);
  				    		}else if((fromAge>=31 && fromAge<=(30*12)) &&  type.getMasterHumanTypeTbl().getHumanTypeDesc().equalsIgnoreCase("Infant") ){
  				    			
  				    			finalParamList.add(type);
  				    		}else if((fromAge>(30*12) && fromAge<(18*12*30)) && type.getMasterHumanTypeTbl().getHumanTypeDesc().equalsIgnoreCase("Children")){
  				    			
  				    			finalParamList.add(type);
  				    		}
  				    	}else{
  				    		
  				    		finalParamList.add(type);
  				    	}
  				    }else{
  				    	
  				    	finalParamList.add(type);
  				    }
				}
				lab.setParamValuesList(finalParamList);
				resultList.add(lab);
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
		return resultList;
	}
	
	/**
	 * @param patID
	 * @param episodeID
	 * @param sampID
	 * @param tgrpID
	 * @param tID
	 * @param labID
	 * @return testList
	 */
	public ArrayList displayResultUnAuthorizationForAuthorized(String patID, String episodeID,String sampID,String tgrpID,String tID,String resultid,int age,String gender,Date PatientDOB){
		
		ArrayList  testList 		= 	new ArrayList();
		ArrayList  resultList 		= 	new ArrayList();
		String qry 					= 	"";
		Session  session 		= 	HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();
			qry						=	"from LabResultTbl l where l.patientDetailsTbl.patientId='"+patID+"' and l.episodeDetailsTbl.episodeId='"+episodeID+"' and l.labSampleTbl.sampleId='"+sampID+"' "+
										" and (l.masterTestTbl.testId="+ tID+ " or l.masterTestgroupTbl.testgroupId="+tgrpID+") and l.deAuthorization=1";
			if(!resultid.equalsIgnoreCase("")){
				qry=qry+"  and l.resultId='"+resultid+"'"; 
			}
			
			testList				=	(ArrayList)session.createQuery(qry).list();
			Iterator it	=	testList.iterator();
			
			while(it.hasNext()){
				LabResultTbl lab	=	(LabResultTbl)it.next();
				if(lab.getMasterTestParametersTbl()!=null && lab.getMasterTestParametersTbl().getResultType()!=null && lab.getMasterTestParametersTbl().getResultType().equalsIgnoreCase("value")){
					lab.setQuantitative(true);
				}else if(lab.getMasterTestParametersTbl()!=null && lab.getMasterTestParametersTbl().getResultType()!=null && lab.getMasterTestParametersTbl().getResultType().equalsIgnoreCase("Fixed")){
					lab.setQualitative(true);
				}
				ArrayList<ParametersValueTbl> paramList1	= (ArrayList<ParametersValueTbl>)session.createQuery("from ParametersValueTbl a where a.masterTestParametersTbl.testParamId="+lab.getMasterTestParametersTbl().getTestParamId()).list();
				ArrayList<ParametersValueTbl> finalParamList	= 	new ArrayList<ParametersValueTbl>();
				Iterator itPar =	paramList1.iterator();
				while (itPar.hasNext()) {
					long fromAge	=	0;
					long toAge		=	0;
					ParametersValueTbl type = (ParametersValueTbl) itPar.next();
					ExpiryDateCheck  edc  =  new   ExpiryDateCheck();
				    Long diffDays  =  edc.dateDifference(PatientDOB);
				    
				    if(type!=null && type.getUnitFromAge()!=null && type.getUnitToAge()!=null){
	  				    if(type.getUnitFromAge().equalsIgnoreCase("day(s)")){
	  				    	fromAge	=	type.getFromAge();
	  				    	
	  				    }
	  				    if(type.getUnitFromAge().equalsIgnoreCase("week(s)")){
	  				    	fromAge	=	type.getFromAge()*7;
	  				    	
	  				    }
	  				    if(type.getUnitFromAge().equalsIgnoreCase("month(s)")){
	  				    	fromAge	=	type.getFromAge()*30;
	  				    	
	  				    }
	  				    if(type.getUnitFromAge().equalsIgnoreCase("year(s)")){
	  				    	fromAge	=	type.getFromAge()*30*12;
	  				    	
	  				    }
	  				    if(type.getUnitToAge().equalsIgnoreCase("day(s)")){
	  				    	toAge	=	type.getToAge();
	  				    	
	  				    }
	  				    if(type.getUnitToAge().equalsIgnoreCase("week(s)")){
	  				
	  				    	toAge	=	type.getToAge()*7;
	  				    	
	  				    }
	  				    if(type.getUnitToAge().equalsIgnoreCase("month(s)")){
	  				    	toAge	=	type.getToAge()*30;
	  				   	
	  				    }
	  				    if(type.getUnitToAge().equalsIgnoreCase("year(s)")){
	  				    	toAge	=	type.getToAge()*30*12;
	  				    	
	  				    }
  				    }
				    if((fromAge<diffDays && diffDays<toAge) || (type!=null && type.getMasterHumanTypeTbl()!=null)){
  				    	if(type!=null && type.getMasterHumanTypeTbl()!=null){
  				    		
  				    		
  				    		
  				    		if(type.getMasterHumanTypeTbl().getHumanTypeDesc().equalsIgnoreCase(gender)){
  				    			
  				    			finalParamList.add(type);
  				    		}else if(fromAge>=(18*30*12 ) &&  type.getMasterHumanTypeTbl().getHumanTypeDesc().equalsIgnoreCase("Adult")){
  				    			
  				    			finalParamList.add(type);
  				    		}else if(fromAge<=30 && type.getMasterHumanTypeTbl().getHumanTypeDesc().equalsIgnoreCase("Newborn") ){
  				    			
  				    			finalParamList.add(type);
  				    		}else if((fromAge>=31 && fromAge<=(30*12)) &&  type.getMasterHumanTypeTbl().getHumanTypeDesc().equalsIgnoreCase("Infant") ){
  				    			
  				    			finalParamList.add(type);
  				    		}else if((fromAge>(30*12) && fromAge<(18*12*30)) && type.getMasterHumanTypeTbl().getHumanTypeDesc().equalsIgnoreCase("Children")){
  				    			
  				    			finalParamList.add(type);
  				    		}
  				    	}else{
  				    		
  				    		finalParamList.add(type);
  				    	}
  				    }else{
  				    	
  				    	finalParamList.add(type);
  				    }
				}
				lab.setParamValuesList(finalParamList);
				resultList.add(lab);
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
		return resultList;
	}
	
	/**
	 * @param id
	 * @return LabTestTbl
	 */
	public LabTestTbl getTestDetails(String id) {
		
		LabTestTbl test				=	new LabTestTbl();
        Session session 		=	HibernateUtil.getSessionFactory().openSession();
		try {			
			session.beginTransaction();
			test					=	(LabTestTbl)session.createQuery("from LabTestTbl l where l.testRenderedId='"+id+"'").uniqueResult();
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
		return test;
	}
	
	//End of Result Authorization
	
	//Start of lAb prints
	
	/**
	 * @param inputVO
	 * @return list
	 */
	public ArrayList printresultsearch(SampleCollectionSearchInputVO inputVO) {
		
		ArrayList list 				= 	new ArrayList();
		SimpleDateFormat sdf		=	new SimpleDateFormat(util.getDateFormat());
		SimpleDateFormat sdf1		=	new SimpleDateFormat("dd/MM/yyyy");
		Session session 		=	HibernateUtil.getSessionFactory().openSession();
		try {
			String patientID 		= 	inputVO.getPatientID();
			
			String dateFrom 		= 	sdf.format(sdf1.parse(inputVO.getDateFrom()));
			String dateTo 			= 	sdf.format(sdf1.parse(inputVO.getDateTo()));
			
			String deptId			=	inputVO.getDeptId();			
			session.beginTransaction();
			
			StringBuffer queryBuf  	= new StringBuffer(" from LabResultTbl l where l.authorization=1");
			if (!patientID.equals("")) {
				if(patientID.contains("CH") || patientID.contains("EXT")){
					queryBuf.append("  and l.patientDetailsTbl.patientId='"+patientID+"'");
				}else if(patientID.contains("DRGN")){
					queryBuf.append(" and l.donorDetailsTbl.donarId='"+patientID+"'");
				}
			}
			if (!deptId.equals("")){
				
				queryBuf.append(" and l.labSampleTbl.episodeServiceRenderedTbl.masterDepartmentTbl.deptId='"+deptId+"'");
			}
			
			if(!dateFrom.equals("")){
				queryBuf.append(" and "+util.getDateFunction()+"(l.generatedDate) between '"+ dateFrom	+ "' and '"	+ dateTo+ "'");
			}
			queryBuf.append(" order by l.labSampleTbl.sampleId desc");
			String hqlQuery 		= 	queryBuf.toString(); 
			list=(ArrayList)session.createQuery(hqlQuery).list();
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
		return list;
	}
	/**
	 * @param patID
	 * @param epiID
	 * @param samID
	 * @param grpID
	 * @param tesID
	 * @return list
	 */
	public ArrayList getPatientPrintDetails(String patID,String episodeID,String sampID,String tgrpID,String tesID,String resultid,int age,String gender,Date PatientDOB) {
		
		ArrayList  testList 		= 	new ArrayList();
		ArrayList  resultList 		= 	new ArrayList();
		Session session 		=	HibernateUtil.getSessionFactory().openSession();
		try {			
			session.beginTransaction();
			String qry 			= 	"";
			qry		=	"from LabResultTbl l where l.patientDetailsTbl.patientId='"+patID+"' and  l.episodeDetailsTbl.episodeId='"+episodeID+"' and l.labSampleTbl.sampleId='"+sampID+"' and l.authorization=1";
				
				testList				=	(ArrayList)session.createQuery(qry).list();
				Iterator it	=	testList.iterator();
				
				while(it.hasNext()){
					LabResultTbl lab=(LabResultTbl)it.next();
					if(lab.getMasterTestParametersTbl()!=null && lab.getMasterTestParametersTbl().getResultType()!=null && lab.getMasterTestParametersTbl().getResultType().equalsIgnoreCase("value")){
						lab.setQuantitative(true);
					}else if(lab.getMasterTestParametersTbl()!=null && lab.getMasterTestParametersTbl().getResultType()!=null && lab.getMasterTestParametersTbl().getResultType().equalsIgnoreCase("Fixed")){
						lab.setQualitative(true);
					}
					ArrayList<ParametersValueTbl> paramList1	= (ArrayList<ParametersValueTbl>)session.createQuery("from ParametersValueTbl a where a.masterTestParametersTbl.testParamId="+lab.getMasterTestParametersTbl().getTestParamId()).list();
					ArrayList<ParametersValueTbl> finalParamList	= 	new ArrayList<ParametersValueTbl>();
					Iterator itPar =	paramList1.iterator();
					while (itPar.hasNext()) {
						long fromAge	=	0;
						long toAge		=	0;
						ParametersValueTbl type = (ParametersValueTbl) itPar.next();
						
						ExpiryDateCheck  edc  =  new   ExpiryDateCheck();
						Long diffDays  =  edc.dateDifference(PatientDOB);
						
						if(type!=null && type.getUnitFromAge()!=null && type.getUnitToAge()!=null){
		  				    if(type.getUnitFromAge().equalsIgnoreCase("day(s)")){
		  				    	fromAge	=	type.getFromAge();
		  				    	
		  				    }
		  				    if(type.getUnitFromAge().equalsIgnoreCase("week(s)")){
		  				    	fromAge	=	type.getFromAge()*7;
		  				    	
		  				    }
		  				    if(type.getUnitFromAge().equalsIgnoreCase("month(s)")){
		  				    	fromAge	=	type.getFromAge()*30;
		  				    	
		  				    }
		  				    if(type.getUnitFromAge().equalsIgnoreCase("year(s)")){
		  				    	fromAge	=	type.getFromAge()*30*12;
		  				    	
		  				    }
		  				    if(type.getUnitToAge().equalsIgnoreCase("day(s)")){
		  				    	toAge	=	type.getToAge();
		  				    	
		  				    }
		  				    if(type.getUnitToAge().equalsIgnoreCase("week(s)")){
		  				
		  				    	toAge	=	type.getToAge()*7;
		  				    	
		  				    }
		  				    if(type.getUnitToAge().equalsIgnoreCase("month(s)")){
		  				    	toAge	=	type.getToAge()*30;
		  				   	
		  				    }
		  				    if(type.getUnitToAge().equalsIgnoreCase("year(s)")){
		  				    	toAge	=	type.getToAge()*30*12;
		  				    	
		  				    }
	  				    }
						if((fromAge<diffDays && diffDays<toAge) || (type!=null && type.getMasterHumanTypeTbl()!=null)){
	  				    	if(type!=null && type.getMasterHumanTypeTbl()!=null){
	  				    		
	  				    		
	  				    		
	  				    		if(type.getMasterHumanTypeTbl().getHumanTypeDesc().equalsIgnoreCase(gender)){
	  				    			
	  				    			finalParamList.add(type);
	  				    		}else if(fromAge>=(18*30*12 ) &&  type.getMasterHumanTypeTbl().getHumanTypeDesc().equalsIgnoreCase("Adult")){
	  				    			
	  				    			finalParamList.add(type);
	  				    		}else if(fromAge<=30 && type.getMasterHumanTypeTbl().getHumanTypeDesc().equalsIgnoreCase("Newborn") ){
	  				    			
	  				    			finalParamList.add(type);
	  				    		}else if((fromAge>=31 && fromAge<=(30*12)) &&  type.getMasterHumanTypeTbl().getHumanTypeDesc().equalsIgnoreCase("Infant") ){
	  				    			
	  				    			finalParamList.add(type);
	  				    		}else if((fromAge>(30*12) && fromAge<(18*12*30)) && type.getMasterHumanTypeTbl().getHumanTypeDesc().equalsIgnoreCase("Children")){
	  				    			
	  				    			finalParamList.add(type);
	  				    		}
	  				    	}else{
	  				    		
	  				    		finalParamList.add(type);
	  				    	}
	  				    }else{
	  				    	
	  				    	finalParamList.add(type);
	  				    }
					}
					lab.setParamValuesList(finalParamList);
					resultList.add(lab);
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
				return resultList;
	}
	/**
	 * @param patID
	 * @param epiID
	 * @param samID
	 * @param grpID
	 * @param tesID
	 * @return list
	 */
	public BookBedTbl getBookBedDetails(String patID,String epiID) {
		
		ArrayList list 				= 	new ArrayList();
		BookBedTbl book 			=	null;
		Session session 		=	HibernateUtil.getSessionFactory().openSession();
		try {			
			session.beginTransaction();
			list=(ArrayList)session.createQuery("from BookBedTbl b where b.patientDetailsTbl.patientId='"+patID+"' and b.episodeDetailsTbl.episodeId='"+epiID+"'").list();
			Iterator it = list.iterator();
			while(it.hasNext()){
				book				=	(BookBedTbl)it.next();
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
		return book;
	}
	/**
	 * @param sampleId
	 */
	public void updateServiceConfirmation(String sampleId){
		
		Session session 		=	HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();
			session.createQuery("update EpisodeServiceRenderedTbl set serviceAvail=1 ,confirmedQty =1 where serviceRenderedId=(select episodeServiceRenderedTbl.serviceRenderedId from LabSampleTbl where sampleId='"+sampleId+"')").executeUpdate();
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
	
	public boolean updateLabSampleAck(LabResultTbl result) {
		
		boolean upFlag			=	false;
		Session session			=	HibernateUtil.getSessionFactory().openSession();
		try {			
			session.beginTransaction();
			int i =  session.createQuery("update  LabSampleTbl l set l.isAcknowledged=0 ,l.isRejected=0 where l.isAcknowledged=1 and l.sampleId='"+result.getLabSampleTbl().getSampleId()+"'").executeUpdate();
			if(i>0)
				upFlag	=	true;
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
		return upFlag;
	}
	/**
	 * @param path
	 */
	public void delete(String path){
		
		Session session 		=	HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();
			session.createQuery("delete from LabUploadImagesTbl where path='"+path+"'").executeUpdate();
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
	public boolean checkAssignParameters(String testId){
		
		ArrayList list	=	null;
		boolean flag 	= 	false ;
		Session session 		=	HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();
			list = (ArrayList)session.createQuery("from AssignParametersTbl a where a.masterTestTbl.testId='"+testId+"'").list();
			if(list!=null && list.size()>0){
				flag	=	true;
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
		return flag;
	}
	
	/**
	 * @param patId
	 * @param epiId
	 * @param esrId
	 * @return
	 */
	public LabResultTbl labPrintResultSearchForCR(String patId,String epiId,String esrId) {
		
		LabResultTbl lr				=	null;	
		Session session 			=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			StringBuffer queryBuf  	= 	new StringBuffer(" from LabResultTbl l where l.labTestTbl.labSampleTbl.episodeServiceRenderedTbl.serviceRenderedId='"+esrId+"'");
			String patPrefix		=	patId.substring(0,2);
			if(patPrefix.equals("CH")){
				queryBuf.append("  and l.patientDetailsTbl.patientId='"+patId+"'");
			}else if(patPrefix.equals("DRGN")){
				queryBuf.append(" and l.donorDetailsTbl.donarId='"+patId+"'");
			}
			queryBuf.append(" group by l.labSampleTbl.sampleId");
			String hqlQuery 		= 	queryBuf.toString(); 
			lr						=	(LabResultTbl)session.createQuery(hqlQuery).uniqueResult();
			session.getTransaction().commit();
		} catch (Exception e) {
			e.printStackTrace();
			log.error(e);
		}
		 finally {
				if (session.isOpen()) {
					session.close();
				}
			}
		
		return lr;
	}
	/**
	 * @param patID
	 * @param epiID
	 * @param samID
	 * @param grpID
	 * @param tesID
	 * @return list
	 */
	public ArrayList getPatientPrintDetailsForCR(String patID,String epiID,String samID,String grpID,String tesID) {
		
		ArrayList list 			= 	new ArrayList();
		Session session 		=	HibernateUtil.getSessionFactory().openSession();
		try {			
			session.beginTransaction();
			String query 			= 	"";
			query					=	"from LabResultTbl l where l.episodeDetailsTbl.episodeId='"+epiID+"' and l.labSampleTbl.sampleId='"+samID+"' "+
										" and (l.masterTestgroupTbl.testgroupId="+grpID+" or l.masterTestTbl.testId="+tesID+") ";
			if(patID!=null){
				String patId		=	patID.substring(0,2);
				if(patId.equals("CH")){
					query			=	query+" and l.patientDetailsTbl.patientId='"+patID+"'";
				}else if(patId.equals("DRGN")){
					query			=	query+" and l.donorDetailsTbl.donarId='"+patID+"'";
				}
			}
			list					=	(ArrayList)session.createQuery(query).list();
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
	public void updatePrintCount(int printCount,String sampleId){
		
		
		Session session  	=	HibernateUtil.getSessionFactory().openSession();	
		try{					
			session.beginTransaction();
			String usql					=	"update LabResultTbl l set printCount='"+printCount+"' where l.labSampleTbl.sampleId='"+sampleId+"'";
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