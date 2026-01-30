package com.cgsl.neura.administration;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;
import com.cgsl.neura.bean.AdmissionCheckListTbl;
import com.cgsl.neura.bean.DiscountHeaderTbl;
import com.cgsl.neura.bean.DiscountServiceDetailsTbl;
import com.cgsl.neura.bean.EpisodePayerPlanTbl;
import com.cgsl.neura.bean.EpisodeServiceRenderedTbl;
import com.cgsl.neura.bean.MasterBedTbl;
import com.cgsl.neura.bean.MasterCostCenterTbl;
import com.cgsl.neura.bean.MasterMaterialServiceHeaderTbl;
import com.cgsl.neura.bean.MasterMmfiIntegrationTbl;
import com.cgsl.neura.bean.MmfiTransactionPostingTbl;
import com.cgsl.neura.bean.PatientPaymentApportionmentTbl;
import com.cgsl.neura.bean.RefundHeaderTbl;
import com.cgsl.neura.bean.RefundServiceDetailsTbl;
import com.cgsl.neura.bean.ServiceWorkListPharmacyVO;
import com.cgsl.neura.bean.ServiceWorkListVO;
import com.cgsl.neura.bean.TransferBedTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;

/**
 * Feb 4, 2013
 * @author anil.kumar
 * @version
 */
