package com.cgsl.neura.finance;

import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;
import org.hibernate.Criteria;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.criterion.Restrictions;

import com.cgsl.neura.bean.EpisodePayerPlanTbl;
import com.cgsl.neura.bean.EpisodeServiceRenderedTbl;
import com.cgsl.neura.bean.MsServicePackRateTbl;
import com.cgsl.neura.bean.PatientPaymentApportionmentTbl;
import com.cgsl.neura.bean.PatientServiceWiseGstTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;

@SuppressWarnings({"unchecked","rawtypes"})
public class ChangePayerPlanDAO {
	org.apache.log4j.Logger log	=	Logger.getLogger(ChangePayerPlanDAO.class);
	Utility util				=	Utility.getInstance();
	/**
	 * getting episode Service details
	 * @param patId
	 * @param epiId
	 * @param pageNo
	 * @param pageSize
	 * @param searchString
	 * @param sortColumn
	 * @param sortDirection
	 * @param count
	 * @return
	 */
	public EntityWithPageCount getEpisodeServiceDetails(String patId,String epiId,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		
		List<Object[]> screeningList = 	null;
		int size	=	0;
		Session session  	=	HibernateUtil.getSessionFactory().openSession();
		try{						
			session.beginTransaction();
			StringBuffer queryBuf	=	new StringBuffer("select e.masterMaterialGroupSpTbl.materialGroupSpDesc,e.masterDepartmentTbl.departmentDesc,e.serviceAlias,e.msCustomerSpTbl.name1,e.servicePrice,e.confirmedQty from EpisodeServiceRenderedTbl e where e.patientDetailsTbl.patientId ='"+patId+"' and e.episodeDetailsTbl.episodeId='"+epiId+"' and e.deleteFlag=1 and e.msMatServiceHeaderSpTbl.isStockable='0' "); 
			if(searchString != null && !searchString.equals("")) {
				queryBuf.append(" and (UPPER(e.masterMaterialGroupSpTbl.materialGroupSpDesc) like '%"+searchString.toUpperCase()+"%' or UPPER(e.masterDepartmentTbl.departmentDesc) like '%"+searchString.toUpperCase()+"%' or UPPER(e.serviceAlias) like '%"+searchString.toUpperCase()+"%' or UPPER(e.msCustomerSpTbl.name1) like '%"+searchString.toUpperCase()+"%')");
			}
			switch(sortColumn) {
				case 0:
					String sortD=sortDirection.equals("asc") ? "desc" : "asc";
					queryBuf.append(" order by e.serviceRenderedId "+sortD+"");
					 break;
				case 1:
					queryBuf.append(" order by e.masterMaterialGroupSpTbl.materialGroupSpDesc "+sortDirection+"");
					 break;
				case 2:
					queryBuf.append(" order by e.masterDepartmentTbl.departmentDesc "+sortDirection+"");
					 break;
				case 3:
					queryBuf.append(" order by e.serviceAlias "+sortDirection+"");
					 break;
				case 4:
					queryBuf.append(" order by e.msCustomerSpTbl.name1 "+sortDirection+"");
					 break;
				case 5:
					queryBuf.append(" order by e.servicePrice "+sortDirection+"");
					 break;
				case 6:
					queryBuf.append(" order by e.quantity "+sortDirection+"");
					 break;
				case 7:
					queryBuf.append(" order by (e.servicePrice*e.quantity) "+sortDirection+"");
					 break;
			}
			StringBuffer queryBuf1	=	new StringBuffer(" select count(serviceRenderedId) from EpisodeServiceRenderedTbl e where e.patientDetailsTbl.patientId ='"+patId+"' and e.episodeDetailsTbl.episodeId='"+epiId+"' and e.deleteFlag=1 and e.msMatServiceHeaderSpTbl.isStockable='0'  ");
			if(searchString != null && !searchString.equals("")) {
				queryBuf1.append(" and (UPPER(e.masterMaterialGroupSpTbl.materialGroupSpDesc) like '%"+searchString.toUpperCase()+"%' or UPPER(e.masterDepartmentTbl.departmentDesc) like '%"+searchString.toUpperCase()+"%' or UPPER(e.serviceAlias) like '%"+searchString.toUpperCase()+"%' or UPPER(e.msCustomerSpTbl.name1) like '%"+searchString.toUpperCase()+"%')");
			}
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			String query			=	queryBuf.toString();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<Object[]>) qry.list();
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
		return new EntityWithPageCount(screeningList, size);
	}
	