@SuppressWarnings({"rawtypes","unchecked","unlikely-arg-type"})
public class ServiceWorkListDAO {
	org.apache.log4j.Logger log					=	Logger.getLogger(ServiceWorkListDAO.class);
	Utility util 								= 	Utility.getInstance();
	/**
	 * @param sVO
	 * @return list
	 */
	public ArrayList searchNurseActivityDetails(ServiceWorkListVO sVO) {
		ArrayList list							=	new ArrayList();
		ArrayList nList							=	new ArrayList();
		Session session 						= 	HibernateUtil.getSessionFactory().openSession();
		try {	
			session.beginTransaction();
			SimpleDateFormat sdf				=	new SimpleDateFormat("dd/MM/yyyy");
			SimpleDateFormat tsdf				=	new SimpleDateFormat("yyyy-MM-dd");
			String fromDate						=	tsdf.format(sdf.parse(sVO.getFromDate()));
			String toDate						=	tsdf.format(sdf.parse(sVO.getToDate()));
			String qry							=	"select n.id,n.patientDetailsTbl.patientId,n.episodeDetailsTbl.episodeId,n.masterCareTypeTbl.careDesc,n.masterUomTbl.uomDesc,n.intervals,n.noOfEntries,n.episodeDetailsTbl.episodeType,b.masterBedTbl.bedName,b.masterWardTbl.wardName,n.patientDetailsTbl.firstName,n.patientDetailsTbl.lastName from NurseIpInstructionTbl n,BookBedTbl b where n.isCareGiven=0 and n.patientDetailsTbl.patientId=b.patientDetailsTbl.patientId and n.episodeDetailsTbl.episodeId=b.episodeDetailsTbl.episodeId and b.masterWardTbl.wardId="+sVO.getWardNo()+" and n.episodeDetailsTbl.status='open' and n.startDate>='"+fromDate+"' and n.endDate<='"+toDate+"'";
			nList								=	(ArrayList)session.createQuery(qry).list();
			Iterator it							=	nList.iterator();
			while(it.hasNext()){
				Object[] obj					=	(Object[])it.next();
				ServiceWorkListVO serviceVO		=	new ServiceWorkListVO();
				serviceVO.setServiceRenderedId(obj[0].toString());
				serviceVO.setPatientId(obj[1].toString());
				serviceVO.setEpisodeId(obj[2].toString());
				serviceVO.setCareDesc(obj[3].toString());
				serviceVO.setUnitOfMeasure(obj[4].toString());
				serviceVO.setInterval(obj[5].toString());
				serviceVO.setNoOfTimes(obj[6].toString());
				serviceVO.setEpisodeType(obj[7].toString());
				serviceVO.setBedName(obj[8].toString());
				serviceVO.setWardNo(obj[9].toString());
				if(obj[10]!=null && obj[11]!=null){
					serviceVO.setPatientName(obj[10].toString()+" "+obj[11].toString());
				}
				list.add(serviceVO);
			}
			session.getTransaction().commit();
		} catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return list;
	}
	/**
	 * @param sVO
	 * @return list
	 */
	public ArrayList searchDPlanDetails(ServiceWorkListVO sVO){
		ArrayList list							=	new ArrayList();
		ArrayList dietList						=	new ArrayList();
		Session session 						= 	HibernateUtil.getSessionFactory().openSession();
		try{
			SimpleDateFormat sdf				=	new SimpleDateFormat("dd/MM/yyyy");
			SimpleDateFormat tsdf				=	new SimpleDateFormat("yyyy-MM-dd");
			String fromDate						=	tsdf.format(sdf.parse(sVO.getFromDate()));
			String toDate						=	tsdf.format(sdf.parse(sVO.getToDate()));
			session.beginTransaction();
			list								=	(ArrayList)session.createQuery("from AdmissionCheckListTbl a where a.createdDate between '"+fromDate+"' and '"+toDate+"' and (a.patientDetailsTbl.patientId,a.episodeDetailsTbl.episodeId) not in (select d.patientDetailsTbl.patientId,d.episodeDetailsTbl.episodeId from DietPlanTbl d where d.episodeDetailsTbl.status='open') and a.episodeDetailsTbl.status='open'").list();
			Iterator it							=	list.iterator();
			while(it.hasNext()){
				AdmissionCheckListTbl adm		=	(AdmissionCheckListTbl)it.next();
				ServiceWorkListVO serviceVO		=	new ServiceWorkListVO();
				serviceVO.setPatientId(adm.getPatientDetailsTbl().getPatientId());
				serviceVO.setEpisodeId(adm.getEpisodeDetailsTbl().getEpisodeId());
				serviceVO.setEpisodeType(adm.getEpisodeDetailsTbl().getEpisodeType());
				serviceVO.setBedName(adm.getMasterBedTbl().getBedId().toString());
				serviceVO.setWardNo(adm.getMasterWardTbl().getWardId().toString());
				serviceVO.setDate(sdf.format(adm.getCreatedDate()));
				dietList.add(serviceVO);
			}
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return dietList;
	}
	/**
	 * @param id
	 */
	public void updateNurseActivity(String id){
		Session session 						= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			session.createQuery("update NurseIpInstructionTbl set isCareGiven=1 where id='"+id+"'").executeUpdate();
			session.getTransaction().commit();
		} catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
	}
	public MmfiTransactionPostingTbl getTranactionDetails(UserProfilesTbl vo,int matSerId){
		MmfiTransactionPostingTbl mmfi			=	new MmfiTransactionPostingTbl();
		Session session 						= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			int id								=	0;
			String priceType					=	"";
			double standardPrice=0,movingPrice=0;
			MasterMaterialServiceHeaderTbl matSer	=	new MasterMaterialServiceHeaderTbl();
			matSer								=	(MasterMaterialServiceHeaderTbl)session.createQuery("from MasterMaterialServiceHeaderTbl m where m.materialServiceId="+matSerId+" and m.masterLocationTbl.locationId="+vo.getMasterLocationTbl().getLocationId()+"").uniqueResult();
			int valId							=	matSer.getMasterValuationClassTbl().getValuationClassId();
			if(matSer.getMasterProfitCenterTbl()!=null){
				id									=	matSer.getMasterProfitCenterTbl().getProfitCenterId();
			}
			priceType							=	matSer.getPriceControl();
			standardPrice						=	matSer.getStandaredPrice();
			movingPrice							=	matSer.getMovingPrice();
			MasterMmfiIntegrationTbl mm			=	new MasterMmfiIntegrationTbl();
			mm									=	(MasterMmfiIntegrationTbl)session.createQuery("from MasterMmfiIntegrationTbl m where m.masterValuationClassTbl.valuationClassId="+valId+" and m.masterMovementTypeTbl.movementTypeCode=117 and m.masterTransactionTypesTbl.transactionTypeCode='SRWL'").uniqueResult();
			if(mm!=null){
				mmfi.setMasterValuationClassTbl(matSer.getMasterValuationClassTbl());
				mmfi.setPriceType(priceType);
				mmfi.setStandardPrice(standardPrice);
				mmfi.setMovingPrice(movingPrice);	
				mmfi.setMasterServiceEntityTbl(mm.getMasterServiceEntityTbl());
				mmfi.setMasterLocationTbl(mm.getMasterLocationTbl());
				mmfi.setMasterMovementTypeTbl(mm.getMasterMovementTypeTbl());
				mmfi.setMasterAccountKeyTbl(mm.getMasterAccountKeyTbl());
				mmfi.setMasterGlAccountTblByCreditGlAccountId(mm.getMasterGlAccountTblByCreditGlAccountId());
				mmfi.setMasterGlAccountTblByDebitGlAccountId(mm.getMasterGlAccountTblByDebitGlAccountId());
				mmfi.setCreditPostingKey(mm.getCreditPostingKey());
				mmfi.setDebitPostingKey(mm.getDebitPostingKey());
				mmfi.setMasterGroupTbl(mm.getMasterGroupTbl());
				mmfi.setMasterTransactionTypesTbl(mm.getMasterTransactionTypesTbl());
				mmfi.setAccountType(mm.getMasterGlAccountTblByCreditGlAccountId().getMasterAccountTypeTbl().getAccountTypeId());
				if(id!=0){
					ArrayList costList				=	new ArrayList();
					costList						=	(ArrayList)session.createQuery("from MasterCostCenterTbl c where c.masterProfitCenterTbl.profitCenterId="+id+"").list();
					Iterator cit					=	costList.iterator();
					while(cit.hasNext()){
						MasterCostCenterTbl cost	=	(MasterCostCenterTbl)cit.next();
						mmfi.setMasterCostCenterTbl(cost);
					}
				}
			}else{
				mmfi							=	null;
			}
			session.getTransaction().commit();
		} catch(Exception e){
			mmfi	=	null;
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return mmfi;
	}
	/**
	 * @param id
	 * @param i
	 * @param s
	 */
	public void updateServieAvail(String id,int i,int s) {
		Session session 						= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			session.createQuery("update EpisodeServiceRenderedTbl e set e.serviceAvail="+s+",e.confirmedQty="+i+" where e.serviceRenderedId="+id+"").executeUpdate();
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
	}
	/**
	 * @param svo
	 * @return ServiceWorkListVO
	 */
	public ServiceWorkListVO getServiceDetails(ServiceWorkListVO svo){
		EpisodeServiceRenderedTbl epd			=	new EpisodeServiceRenderedTbl();
		Session session 						= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			epd									=	(EpisodeServiceRenderedTbl)session.createQuery("from EpisodeServiceRenderedTbl e where e.serviceRenderedId="+svo.getServiceRenderedId()+"").uniqueResult();
			svo.setServicePrice(epd.getServicePrice());
			svo.setDepartment(epd.getMasterDepartmentTbl().getDeptId().toString());
			svo.setPatientId(epd.getPatientDetailsTbl().getPatientId());
			svo.setEpisodeId(epd.getEpisodeDetailsTbl().getEpisodeId());
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return svo;
	}
	/**
	 * @param serviceId
	 * @param batchNo
	 * @param storeId
	 * @param issuedQuantity
	 */
	public void inventoryBatch(String serviceId,String batchNo,int storeId,int issuedQuantity,String materialDocId){
		Session session 						= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			session.createQuery("update InventoryBatchTbl i set i.issueQuantity=i.issueQuantity+"+issuedQuantity+" where i.masterMaterialServiceHeaderTbl.materialServiceId="+serviceId+" and i.batchNo='"+batchNo+"' and i.masterStoreTbl.storeId="+storeId+" and i.materialDocumentId='"+materialDocId+"'").executeUpdate();
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		
	}
	/**
	 * @param serviceId
	 * @param storeId
	 * @param stock
	 */
	public void materialMaster(String serviceId,int storeId,int stock){
		Session session 						= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			session.createQuery("update MasterMaterialStoreTbl set totalStock=totalStock-"+stock+" where masterMaterialServiceHeaderTbl.materialServiceId="+serviceId+" and masterStoreTbl.storeId="+storeId+"").executeUpdate();
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
	}
	/**
	 * @param sVO
	 * @return
	 */
	public ArrayList searchGroupDetails(ServiceWorkListVO sVO){
		ArrayList list							=	new ArrayList();
		ArrayList epList						=	new ArrayList();
		Session session 						= 	HibernateUtil.getSessionFactory().openSession();
		try{	
			boolean firstClause 				= 	true;
			session.beginTransaction();
			SimpleDateFormat sdf				=	new SimpleDateFormat("yyyy-MM-dd");
			SimpleDateFormat tsdf				=	new SimpleDateFormat("yyyy-MM-dd");
			StringBuffer queryBuf  				= 	new StringBuffer("from EpisodeServiceRenderedTbl c");
			if(!sVO.getFromDate().equalsIgnoreCase("") && (!sVO.getToDate().equalsIgnoreCase(""))){
				queryBuf.append(" where c.generatedDate between '"+sdf.format(sVO.getFromDate())+"' and '"+sdf.format(sVO.getToDate())+"'");
			    firstClause 					= 	false;
			}
			if(sVO.getServiceGroup()!=null && !sVO.getServiceGroup().trim().equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" c.masterServiceMaterialGroupTbl.serviceMaterialGroupId="+sVO.getServiceGroup()+"");
				firstClause 					= 	false;
			}
			if(sVO.getDepartment()!=null && !sVO.getDepartment().trim().equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" c.masterDepartmentTbl.deptId="+sVO.getDepartment()+"");
				firstClause 					= 	false;
			}
			if(sVO.getServiceStatus()!=null && !sVO.getServiceStatus().trim().equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" c.serviceAvail="+sVO.getServiceStatus()+"");
				firstClause 					= 	false;
			}
			if(sVO.getEpisodeType()!=null && !sVO.getEpisodeType().trim().equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" c.episodeDetailsTbl.episodeType="+sVO.getEpisodeType()+"");
				firstClause 					= 	false;
			}
			String hqlQuery 					= 	queryBuf.toString();
			epList								=	(ArrayList)session.createQuery(hqlQuery).list();
			Iterator it							=	epList.iterator();
			while(it.hasNext()){
				EpisodeServiceRenderedTbl ep	=	(EpisodeServiceRenderedTbl)it.next();
				ServiceWorkListVO serviceVO		=	new ServiceWorkListVO();
				serviceVO.setPatientId(ep.getPatientDetailsTbl().getPatientId());
				serviceVO.setEpisodeId(ep.getEpisodeDetailsTbl().getEpisodeId());
				serviceVO.setEpisodeType(ep.getEpisodeDetailsTbl().getEpisodeType());
				serviceVO.setDepartment(ep.getMasterDepartmentTbl().getDeptId().toString());
				serviceVO.setDate(tsdf.format(ep.getGeneratedDate()));
				serviceVO.setQuantity(ep.getQuantity());
				serviceVO.setServiceRenderedId(ep.getServiceRenderedId().toString());
				list.add(serviceVO);
			}
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return list;
	}
	/**
	 * @param s
	 * @return list
	 */
	public ArrayList getServiceRenderDetails(String s){
		ArrayList list							=	new ArrayList();
		Session session 						= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			EpisodeServiceRenderedTbl ep		=	new EpisodeServiceRenderedTbl();
			ep=(EpisodeServiceRenderedTbl)session.createQuery("from EpisodeServiceRenderedTbl e where e.serviceRenderedId="+s+"").uniqueResult();
			ServiceWorkListPharmacyVO phvo		=	new ServiceWorkListPharmacyVO();
			phvo.setPatientId(ep.getPatientDetailsTbl().getPatientId());
			phvo.setEpisodeId(ep.getEpisodeDetailsTbl().getEpisodeId());
			phvo.setTotquantity(ep.getQuantity());
			phvo.setUsedquantity(ep.getConfirmedQty());
			list.add(phvo);
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return list;
	}
	/**
	 * @param cwvo
	 * @return
	 */
	public ArrayList getServiceRender1(ServiceWorkListVO cwvo) {
		ArrayList list							=	new ArrayList();
		double service							=	0;
		double minamount						=	0;
		SimpleDateFormat sdf					=	new SimpleDateFormat(util.getDateFormat());
		SimpleDateFormat sdf1					=	new SimpleDateFormat("dd/MM/yyyyy");	
		ArrayList eList							=	new ArrayList();
		Session session  						=	HibernateUtil.getSessionFactory().openSession();
		try {
			String date 						=	"";
			String date1						=	"";
			if(cwvo.getFromDate()!=null && cwvo.getToDate()!=null){								
				date  							= 	sdf.format(sdf1.parse(cwvo.getFromDate()));
				date1 							= 	sdf.format(sdf1.parse(cwvo.getToDate()));
			}
			session.beginTransaction();								
			String s							=	" from EpisodeServiceRenderedTbl a where a.generatedDate between '"+date+"' and '"+date1+"' and a.episodeDetailsTbl.status='open' and a.serviceAvail=0 and a.episodeDetailsTbl.episodeType='"+cwvo.getEpisodeType()+"' and a.deleteFlag=1 order by a.patientDetailsTbl.patientId";
			eList								=	(ArrayList)session.createQuery(s).list();
			Iterator it							=	eList.iterator();
			while(it.hasNext()){
				EpisodeServiceRenderedTbl e		=	(EpisodeServiceRenderedTbl)it.next();
				ServiceWorkListVO   vo  		= 	new ServiceWorkListVO();
				vo.setDate(sdf1.format(e.getGeneratedDate()));
				vo.setEpisodeId(e.getEpisodeDetailsTbl().getEpisodeId());
				vo.setPatientId(e.getPatientDetailsTbl().getPatientId());
				vo.setEpisodeType(e.getEpisodeDetailsTbl().getEpisodeType());										
				vo.setDepartment(e.getMasterDepartmentTbl().getDeptId().toString());
				vo.setServiceRenderedId(e.getServiceRenderedId().toString());
				vo.setQuantity(e.getQuantity());
				service							=	e.getQuantity()*e.getServicePrice();
				vo.setServicePrice(service);
				vo.setMinAmount(minamount);
				vo.setAmountPaid(0);					
				vo.setConfirmedQuantity(e.getConfirmedQty());
				vo.setUsedQuantity(e.getQuantity()-e.getConfirmedQty());
				vo.setServiceAvail(e.getServiceAvail().toString());				
				list.add(vo);
			}					
			session.getTransaction().commit();								
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}finally{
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
	public ArrayList getServiceRender2(ServiceWorkListVO cwvo) {
		ArrayList list							=	new ArrayList();
		ArrayList eList							=	new ArrayList();
		double service							=	0;
		double minamount						=	0;
		Session session  						=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();								
			
			String s							=	" from EpisodeServiceRenderedTbl a where a.patientDetailsTbl.patientId='"+cwvo.getPatientId()+"' and a.episodeDetailsTbl.status='open' and a.confirmedQty>=0 and a.serviceAvail=0 and a.deleteFlag=1 order by a.confirmedQty,a.generatedDate";
			eList								=	(ArrayList)session.createQuery(s).list();
			Iterator it							=	eList.iterator();
			while(it.hasNext()){
				EpisodeServiceRenderedTbl e 	= 	(EpisodeServiceRenderedTbl)it.next();
				ServiceWorkListVO   vo  		= 	new ServiceWorkListVO();													
				vo.setEpisodeId(e.getEpisodeDetailsTbl().getEpisodeId());
				vo.setPatientId(e.getPatientDetailsTbl().getPatientId());
				vo.setEpisodeType(e.getEpisodeDetailsTbl().getEpisodeType());										
				vo.setDepartment(e.getMasterDepartmentTbl().getDeptId().toString());
				vo.setServiceRenderedId(e.getServiceRenderedId().toString());
				vo.setQuantity(e.getQuantity());
				service=e.getQuantity()*e.getServicePrice();
				vo.setServicePrice(service);
				vo.setMinAmount(minamount);
				vo.setAmountPaid(0);					
				vo.setConfirmedQuantity(e.getConfirmedQty());
				vo.setUsedQuantity(e.getQuantity()-e.getConfirmedQty());
				vo.setServiceAvail(e.getServiceAvail().toString());	
				list.add(vo);
			}		
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return list;	
	}
	/**
	 * @param patientid
	 * @param episodeid
	 * @return payAmount
	 */
	public double getPayment1(String patientid,String episodeid) {	
		double d					=	0.00;
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();		
			ArrayList 	payList					=   (ArrayList)session.createQuery("select sum(t.totalAmount) from PaymentDetailsTbl t where t.patientDetailsTbl.patientId = '"+patientid+"' and t.episodeDetailsTbl.episodeId = '"+episodeid+"'").list();
			if(payList != null && payList.size()>0 && payList.get(0)!=null) {
				d 								= 	(Double)payList.get(0);
			}
			session.getTransaction().commit();	
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}finally{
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
	public double getCreditLimt1(String patientid,String episodeid) {
		  double d								=	0;
		  ArrayList eList						=	new ArrayList();
		  Session session  						=	HibernateUtil.getSessionFactory().openSession();
		  try {
			  session.beginTransaction();		
			  eList								=	(ArrayList)session.createQuery(" from EpisodePayerPlanTbl e where e.patientDetailsTbl.patientId='"+patientid+"' and e.episodeDetailsTbl.episodeId='"+episodeid+"'").list();
			  Iterator it						=	eList.iterator();
			  while(it.hasNext()){
				  ServiceWorkListVO cvo			=	 new ServiceWorkListVO();
				  EpisodePayerPlanTbl  epi   	=   (EpisodePayerPlanTbl)it.next();
				  if((cvo.getDescription()!=null) && (cvo.getDescription().equalsIgnoreCase("Self")) || (cvo.getDescription().equalsIgnoreCase("Corperate"))){
					  
					  cvo.setCreditLimit(epi.getCreditLimit());
					  d							=	cvo.getCreditLimit();
				   }
			  }
		      session.getTransaction().commit();
		  }catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		  }finally{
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
	 * @return payer contribution
	 */
	public double getPayerContribution(String patientid,String episodeid,String sid) {
		double d       							=   0;
		ArrayList eList							=	new ArrayList();
		Session session  						=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();		
			eList								=	(ArrayList)session.createQuery(" from PatientPaymentApportionmentTbl t where t.episodeServiceRenderedTbl.serviceRenderedId = '"+sid+"' and t.patientDetailsTbl.patientId = '"+patientid+"' and t.episodeDetailsTbl.episodeId = '"+episodeid+"'").list();
			Iterator it 						= 	eList.iterator();
			 while(it.hasNext()){
				  ServiceWorkListVO cvo			=	 new ServiceWorkListVO();
				  PatientPaymentApportionmentTbl  epi	=   (PatientPaymentApportionmentTbl)it.next();											
				  cvo.setAuthorizationAmount(epi.getTpa1Contribution()+epi.getTpa2Contribution()+epi.getTpa3Contribution());
				  d								=	cvo.getAuthorizationAmount();
			 }
			 session.getTransaction().commit();	
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return d;
	}				
	/**
	 * @param patientid
	 * @param episodeid
	 * @return discount Amt
	 */
	public String getDiscountHeader(String patientid,String episodeid) {
		ArrayList eList							=	new ArrayList();
		String q								=	"";	
		Session session  						=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			eList								=	(ArrayList)session.createQuery(" from DiscountHeaderTbl a where a.patientDetailsTbl.patientId = '"+patientid+"' and a.episodeDetailsTbl.episodeId = '"+episodeid+"'").list();
			Iterator it 						= 	eList.iterator();
			while(it.hasNext()){
				  ServiceWorkListVO cvo			=	 new ServiceWorkListVO();
				  DiscountHeaderTbl  dis   		=   (DiscountHeaderTbl)it.next();
				  cvo.setTotalDiscountAmount(dis.getTotalDiscountAmount());
				  cvo.setMultipleDiscount(dis.getIsMultipleDiscount());
				  String mm						=	new Double(cvo.getTotalDiscountAmount()).toString();
			      String i						=	new Integer(cvo.getMultipleDiscount()).toString();
				  if(cvo.getTotalDiscountAmount()!=0) {									
						mm  					=  mm.concat(",");
						q   					=  mm.concat(i);
				  } else {
						mm						=	"";
						i						=	"";
						q						=	mm.concat(i);
				  }
			}
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}finally{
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
	 * @return discount details
	 */
	public double getDiscountDetailed(String patientid,String episodeid,String serviceId){
		double d								=	0;
		ArrayList eList							=	new ArrayList();
		Session session  						=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			eList								=	(ArrayList)session.createQuery("from DiscountServiceDetailsTbl t where t.discountHeaderTbl.patientDetailsTbl.patientId = '"+patientid+"' and t.discountHeaderTbl.episodeDetailsTbl.episodeId ='"+episodeid+"' and t.masterMaterialServiceHeaderTbl.materialServiceId = '"+serviceId+"'").list();
			Iterator it = eList.iterator();
			while(it.hasNext()) {
				ServiceWorkListVO cvo			=	 new ServiceWorkListVO();
				DiscountServiceDetailsTbl  dis  =   (DiscountServiceDetailsTbl)it.next();						
				cvo.setServiceDiscountAmount(dis.getDiscountAmount());	
				if(cvo.getServiceDiscountAmount()!=0) {
					d 							= 	cvo.getServiceDiscountAmount();
				}	
		  }
		  session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return d;
	}					
	/**
	 * @param patientid
	 * @param episodeid
	 * @return refund amt
	 */
	public String getRefundHeader(String patientid,String episodeid) {
		String q								=	"";
		ArrayList eList							=	new ArrayList();
		Session session  						=	HibernateUtil.getSessionFactory().openSession();
		try {
			 session.beginTransaction();		
			 eList								=	(ArrayList)session.createQuery(" from RefundHeaderTbl a where a.patientDetailsTbl.patientId = '"+patientid+"' and a.episodeDetailsTbl.episodeId = '"+episodeid+"'").list();
			 Iterator it 						= 	eList.iterator();
			 while(it.hasNext()) {
				 ServiceWorkListVO cvo			=	 new ServiceWorkListVO();
				 RefundHeaderTbl  refund   		=   (RefundHeaderTbl)it.next();	
				 cvo.setTotalRefundAmount(refund.getTotalRefundAmount());
				 if(refund.getIsMultipleRefund() != null) {
					 cvo.setMultipleRefund(refund.getIsMultipleRefund());
				 }else {
					 cvo.setMultipleRefund(0);
				 }
				 String mm						=	new Double(cvo.getTotalRefundAmount()).toString();
				 String i						=	new Integer(cvo.getMultipleRefund()).toString();
				 if(cvo.getTotalRefundAmount()!=0) {
					mm 							= 	mm.concat(",");
					q  							= 	mm.concat(i);
				 }else {
					 mm							=	"";
					 i							=	"";
					 q							=	mm.concat(",");
				 }													
			 }
			 session.getTransaction().commit();				
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}finally{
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
	 * @return refund amt
	 */
	public double getRefundDetailed(String patientid,String episodeid,String serviceId) {
		ArrayList eList							=	new ArrayList();
		double d								=	0;
		Session session  						=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();		
			eList								=	(ArrayList)session.createQuery("from RefundServiceDetailsTbl t where t.refundHeaderTbl.patientDetailsTbl.patientId = '"+patientid+"' and t.refundHeaderTbl.episodeDetailsTbl.episodeId ='"+episodeid+"' and t.episodeServiceRenderedTbl.serviceRenderedId = "+serviceId+"").list();
			Iterator it 						= 	eList.iterator();
			 while(it.hasNext()) {
				 ServiceWorkListVO cvo			=	 new ServiceWorkListVO();
				 RefundServiceDetailsTbl  refund=   (RefundServiceDetailsTbl)it.next();	
				 cvo.setServiceRefundAmount(refund.getRefundAmount());													
				 if(cvo.getServiceRefundAmount()!=0) {												
					d							=	cvo.getServiceRefundAmount();
				}
			}
			session.getTransaction().commit();	
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return d;
	}
	/**
	 * @param svo
	 * @return
	 */
	public ArrayList confirmServices(ServiceWorkListVO svo){
		ArrayList list							=	new ArrayList();
		ArrayList epList						=	new ArrayList();
		Session session  						=	HibernateUtil.getSessionFactory().openSession();
		try {		
			SimpleDateFormat sdf				=	new SimpleDateFormat("yyyy-MM-dd");
			SimpleDateFormat sdf1				=	new SimpleDateFormat("dd/MM/yyyyy");					
			String date  						= 	sdf.format(sdf1.parse(svo.getFromDate()));
			String date1 						= 	sdf.format(sdf1.parse(svo.getToDate()));
			session.beginTransaction();
			epList								=	(ArrayList)session.createQuery(" from EpisodeServiceRenderedTbl e where e.episodeDetailsTbl.episodeType='"+svo.getEpisodeType()+"' and e.episodeDetailsTbl.status='open' and e.confirmedQty>0 and e.masterDepartmentTbl.deptId='"+svo.getDepartment()+"' and e.generatedDate between '"+date+"' and '"+date1+"'").list();
			Iterator it							=	epList.iterator();
			while(it.hasNext()){
				EpisodeServiceRenderedTbl ep	=	(EpisodeServiceRenderedTbl)it.next();
				ServiceWorkListVO phvo			=	new ServiceWorkListVO();
				phvo.setPatientId(ep.getPatientDetailsTbl().getPatientId());
				phvo.setEpisodeId(ep.getEpisodeDetailsTbl().getEpisodeId());
				phvo.setEpisodeType(ep.getEpisodeDetailsTbl().getEpisodeType());
				phvo.setServiceAvail(ep.getServiceAvail().toString());
				phvo.setDate(sdf1.format(ep.getGeneratedDate()));
				phvo.setDepartment(ep.getMasterDepartmentTbl().getDeptId().toString());
				phvo.setServiceStatus(ep.getServiceAvail().toString());
				phvo.setQuantity(ep.getConfirmedQty());
				phvo.setConfirmedQuantity(ep.getQuantity()-ep.getConfirmedQty());
				list.add(phvo);
			}
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return list;
	}
	/**
	 * @param patientId
	 * @param episodeId
	 * @return list
	 */
	public ArrayList parentBed(String patientId,String episodeId){
		ServiceWorkListVO svo					=	new ServiceWorkListVO();
		ArrayList list							=	new ArrayList();
		ArrayList epList						=	new ArrayList();
		Session session 						= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			epList								=	(ArrayList)session.createQuery("select b.masterDepartmentTbl.deptId,e.masterMaterialServiceHeaderTbl.materialServiceId from EpisodeServiceRenderedTbl e,BookBedTbl b where b.patientDetailsTbl.patientId='"+patientId+"' and b.episodeDetailsTbl.episodeId='"+episodeId+"' and b.patientDetailsTbl.patientId=e.patientDetailsTbl.patientId and b.episodeDetailsTbl.episodeId=e.episodeDetailsTbl.episodeId and b.masterDepartmentTbl.deptId=e.masterDepartmentTbl.deptId and e.serviceAvail=0").list();
			Iterator it=epList.iterator();
			while(it.hasNext()){
				Object[] obj					=	(Object[])it.next();
				svo.setDepartment(obj[0].toString());
				svo.setServiceId(obj[1].toString());
				list.add(svo);
			}
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return list;
	}
	/**
	 * @param patientId
	 * @param episodeId
	 * @param materialId
	 * @param episodeType
	 * @return list
	 */
	public ArrayList pharmacyList(String patientId,String episodeId,String materialId,String episodeType){
		ArrayList list							=	new ArrayList();
		ArrayList inlist						=	new ArrayList();
		SimpleDateFormat sdf					=	new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		SimpleDateFormat tsdf					=	new SimpleDateFormat("dd/MM/yyyy");
		String date=util.getCurrentDate();
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			inlist								=	(ArrayList)session.createQuery("select b.totalStock,a.issueQuantity,a.quantity,a.batchNo,a.expDate,a.masterStoreTbl.storeId,a.masterStoreTbl.storeDesc,a.masterMaterialServiceHeaderTbl.materialServiceId,a.masterLocationTbl.locationId,a.masterLocationTbl.locationDesc,a.materialDocumentId from InventoryBatchTbl a,MasterMaterialStoreTbl b where a.masterMaterialServiceHeaderTbl.materialServiceId=b.masterMaterialServiceHeaderTbl.materialServiceId and b.masterMaterialServiceHeaderTbl.materialServiceId="+materialId+" and a.masterStoreTbl.storeId=b.masterStoreTbl.storeId and a.masterStoreTbl.storeCode=(select c.masterWardTbl.wardCode from BookBedTbl c where c.patientDetailsTbl.patientId='"+patientId+"' and c.episodeDetailsTbl.episodeId='"+episodeId+"' and '"+date+"' between c.dateFrom  and c.dateTo) order by a.expDate").list();
			Iterator it							=	inlist.iterator();
			int i=0;
			while(it.hasNext()){
				Object[] obj					=	(Object[])it.next();
				ServiceWorkListPharmacyVO svo	=	new ServiceWorkListPharmacyVO();
				i								=	Integer.parseInt(obj[2].toString());
				svo.setUsedquantity(Integer.parseInt(obj[1].toString()));
				svo.setTotquantity(i-svo.getUsedquantity());
				svo.setTotalStock(Integer.parseInt(obj[0].toString()));
				svo.setServiceId(obj[7].toString());
				svo.setBatch(obj[3].toString());
				svo.setExpiryDate(tsdf.format(sdf.parse(obj[4].toString())));
				svo.setStoreId(obj[5].toString());
				svo.setLocationId(obj[8].toString());
				svo.setStoreDesc(obj[6].toString());
				svo.setLocationDesc(obj[9].toString());
				svo.setMaterialDocumentId(obj[10].toString());
				list.add(svo);
			}
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return list;
	}
	/**
	 * @param patientId
	 * @param episodeId
	 * @param materialId
	 * @param episodeType
	 * @param store
	 * @return list
	 */
	public ArrayList pharmacyListopd(String patientId,String episodeId,String materialId,String episodeType,int store){
		ArrayList list							=	new ArrayList();
		ArrayList inlist						=	new ArrayList();
		SimpleDateFormat sdf					=	new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		SimpleDateFormat tsdf					=	new SimpleDateFormat("dd/MM/yyyy");
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			inlist								=	(ArrayList)session.createQuery("select b.totalStock,a.issueQuantity,a.quantity,a.batchNo,a.expDate,a.masterStoreTbl.storeId,a.masterStoreTbl.storeDesc,a.masterMaterialServiceHeaderTbl.materialServiceId,a.masterLocationTbl.locationId,a.masterLocationTbl.locationDesc,a.materialDocumentId from InventoryBatchTbl a,MasterMaterialStoreTbl b where a.masterMaterialServiceHeaderTbl.materialServiceId=b.masterMaterialServiceHeaderTbl.materialServiceId and a.masterStoreTbl.storeId=b.masterStoreTbl.storeId and a.masterLocationTbl.locationId=b.masterLocationTbl.locationId and b.masterMaterialServiceHeaderTbl.materialServiceId="+materialId+" and b.masterStoreTbl.storeId="+store+" order by a.expDate").list();
			Iterator it							=	inlist.iterator();
			int i								=	0;
			while(it.hasNext()){
				Object[] obj					=	(Object[])it.next();
				ServiceWorkListPharmacyVO svo	=	new ServiceWorkListPharmacyVO();
				i								=	Integer.parseInt(obj[2].toString());
				svo.setUsedquantity(Integer.parseInt(obj[1].toString()));
				svo.setTotquantity(i-svo.getUsedquantity());
				svo.setTotalStock(Integer.parseInt(obj[0].toString()));
				svo.setServiceId(obj[7].toString());
				svo.setBatch(obj[3].toString());
				svo.setExpiryDate(tsdf.format(sdf.parse(obj[4].toString())));
				svo.setStoreId(obj[5].toString());
				svo.setLocationId(obj[8].toString());
				svo.setStoreDesc(obj[6].toString());
				svo.setLocationDesc(obj[9].toString());
				svo.setMaterialDocumentId(obj[10].toString());
				list.add(svo);
			}
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return list;
	}
	/**
	 * @return list
	 */
	public ArrayList getBedMaintainence(){
		ArrayList list							=	new ArrayList();
		ArrayList bedList						=	new ArrayList();
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			bedList								=	(ArrayList)session.createQuery("from MasterBedTbl b where b.currentStatus in ('M','RC')").list();
			Iterator it							=	bedList.iterator();
			while(it.hasNext()){
				MasterBedTbl bed=	(MasterBedTbl)it.next();
				ServiceWorkListVO svo			=	new ServiceWorkListVO();
				svo.setServiceRenderedId(bed.getBedId().toString());
				svo.setBedName(bed.getBedName());
				svo.setNursingStation(bed.getNursingCategoryTbl().getMasterNursingStationTbl().getNursingStationDesc());
				svo.setRoom(bed.getNursingCategoryTbl().getMasterRateTypeTbl().getRateTypeDesc());
				svo.setFloor(bed.getNursingCategoryTbl().getMasterFloorTbl().getFloorDesc());
				list.add(svo);
			}
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return list;
	}
	/**
	 * @param id
	 */
	public void updateBedMain(String id){
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			session.createQuery("update MasterBedTbl b set b.currentStatus='A' where b.bedId="+id+"").executeUpdate();
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
	}
	/**
	 * @return list
	 */
	public ArrayList getBedTransferDetails(){
		SimpleDateFormat sdf					=	new SimpleDateFormat("dd/MM/yyyy");
		String date								=	util.getCurrentServerDate();
		ArrayList list							=	new ArrayList();
		ArrayList bedList						=	new ArrayList();
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			bedList								=	(ArrayList)session.createQuery("from TransferBedTbl t where t.bookBedTbl.dateFrom>='"+date+"' and t.bookBedTbl.dateTo<='"+date+"' and t.bookBedTbl.masterBedTbl.currentStatus='B' and t.bookBedTbl.lineId=2 and t.episodeDetailsTbl.status='open'").list();
			Iterator it							=	bedList.iterator();
			while(it.hasNext()){
				TransferBedTbl bed				=	(TransferBedTbl)it.next();
				ServiceWorkListVO svo			=	new ServiceWorkListVO();
				svo.setServiceRenderedId(bed.getBookBedTbl().getBookingId());
				svo.setPatientId(bed.getPatientDetailsTbl().getPatientId());
				svo.setPatientName(bed.getPatientDetailsTbl().getFirstName());
				svo.setGender(bed.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc());
				svo.setEpisodeId(bed.getEpisodeDetailsTbl().getEpisodeId());
				svo.setFromDate(sdf.format(bed.getBookBedTbl().getDateFrom()));
				svo.setToDate(sdf.format(bed.getBookBedTbl().getDateTo()));
				svo.setBedName(bed.getBookBedTbl().getMasterBedTbl().getBedId().toString());
				svo.setConsultation(bed.getBookBedTbl().getEmpDetailsTbl().getFirstName());
				svo.setSourceDepartment(bed.getMasterDepartmentTbl().getDepartmentDesc());
				svo.setSourceWard(bed.getMasterWardTbl().getWardName());
				svo.setSourceBed(bed.getMasterBedTbl().getBedId().toString());
				svo.setChangeDoctor(bed.getEmpDetailsTbl().getFirstName());
				svo.setEpisodeType(bed.getEpisodeDetailsTbl().getEpisodeType());
				list.add(svo);
			}
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return list;
	}
	/**
	 * @param id
	 */
	public void updateBedTranfer(String id,String status){
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			session.createQuery("update MasterBedTbl b set b.currentStatus='"+status+"' where b.bedId="+id+"").executeUpdate();
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
	}
	
	public EntityWithPageCount searchPendingServices(Date fromDate,Date toDate,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String patientId) {
		List<Object[]> screeningList = 	null;
		int size									=	0;
		Date   tDate = null;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			SimpleDateFormat sdf				=	new SimpleDateFormat(util.getDateFormat());
			StringBuffer queryBuf  		= 	new StringBuffer(" select e.episodeDetailsTbl.generatedDate," +
															"e.patientDetailsTbl.patientId, " +
					 										 " concat(e.patientDetailsTbl.firstName,concat(' ',e.patientDetailsTbl.lastName)), " +
					 										 " e.episodeDetailsTbl.episodeId, " +
					 										 "e.episodeDetailsTbl.episodeType," +
					 										 " e.msMatServiceHeaderSpTbl.masterMaterialGroupSpTbl.materialGroupSpDesc," +
					 										 " e.msMatServiceHeaderSpTbl.masterDepartmentTbl.departmentDesc," +
					 										 "e.msMatServiceHeaderSpTbl.materialDesc,e.serviceRenderedId " +
					 										 " from EpisodeServiceRenderedTbl e where e.episodeDetailsTbl.status='open' and e.serviceAvail=0 and e.deleteFlag=1 " +
															" and e.masterMaterialGroupSpTbl.materialGroupSpId not in ('166','116') ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and e.generatedDate >= '"+sdf.format(fromDate)+"' and e.generatedDate < '"+sdf.format(tDate)+"'");
			}
			
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and ((UPPER(e.episodeDetailsTbl.episodeId) like '%"+searchString+"%') or (UPPER(e.msMatServiceHeaderSpTbl.materialDesc) like '%"+searchString+"%') or (UPPER(e.masterMaterialGroupSpTbl.materialGroupSpDesc) like '%"+searchString+"%') or (UPPER(e.masterDepartmentTbl.departmentDesc) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+searchString+"%') or UPPER(e.episodeDetailsTbl.episodeType) like '%"+searchString+"%')");
			}
			switch(sortColumn) {
				case 0:
					String sortD=sortDirection.equals("asc") ? "desc" : "asc";
					queryBuf.append(" order by e.episodeDetailsTbl.generatedDate "+sortD+"");
					break;
				case 1:
					queryBuf.append(" order by e.patientDetailsTbl.patientId "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.patientDetailsTbl.firstName "+sortDirection+"");
					break;	
				case 3:
					queryBuf.append(" order by e.episodeDetailsTbl.episodeId "+sortDirection+"");
					break;	
				case 4:
					queryBuf.append(" order by e.episodeDetailsTbl.episodeType "+sortDirection+"");
					break;		
				case 5:
					queryBuf.append(" order by e.masterMaterialGroupSpTbl.materialGroupSpDesc "+sortDirection+"");
					break;
				case 6:
					queryBuf.append(" order by e.masterDepartmentTbl.departmentDesc "+sortDirection+"");
					break;	
				case 7:
					queryBuf.append(" order by e.msMatServiceHeaderSpTbl.materialDesc "+sortDirection+"");
					break;
				default:
					queryBuf.append(" order by e.episodeDetailsTbl.generatedDate desc");
					break;
			}
			String query			=	queryBuf.toString();
			StringBuffer queryBuf1  = 	new StringBuffer("select count(e.serviceRenderedId) from EpisodeServiceRenderedTbl e where e.episodeDetailsTbl.status='open' and e.serviceAvail=0 and e.deleteFlag=1 " +
					" and e.masterMaterialGroupSpTbl.materialGroupSpId not in ('166','116') ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf1.append(" and e.generatedDate >= '"+sdf.format(fromDate)+"' and e.generatedDate < '"+sdf.format(tDate)+"'");
			}
			
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(" and ((UPPER(e.episodeDetailsTbl.episodeId) like '%"+searchString+"%') or (UPPER(e.msMatServiceHeaderSpTbl.materialDesc) like '%"+searchString+"%') or (UPPER(e.masterMaterialGroupSpTbl.materialGroupSpDesc) like '%"+searchString+"%') or (UPPER(e.masterDepartmentTbl.departmentDesc) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+searchString+"%') or UPPER(e.episodeDetailsTbl.episodeType) like '%"+searchString+"%')");
			}
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<Object[]>) qry.list();
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return new EntityWithPageCount(screeningList, size);
	}
	
	/**
	 * @param serId
	 * @return
	 */
	public boolean confirmService(int serId){
		boolean flag=false;
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			session.createQuery("update EpisodeServiceRenderedTbl set serviceAvail=1,confirmedQty=quantity where serviceRenderedId="+serId+"").executeUpdate();
			flag=true;
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return flag;
	}
	
	public EntityWithPageCount searchPharmacyPendingServices(Date fromDate,Date toDate,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String patientId) {
		List<Object[]> screeningList = 	null;
		int size									=	0;
		Date   tDate = null;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			SimpleDateFormat sdf				=	new SimpleDateFormat(util.getDateFormat());
			StringBuffer queryBuf  		= 	new StringBuffer(" select e.episodeDetailsTbl.generatedDate,e.patientDetailsTbl.patientId, " +
					 										 " concat(e.patientDetailsTbl.firstName,concat(' ',e.patientDetailsTbl.lastName)), " +
					 										 " e.episodeDetailsTbl.episodeId, e.episodeDetailsTbl.episodeType," +
					 										 " e.masterDepartmentTbl.departmentDesc," +
					 										 " (select ep.masterDepartmentTbl.departmentDesc from EpisodeServiceRenderedTbl ep where ep.serviceRenderedId=e.serviceRenderedId),e.msMatServiceHeaderSpTbl.materialDesc,e.serviceRenderedId " +
															 " from EpisodeServiceRenderedTbl e where e.episodeDetailsTbl.status='open' and e.msMatServiceHeaderSpTbl.mtposMara='NORM' and  e.confirmedQty=0 and e.deleteFlag=1");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and e.generatedDate >= '"+sdf.format(fromDate)+"' and e.generatedDate < '"+sdf.format(tDate)+"'");
			}
			
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and ( (UPPER(e.msMatServiceHeaderSpTbl.materialDesc) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.episodeId) like '%"+searchString+"%') or (UPPER(e.masterMaterialGroupSpTbl.materialGroupSpDesc) like '%"+searchString+"%') or (UPPER(e.masterDepartmentTbl.departmentDesc) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+searchString+"%') or UPPER(e.episodeDetailsTbl.episodeType) like '%"+searchString+"%')");
			}
			switch(sortColumn) {
				case 0:
					String sortD=sortDirection.equals("asc") ? "desc" : "asc";
					queryBuf.append(" order by e.episodeDetailsTbl.generatedDate "+sortD+"");
					break;
				case 1:
					queryBuf.append(" order by e.patientDetailsTbl.patientId "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.patientDetailsTbl.firstName "+sortDirection+"");
					break;	
				case 3:
					queryBuf.append(" order by e.episodeDetailsTbl.episodeId "+sortDirection+"");
					break;	
				case 4:
					queryBuf.append(" order by e.episodeDetailsTbl.episodeType "+sortDirection+"");
					break;		
				case 5:
					queryBuf.append(" order by e.masterMaterialGroupSpTbl.materialGroupSpDesc "+sortDirection+"");
					break;
				case 6:
					queryBuf.append(" order by e.masterDepartmentTbl.departmentDesc "+sortDirection+"");
					break;	
				case 7:
					queryBuf.append(" order by e.msMatServiceHeaderSpTbl.materialDesc "+sortDirection+"");
					break;
				default:
					queryBuf.append(" order by e.episodeDetailsTbl.generatedDate desc");
					break;
			}
			String query			=	queryBuf.toString();
			StringBuffer queryBuf1  = 	new StringBuffer("select count(e.serviceRenderedId) from EpisodeServiceRenderedTbl e where e.episodeDetailsTbl.status='open' and  e.msMatServiceHeaderSpTbl.mtposMara='NORM' and  e.confirmedQty=0 and e.deleteFlag=1 ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf1.append(" and e.generatedDate >= '"+sdf.format(fromDate)+"' and e.generatedDate < '"+sdf.format(tDate)+"'");
			}
			
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(" and ( (UPPER(e.msMatServiceHeaderSpTbl.materialDesc) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.episodeId) like '%"+searchString+"%') or (UPPER(e.masterMaterialGroupSpTbl.materialGroupSpDesc) like '%"+searchString+"%') or (UPPER(e.masterDepartmentTbl.departmentDesc) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+searchString+"%') or UPPER(e.episodeDetailsTbl.episodeType) like '%"+searchString+"%')");
			}
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<Object[]>) qry.list();
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return new EntityWithPageCount(screeningList, size);
	}
	/**
	 * @param serId
	 * @return
	 */
	public boolean cancelPharmacyService(int serId,HttpServletRequest request){
		boolean flag=false;
		Session session  			=	HibernateUtil.getSessionFactory().openSession();	
		try{
			session.beginTransaction();
			HttpSession userSession	=	request.getSession(false);
			UserProfilesTbl user	=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
			String genBy				=	user.getUserName()+"-";
			if(user.getEmpDetailsTbl()!=null ){
				genBy				=	genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
			}
			EpisodeServiceRenderedTbl bean = (EpisodeServiceRenderedTbl)session.load(EpisodeServiceRenderedTbl.class, serId);
			if(bean!=null){
				bean.setDeleteFlag((byte)0);
				bean.setCancelledByWhom(genBy);
				bean.setCancelledRemarks("Cancelled from Service Worklist");
				bean.setCancelledDate(new Date(System.currentTimeMillis()));
				session.update(bean);
				flag=true;
			}
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return flag;
	}	
}