	public void updateActivePayer(String patientId,String episodeId,String payerId){
		
		Session session  	=	HibernateUtil.getSessionFactory().openSession();
		try{						
			session.beginTransaction();
			session.createQuery("update EpisodePayerPlanTbl set activePayer=0 where episodePayerPlanId != '"+payerId+"' and patientDetailsTbl.patientId='"+patientId+"' and episodeDetailsTbl.episodeId='"+episodeId+"' ").executeUpdate();
			
			session.createQuery("update EpisodePayerPlanTbl set activePayer=1 where episodePayerPlanId='"+payerId+"' and patientDetailsTbl.patientId='"+patientId+"' and episodeDetailsTbl.episodeId='"+episodeId+"'").executeUpdate();
			session.getTransaction().commit();
		}catch(Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
	}
	/**
	 * converting Payer Plan Details
	 * @param patId
	 * @param epiId
	 * @param pageNo
	 * @param pageSize
	 * @param searchString
	 * @param sortColumn
	 * @param sortDirection
	 * @param count
	 * @return
	 */
	public EntityWithPageCount convertPayerDetails(String patId,String epiId,HttpServletRequest request,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		List<Object[]> esList 	= 	null;
		List<Object[]> esListSize 	= 	null;
		List<EpisodeServiceRenderedTbl> serList = 	null;
		EpisodePayerPlanTbl epdPlan = util.getActivePayerPlanForPatient(patId,epiId);
		HttpSession ses =	request.getSession(false);
		UserProfilesTbl user = (UserProfilesTbl)ses.getAttribute("LoginDetails");
		Session session  	=	HibernateUtil.getSessionFactory().openSession();
		try{
			try{
				session.beginTransaction();
				String query		=	"from EpisodeServiceRenderedTbl e where e.patientDetailsTbl.patientId ='"+patId+"' and e.episodeDetailsTbl.episodeId='"+epiId+"' and e.episodeDetailsTblForErEpisodeId.episodeId is null and e.deleteFlag=1  and e.msMatServiceHeaderSpTbl.materialServiceSpId!='FEES00030' "; //and  e.msMatServiceHeaderSpTbl.mtposMara!='NORM'and e.msMatServiceHeaderSpTblByChangeMaterialServiceSpId.materialServiceSpId!='FEES0030'
				Query qry 			=	session.createQuery(query);
				serList 			=	(ArrayList<EpisodeServiceRenderedTbl>) qry.list();				
			} catch(Exception e){
				session.getTransaction().rollback();
				log.error(e);
			}
			Iterator srIt		=	serList.iterator();
			ArrayList<MsServicePackRateTbl> serPackList = new ArrayList<MsServicePackRateTbl>();
			Double interPatCat	=	0.00;
			if(epdPlan.getPatientDetailsTbl()!=null && epdPlan.getPatientDetailsTbl().getMasterInterPatCategoryTbl()!=null && epdPlan.getPatientDetailsTbl().getMasterInterPatCategoryTbl().getInterPatCategoryPer()>0){
				interPatCat	=	epdPlan.getPatientDetailsTbl().getMasterInterPatCategoryTbl().getInterPatCategoryPer();
			}
			int rateTypeId=0;
			int rateType=0;
			EpisodeServiceRenderedTbl epp = null;
			
			Date genDate = new Date(System.currentTimeMillis());
			while(srIt.hasNext()){
				epp		=	(EpisodeServiceRenderedTbl)srIt.next();
				rateTypeId=0;
				if(epp.getMsServicePackRateTbl()!=null && epp.getMsServicePackRateTbl().getMasterRateTypeTbl()!=null && epp.getMsServicePackRateTbl().getMasterRateTypeTbl().getRateTypeId()==1010){
					rateTypeId=epp.getMsServicePackRateTbl().getMasterRateTypeTbl().getRateTypeId();
				}else{
					rateTypeId=epdPlan.getMasterRateTypeTbl().getRateTypeId();
				}
				
				if(epp.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().equalsIgnoreCase("DROP000021")){
					
					serPackList = util.getPriceForDoctorService(epdPlan.getMsCustomerSpTbl().getMsCustAcctGrpSpTbl().getCustAcctGrpSpCode(),epdPlan.getMsCustomerSpTbl().getCustomerSpCode(),epdPlan.getMsCustomerSpTblByTariff().getCustomerSpCode(),epp.getEmpDetailsTblOnBehalfOrderBy().getEmployeeId(),rateTypeId,interPatCat,epdPlan.getMsCustomerSpTbl());
					if(serPackList!=null && serPackList.size()>0){
						for(MsServicePackRateTbl ms: serPackList){
							epp.setServicePrice(ms.getCharge());
							epp.setMsCustomerSpTbl(epdPlan.getMsCustomerSpTbl());
							if(ms.getServiceCode()!=null){
								epp.setServiceCode(ms.getServiceCode());
							}
							if(ms.getServicePackageAlias()!=null){
								epp.setServiceAlias(ms.getServicePackageAlias());
							}
							epp.setMsServicePackRateTbl(ms);
						}
					}
				}else if(epp.getMatServiceHeaderSpTblForBOM()!=null && epp.getMatServiceHeaderSpTblForBOM().getMaterialServiceSpId().equalsIgnoreCase(epp.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId())){
					
					serPackList	=	util.getPriceForService(epdPlan.getMsCustomerSpTbl().getMsCustAcctGrpSpTbl().getCustAcctGrpSpCode(), epp.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId(),epdPlan.getMsCustomerSpTbl().getCustomerSpCode(), epdPlan.getMsCustomerSpTblByTariff().getCustomerSpCode(), "",rateTypeId,interPatCat,epdPlan.getMsCustomerSpTbl());
					if(serPackList!=null && serPackList.size()>0){
						for(MsServicePackRateTbl ms: serPackList){
							epp.setServicePrice(ms.getCharge());
							epp.setMsCustomerSpTbl(epdPlan.getMsCustomerSpTbl());
							if(ms.getServiceCode()!=null){
								epp.setServiceCode(ms.getServiceCode());
							}
							if(ms.getServicePackageAlias()!=null){
								epp.setServiceAlias(ms.getServicePackageAlias());
							}
							epp.setMsServicePackRateTbl(ms);
						}
					}
				}else if(epp.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().equalsIgnoreCase("BEDC000001")){
					
					rateType=0;
					if(epp.getMsServicePackRateTbl()!=null){
						rateType=epp.getMsServicePackRateTbl().getMasterRateTypeTbl().getRateTypeId();
					}else{
						rateType=epdPlan.getMasterRateTypeTbl().getRateTypeId();
					}
					
					serPackList = util.getPriceForBedService(epdPlan.getMsCustomerSpTbl().getMsCustAcctGrpSpTbl().getCustAcctGrpSpCode(), epp.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId(),epdPlan.getMsCustomerSpTbl().getCustomerSpCode(),epdPlan.getMsCustomerSpTblByTariff().getCustomerSpCode(), "",rateType,interPatCat,epdPlan.getMsCustomerSpTbl());
					if(serPackList!=null && serPackList.size()>0){
						for(MsServicePackRateTbl ms: serPackList){
							epp.setRoomCharges(ms.getRoomCharges());
							epp.setNursingCare(ms.getNursingCare());
							epp.setMedicalSupportFacility(ms.getMedicalSupportFacility());
							epp.setAddnlNursingCare(ms.getAddnlNursingCare());
							epp.setAddnlMedicalSupportFacility(ms.getAddnlMedicalSupportFacility());
							epp.setLuxuryTaxAmount(ms.getLuxuryTaxAmount());
							epp.setServicePrice(ms.getCharge());
							epp.setMsCustomerSpTbl(epdPlan.getMsCustomerSpTbl());
							if(ms.getServiceCode()!=null){
								epp.setServiceCode(ms.getServiceCode());
							}
							if(ms.getServicePackageAlias()!=null){
								epp.setServiceAlias(ms.getServicePackageAlias());
							}
					
							PatientServiceWiseGstTbl	eppGst	=	(PatientServiceWiseGstTbl)util.getObject("PatientServiceWiseGstTbl", "episodeServiceRenderedTbl.serviceRenderedId", "", epp.getServiceRenderedId(), 0);
							if(eppGst!=null){
								if(ms.getMsMatServiceHeaderSpTbl().getMasterMaterialGroupSpTbl().getMaterialGroupSpId().toString().equals("116") && ms.getCharge()>4999 &&  ms.getMasterRateTypeTbl()!=null && ms.getMasterRateTypeTbl().getRateTypeCode()!=null && !ms.getMasterRateTypeTbl().getRateTypeCode().equalsIgnoreCase("ICU")
										&& !ms.getMasterRateTypeTbl().getRateTypeCode().equals("NICU") && !ms.getMasterRateTypeTbl().getRateTypeCode().equals("SUTE") &&
										!ms.getMasterRateTypeTbl().getRateTypeCode().equals("MBWO")){
									eppGst.setCgstPercentage(epp.getServicePrice()*0.025);
									eppGst.setSgstPercentage(epp.getServicePrice()*0.025);
								}else{
									eppGst.setCgstPercentage(0d);
									eppGst.setSgstPercentage(0d);
								}
								epp.setMsServicePackRateTbl(ms);
								eppGst.setEpisodeServiceRenderedTbl(epp);
								util.update(eppGst);
							}
						}
					}
				}else{
					
					if((epp.getMsMatServiceHeaderSpTbl().getMtposMara()!=null && epp.getMsMatServiceHeaderSpTbl().getMtposMara().equalsIgnoreCase("NORM")) || epp.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().equalsIgnoreCase("LUXT000001")){
						//No need to change the MRP for Pharmacy Items
					}else{
					serPackList	=	util.getPriceForService(epdPlan.getMsCustomerSpTbl().getMsCustAcctGrpSpTbl().getCustAcctGrpSpCode(), epp.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId(),epdPlan.getMsCustomerSpTbl().getCustomerSpCode(), epdPlan.getMsCustomerSpTblByTariff().getCustomerSpCode(), "",rateTypeId,interPatCat,epdPlan.getMsCustomerSpTbl());
					if(serPackList!=null && serPackList.size()>0){
						for(MsServicePackRateTbl ms: serPackList){
							epp.setServicePrice(ms.getCharge());
							epp.setMsCustomerSpTbl(epdPlan.getMsCustomerSpTbl());
							if(ms.getServiceCode()!=null){
								epp.setServiceCode(ms.getServiceCode());
							}
							if(ms.getServicePackageAlias()!=null){
								epp.setServiceAlias(ms.getServicePackageAlias());
							}
							epp.setMsServicePackRateTbl(ms);
						}
					}
				}
					session.update(epp);
				}		
				
				if(epdPlan!=null && epdPlan.getMsCustomerSpTbl()!=null && epdPlan.getMsCustomerSpTbl().getCustomerSpCode().equalsIgnoreCase("0110000006")){
					session.createQuery("delete PatientPaymentApportionmentTbl where episodeDetailsTbl.episodeId='"+epiId+"'").executeUpdate();
				}else{
					Criteria criteria = session.createCriteria(PatientPaymentApportionmentTbl.class);
					criteria.add(Restrictions.eq("episodeServiceRenderedTbl.serviceRenderedId", epp.getServiceRenderedId()));
					PatientPaymentApportionmentTbl patientPay = (PatientPaymentApportionmentTbl)criteria.uniqueResult();
					if(patientPay!=null){
						
						if(epp.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().equalsIgnoreCase("BEDC000001")){
							patientPay.setPatientContribution(epp.getConfirmedQty()*epp.getLuxuryTaxAmount());
							patientPay.setTpa1Contribution(epp.getConfirmedQty()*(epp.getServicePrice()-epp.getLuxuryTaxAmount()));
						}else if(epp.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().equalsIgnoreCase("LUXT000001")){
							patientPay.setPatientContribution(epp.getServicePrice()*epp.getConfirmedQty());
							patientPay.setTpa1Contribution(0d);
							patientPay.setIsMrp((byte)0);
							patientPay.setIsNonPayer((byte)1);
						}else{
							patientPay.setPatientContribution(0d);
							patientPay.setTpa1Contribution(epp.getServicePrice()*epp.getConfirmedQty());
							patientPay.setIsMrp((byte)1);
						}
						patientPay.setMsCustomerSpTblByTpa1PayerPlanId(epdPlan.getMsCustomerSpTbl());
						session.update(patientPay);
					}else{
						if(epp.getServiceAvail()!=0){
							PatientPaymentApportionmentTbl apportiomentBean = new PatientPaymentApportionmentTbl();
							apportiomentBean.setPatientDetailsTbl(epp.getPatientDetailsTbl());
							apportiomentBean.setEpisodeDetailsTbl(epp.getEpisodeDetailsTbl());
							apportiomentBean.setMsCustomerSpTblByTpa1PayerPlanId(epdPlan.getMsCustomerSpTbl());
							if(epp.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().equalsIgnoreCase("BEDC000001")){
								apportiomentBean.setPatientContribution(epp.getConfirmedQty()*epp.getLuxuryTaxAmount());
								apportiomentBean.setTpa1Contribution(epp.getConfirmedQty()*(epp.getServicePrice()-epp.getLuxuryTaxAmount()));
							}else if(epp.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().equalsIgnoreCase("LUXT000001")){
								apportiomentBean.setPatientContribution(epp.getServicePrice()*epp.getConfirmedQty());
								apportiomentBean.setTpa1Contribution(0d);
								apportiomentBean.setIsMrp((byte)0);
								apportiomentBean.setIsNonPayer((byte)1);
							}else{
								apportiomentBean.setPatientContribution(0d);
								apportiomentBean.setTpa1Contribution(epp.getServicePrice()*epp.getConfirmedQty());
								apportiomentBean.setIsMrp((byte)1);
								apportiomentBean.setIsNonPayer((byte)0);
							}
							apportiomentBean.setTpa2Contribution(0d);
							apportiomentBean.setTpa3Contribution(0d);
							apportiomentBean.setEpisodeServiceRenderedTbl(epp);
							apportiomentBean.setDiscountPrice(0d);
							apportiomentBean.setGeneratedDate(genDate);
							apportiomentBean.setGeneratedTime(genDate);
							apportiomentBean.setGeneratedBy("Change Payer Plan @ "+user.getUserName()+"-"+util.getDoctorFullName(user.getEmpDetailsTbl()));
							session.save(apportiomentBean);
						}
					}
				}
			}		
			//commited all the transactions
			session.getTransaction().commit();
			
			//Fetching updated data...
			String query1		=	"select e.masterMaterialGroupSpTbl.materialGroupSpDesc,e.masterDepartmentTbl.departmentDesc,e.serviceAlias,e.msCustomerSpTbl.name1,e.servicePrice,e.confirmedQty from EpisodeServiceRenderedTbl e where e.patientDetailsTbl.patientId ='"+patId+"' and e.episodeDetailsTbl.episodeId='"+epiId+"' and e.deleteFlag=1 and e.msMatServiceHeaderSpTbl.isStockable='0' ";
			if(searchString != null && !searchString.equals("")) {
				query1			= 	query1+" and (UPPER(e.masterMaterialGroupSpTbl.materialGroupSpDesc) like '%"+searchString.toUpperCase()+"%' or UPPER(e.masterDepartmentTbl.departmentDesc) like '%"+searchString.toUpperCase()+"%' or UPPER(e.serviceAlias) like '%"+searchString.toUpperCase()+"%' or UPPER(e.msCustomerSpTbl.name1) like '%"+searchString.toUpperCase()+"%')";
			}
			switch(sortColumn) {
				case 0:
					String sortD=sortDirection.equals("asc") ? "desc" : "asc";
					query1 = query1+" order by e.serviceRenderedId "+sortD+"";
					break;
				case 1:
					query1		=	query1+" order by e.masterMaterialGroupSpTbl.materialGroupSpDesc "+sortDirection+"";
					 break;
				case 2:
					query1		=	query1+" order by e.masterDepartmentTbl.departmentDesc "+sortDirection+"";
					 break;
				case 3:
					query1		=	query1+" order by e.serviceAlias "+sortDirection+"";
					 break;
				case 4:
					query1		=	query1+" order by e.msCustomerSpTbl.name1 "+sortDirection+"";
					 break;
				case 5:
					query1		=	query1+" order by e.servicePrice "+sortDirection+"";
					 break;
				case 6:
					query1		=	query1+" order by e.quantity "+sortDirection+"";
					 break;
				case 7:
					query1		=	query1+" order by (e.servicePrice*e.quantity) "+sortDirection+"";
					 break;
			}
			Session session1  	=	HibernateUtil.getSessionFactory().openSession();	
			try{
				session1.beginTransaction();
			    Query qry1 			=	session1.createQuery(query1).setMaxResults(pageSize);
			    esListSize = session1.createQuery(query1).list();
			    qry1.setFirstResult(pageSize * (pageNo.intValue() - 1));
			    esList 				=	(List<Object[]>) qry1.list();
			    session1.getTransaction().commit();
			    
			} catch(Exception e){
				util.printStackTraceMessage(e);
				log.error(e);
				session1.getTransaction().rollback();
			}
			finally {
				if(session1.isOpen()){
					session1.close();
				}
			}
		} catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		finally {
			if(session.isOpen()){
				session.close();
			}
		}
		return new EntityWithPageCount(esList, esListSize.size());
	}

}