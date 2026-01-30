package com.cgsl.neura.administration;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.CashierWorkListVO;
import com.cgsl.neura.bean.DiscountHeaderTbl;
import com.cgsl.neura.bean.EpisodeDetailsTbl;
import com.cgsl.neura.bean.EpisodePayerPlanTbl;
import com.cgsl.neura.bean.EpisodeServiceRenderedTbl;
import com.cgsl.neura.bean.LabSampleMcTbl;
import com.cgsl.neura.bean.PackageGroupTestTbl;
import com.cgsl.neura.bean.PatientPaymentApportionmentTbl;
import com.cgsl.neura.bean.RefundHeaderTbl;
import com.cgsl.neura.bean.SampleCollectionSearchOutputVO;
import com.cgsl.neura.dao.UtilityDAO;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;

@SuppressWarnings({"unchecked","rawtypes"})
public class LaboratoryWorkListDAO {
	Utility util				=	Utility.getInstance();
	UtilityDAO udao 				= 	 UtilityDAO.getInstance();
	org.apache.log4j.Logger log	=	Logger.getLogger(LaboratoryWorkListDAO.class);	
	SimpleDateFormat sdf		=	new SimpleDateFormat("yyyy-MM-dd");
	
	/**
	 * @param episodeId
	 * @param remarks
	 * @return
	 */
	
	
	/**
	 * @param cwvo
	 * @return list
	 */
	public ArrayList getPateintDetails(CashierWorkListVO cwvo){
		ArrayList list						=	new ArrayList();
		ArrayList epList					=	new ArrayList();
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		double service=0;
		try{			
			session.beginTransaction();
			
			String s			=	"from EpisodeServiceRenderedTbl e "+
									"where e.episodeDetailsTbl.status='open' and e.masterMaterialGroupSpTbl.materialGroupSpId=29 ";
			if(cwvo.getFromDate()!=null && !cwvo.getFromDate().equalsIgnoreCase("") && cwvo.getToDate()!=null && !cwvo.getToDate().equals("")){
				s				=	s+" and e.generatedDate between '"+cwvo.getFromDate()+"' and '"+cwvo.getToDate()+"' ";
			}
			s					=	s+" order by e.patientDetailsTbl.patientId";		
			epList				=	(ArrayList)session.createQuery(s).list();
			Iterator it			=	epList.iterator();
			while(it.hasNext()){
				EpisodeServiceRenderedTbl ep	=	(EpisodeServiceRenderedTbl)it.next();
				CashierWorkListVO ca			=	new CashierWorkListVO();
				ca.setServiceID(ep.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId());
				ca.setDate(ep.getGeneratedDate().toString());
				ca.setEpisodeID(ep.getEpisodeDetailsTbl().getEpisodeId());
				ca.setPatientID(ep.getPatientDetailsTbl().getPatientId());
				ca.setEpisodeType(ep.getEpisodeDetailsTbl().getEpisodeType());										
				ca.setDepartment(ep.getMasterDepartmentTbl().getDeptId().toString());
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
	public ArrayList getServiceRender(CashierWorkListVO cwvo){
		ArrayList list						=	new ArrayList();
		ArrayList eList						=	new ArrayList();
		SimpleDateFormat sdf				=	new SimpleDateFormat("yyyy-MM-dd");
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		double service=0;
		try{			
			session.beginTransaction();
			String s						="from EpisodeServiceRenderedTbl e where e.patientDetailsTbl.patientId='"+cwvo.getPatientID()+"' and e.episodeDetailsTbl.status='open' and e.confirmedQty>=0 and deleteFlag=1 order by e.confirmedQty desc,e.generatedDate ";
			
			eList							=	(ArrayList)session.createQuery(s).list();
			Iterator it						=	eList.iterator();
			while(it.hasNext()){
				EpisodeServiceRenderedTbl e	=	(EpisodeServiceRenderedTbl)it.next();
				CashierWorkListVO ca		=	new CashierWorkListVO();
				ca.setDate(sdf.format(e.getGeneratedDate()));
				ca.setEpisodeID(e.getEpisodeDetailsTbl().getEpisodeId());
				ca.setPatientID(e.getPatientDetailsTbl().getPatientId());
				ca.setEpisodeType(e.getEpisodeDetailsTbl().getEpisodeType());										
				ca.setServiceAvail(e.getServiceAvail().toString());		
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
	 * @param confimedQuan
	 * @param minAmount
	 * @return total amount
	 */
	public double getPayment(String patientid,String episodeid,int confimedQuan,double minAmount){
		ArrayList list						=	new ArrayList();
		double d=0;
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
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
	public double getCreditLimt(String patientid,String episodeid){
		ArrayList list						=	new ArrayList();
		double d							=	0;
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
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
			if((!cvo.getDescription().equals("")) && (cvo.getDescription()!=null) && (cvo.getDescription().equalsIgnoreCase("self"))||(cvo.getDescription().equalsIgnoreCase("Corperate"))){
					cvo.setCreditLimit(ep.getCreditLimit());
					d						=	cvo.getCreditLimit();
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
	 * @return amount
	 */
	public double getPayerContribution(String patientid,String episodeid,String sid){
		ArrayList list						=	new ArrayList();
		double d							=	0;
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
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
	 * @return multiple discount
	 */
	public String getDiscountHeader(String patientid,String episodeid){
		ArrayList list						=	new ArrayList();
		String q							=	"";
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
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
	 * @return service discount
	 */
	public double getDiscountDetailed(String patientid,String episodeid,String serviceId){
		ArrayList list						=	new ArrayList();
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		double d=0;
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
	 * @return refund
	 */
	public String getRefundHeader(String patientid,String episodeid){
		ArrayList list						=	new ArrayList();
		String q							=	"";
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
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
	 * @return refund amount
	 */
	public double getRefundDetailed(String patientid,String episodeid,String serviceId){
		ArrayList list						=	new ArrayList();
		double d							=	0;
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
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
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return d;
	}
	
	/**
	 * @param inputVO
	 * @param request
	 * @return list
	 */
	
	public ArrayList searchIpd(HttpServletRequest request,String fromDate,String toDate) {
		ArrayList list 				= 	new ArrayList();
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			ArrayList pay 			= 	new ArrayList();
			ArrayList epList		=	new ArrayList();
			if (request.getAttribute("cashierlist") != null){
				pay 				= 	(ArrayList) request.getAttribute("cashierlist");
			}
			String query 			= 	"";
		
			query					=	"from EpisodeServiceRenderedTbl e where e.serviceAvail=0 and e.masterMaterialGroupSpTbl.materialGroupSpId=29 and e.deleteFlag=1  and e.serviceRenderedId not in "+
										"(select l.episodeServiceRenderedTbl.serviceRenderedId from LabSampleTbl l where l.patientDetailsTbl.patientId=e.patientDetailsTbl.patientId and l.isRejected!=1)";
			if (fromDate!=null && !fromDate.equals("") && toDate!=null && !toDate.equals("")) {
				query 				=	query+ " and e.generatedDate between '"+ fromDate	+ "' and '"	+ toDate+ "'";
			}
			query					=	query+" order by e.generatedDate DESC ";	
			epList					=	(ArrayList)session.createQuery(query).list();
			
			Iterator epit			=	epList.iterator();
			SampleCollectionSearchOutputVO outputVO 		=	null;
			while(epit.hasNext()) {
				EpisodeServiceRenderedTbl ep				=	(EpisodeServiceRenderedTbl)epit.next();
				outputVO 									=	new SampleCollectionSearchOutputVO();
				outputVO.setUniqueID(ep.getServiceRenderedId().toString());
				outputVO.setPatientID(ep.getPatientDetailsTbl().getPatientId());
				if (pay.size() != 0) {
					Iterator itpay 							= 	pay.iterator();
					while (itpay.hasNext()) {
						CashierWorkListVO cvo 				=	(CashierWorkListVO) itpay.next();
						
						if (outputVO.getUniqueID().equalsIgnoreCase(cvo.getServiceRenderId())&& outputVO.getPatientID().equalsIgnoreCase(cvo.getPatientID())) {
							
							if(ep.getEpisodeDetailsTbl().getEpisodeType().equalsIgnoreCase("ipd")){
								if ((cvo.getMinAmount() - cvo.getAmountPaid() == 0)	|| (cvo.getServicePrice() - cvo.getAmountPaid()	== 0)) {
									list.add(ep);
								}
							}
						}
					}
				}
			} //end of while
			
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
	
	@SuppressWarnings("unlikely-arg-type")
	public EntityWithPageCount searchOpd(Date fromDate,Date toDate,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String datFormat) {
		SimpleDateFormat sdf						=	new SimpleDateFormat(datFormat);
		List<EpisodeDetailsTbl> screeningList		= 	null;
		List<EpisodeDetailsTbl> screeningListSize 	= 	null;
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
			StringBuffer queryBuf  		= 	new StringBuffer("select e.patientDetailsTbl.patientId,e.patientDetailsTbl.firstName,e.patientDetailsTbl.lastName,e.patientDetailsTbl.masterGenderTbl.genderDesc,e.patientDetailsTbl.dob,e.episodeDetailsTbl.episodeId,e.orderId,e.generatedBy,e.generatedTime,(select count(p.priority) from EpisodeServiceRenderedTbl p where p.orderId=e.orderId and  p.priority=1),e.patientDetailsTbl.masterPatientcategoryTbl.patientCategoryDesc,e.patientDetailsTbl.masterPatientcategoryTbl.patientCategoryId, e.patientDetailsTbl.middleName from EpisodeServiceRenderedTbl e where e.deleteFlag='1' and e.paymentFlag=1 and  e.episodeDetailsTbl.episodeType in('opd','proc','diag','hlck')  and e.masterMaterialGroupSpTbl.materialGroupSpId='29' and e.serviceAvail='0'");

			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and e.generatedDate >= '"+sdf.format(fromDate)+"' and e.generatedDate <= '"+sdf.format(toDate)+"'");
			}else{
				queryBuf.append(" and e.generatedDate >= '"+util.getCurrentServerDate()+"'");
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and ((UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+searchString+"%')  or (UPPER(e.episodeDetailsTbl.episodeId) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.episodeType) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.status) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.masterGenderTbl.genderDesc) like '%"+searchString+"%') or (UPPER(e.orderId) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.masterPatientcategoryTbl.patientCategoryDesc) like '%"+searchString+"%')"
						+ " or (UPPER(e.episodeDetailsTbl.empDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.empDetailsTbl.middleName) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.empDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.middleName) like '%"+searchString+"%')  or (UPPER(e.episodeDetailsTbl.empDetailsTbl.masterTitleTbl.titleDesc) like '%"+searchString+"%'))");
			}
			queryBuf.append(" group by e.patientDetailsTbl.patientId,e.patientDetailsTbl.firstName,e.patientDetailsTbl.lastName,e.patientDetailsTbl.masterGenderTbl.genderDesc,e.patientDetailsTbl.dob,e.episodeDetailsTbl.episodeId,e.orderId,e.generatedBy,e.generatedTime,e.patientDetailsTbl.masterPatientcategoryTbl.patientCategoryDesc,e.patientDetailsTbl.masterPatientcategoryTbl.patientCategoryId, e.patientDetailsTbl.middleName ");
			switch(sortColumn) {
				case 0:
					queryBuf.append(" order by e.generatedTime desc");
					break;
				case 1:
					queryBuf.append(" order by e.patientDetailsTbl.patientId "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.patientDetailsTbl.firstName "+sortDirection+"");
					break;	
				case 3:
					queryBuf.append(" order by e.patientDetailsTbl.masterGenderTbl.genderDesc "+sortDirection+"");
					break;
				case 4:
					queryBuf.append(" order by e.patientDetailsTbl.dob "+sortDirection+"");
					break;
				case 5:
					queryBuf.append(" order by e.episodeDetailsTbl.episodeId "+sortDirection+"");
					break;
				case 6:
					queryBuf.append(" order by e.orderId "+sortDirection+"");
					break;	
				case 7:
					queryBuf.append(" order by e.generatedBy "+sortDirection+"");
					break;	
				case 8:
					queryBuf.append(" order by e.generatedTime "+sortDirection+"");
					break;	
				case 9:
					queryBuf.append(" order by e.patientDetailsTbl.masterPatientcategoryTbl.patientCategoryDesc "+sortDirection+"");
					break;
			}
			String query			=	queryBuf.toString();
			screeningListSize = session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<EpisodeDetailsTbl>) qry.list();
			session.getTransaction().commit();
		} catch(Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return new EntityWithPageCount(screeningList, screeningListSize.size());
	}
	
	@SuppressWarnings("unlikely-arg-type")
	public EntityWithPageCount searchIpdEmgDac(Date fromDate,Date toDate,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String datFormat) {
		SimpleDateFormat sdf						=	new SimpleDateFormat(datFormat);
		List<EpisodeDetailsTbl> screeningList		= 	null;
		List<EpisodeDetailsTbl> screeningListSize 	= 	null;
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
			StringBuffer queryBuf  		= 	new StringBuffer("select e.patientDetailsTbl.patientId,e.patientDetailsTbl.firstName,e.patientDetailsTbl.lastName,e.patientDetailsTbl.masterGenderTbl.genderDesc,e.patientDetailsTbl.dob,e.episodeDetailsTbl.episodeId,e.orderId,e.generatedBy,e.generatedTime,(select count(p.priority) from EpisodeServiceRenderedTbl p where p.orderId=e.orderId and  p.priority=1),e.patientDetailsTbl.masterPatientcategoryTbl.patientCategoryDesc,e.patientDetailsTbl.masterPatientcategoryTbl.patientCategoryId, e.patientDetailsTbl.middleName from EpisodeServiceRenderedTbl e where e.deleteFlag='1' and e.episodeDetailsTbl.episodeType in('ipd','emg','dac')  and e.masterMaterialGroupSpTbl.materialGroupSpId='29' and e.serviceAvail='0' ");
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and e.generatedDate >= '"+sdf.format(fromDate)+"' and e.generatedDate < '"+sdf.format(tDate)+"'");
			}else{
				queryBuf.append(" and e.generatedDate >='"+util.getCurrentServerDate()+"'");
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and ((UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.middleName) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.episodeId) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.episodeType) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.status) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.masterGenderTbl.genderDesc) like '%"+searchString+"%') or (UPPER(e.orderId) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.masterPatientcategoryTbl.patientCategoryDesc) like '%"+searchString+"%'))");
			}
			queryBuf.append(" group by e.patientDetailsTbl.patientId,e.patientDetailsTbl.firstName,e.patientDetailsTbl.lastName,e.patientDetailsTbl.masterGenderTbl.genderDesc,e.patientDetailsTbl.dob,e.episodeDetailsTbl.episodeId,e.orderId,e.generatedBy,e.generatedTime,e.patientDetailsTbl.masterPatientcategoryTbl.patientCategoryDesc,e.patientDetailsTbl.masterPatientcategoryTbl.patientCategoryId, e.patientDetailsTbl.middleName ");
			switch(sortColumn) {
			case 0:
				queryBuf.append(" order by e.generatedTime desc");
				break;
			case 1:
				queryBuf.append(" order by e.patientDetailsTbl.patientId "+sortDirection+"");
				break;
			case 2:
				queryBuf.append(" order by e.patientDetailsTbl.firstName "+sortDirection+"");
				break;	
			case 3:
				queryBuf.append(" order by e.patientDetailsTbl.masterGenderTbl.genderDesc "+sortDirection+"");
				break;
			case 4:
				queryBuf.append(" order by e.patientDetailsTbl.dob "+sortDirection+"");
				break;
			case 5:
				queryBuf.append(" order by e.episodeDetailsTbl.episodeId "+sortDirection+"");
				break;
			case 6:
				queryBuf.append(" order by e.orderId "+sortDirection+"");
				break;	
			case 7:
				queryBuf.append(" order by e.generatedBy "+sortDirection+"");
				break;	
			case 8:
				queryBuf.append(" order by e.generatedTime "+sortDirection+"");
				break;
			case 9:
				queryBuf.append(" order by e.patientDetailsTbl.masterPatientcategoryTbl.patientCategoryDesc "+sortDirection+"");
				break;
			}
			String query			=	queryBuf.toString();
			screeningListSize=session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<EpisodeDetailsTbl>) qry.list();
			session.getTransaction().commit();
		} catch(Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return new EntityWithPageCount(screeningList, screeningListSize.size());
	}
	
	@SuppressWarnings("unlikely-arg-type")
	public EntityWithPageCount searchSampleCollected(Date fromDate,Date toDate,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String datFormat) {
		SimpleDateFormat sdf						=	new SimpleDateFormat(datFormat);
		List<LabSampleMcTbl> screeningList		= 	null;
		List<LabSampleMcTbl> screeningListSize 	= 	null;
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
			StringBuffer queryBuf  		= 	new StringBuffer("select e.patientDetailsTbl.patientId,e.patientDetailsTbl.firstName,e.patientDetailsTbl.lastName,e.patientDetailsTbl.masterGenderTbl.genderDesc,e.patientDetailsTbl.dob,e.episodeDetailsTbl.episodeId,e.orderID,e.timeOfCollection,(select count(p.priority) from EpisodeServiceRenderedTbl p where p.orderId=e.orderID and  p.priority=1),e.patientDetailsTbl.masterPatientcategoryTbl.patientCategoryDesc,e.patientDetailsTbl.masterPatientcategoryTbl.patientCategoryId from  LabSampleMcTbl e where  e.isAcknowledged =0 ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and e.dateOfCollection >= '"+sdf.format(fromDate)+"' and e.dateOfCollection < '"+sdf.format(tDate)+"'");
			}else{
				queryBuf.append(" and date(e.timeOfCollection) >= '"+util.getCurrentServerDate()+"'");
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and ((UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+searchString+"%')  or (UPPER(e.episodeDetailsTbl.episodeId) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.episodeType) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.status) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.masterGenderTbl.genderDesc) like '%"+searchString+"%') or (UPPER(e.orderID) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.masterPatientcategoryTbl.patientCategoryDesc) like '%"+searchString+"%'))");
			}
			queryBuf.append(" group by e.patientDetailsTbl.patientId,e.patientDetailsTbl.firstName,e.patientDetailsTbl.lastName,e.patientDetailsTbl.masterGenderTbl.genderDesc,e.patientDetailsTbl.dob,e.episodeDetailsTbl.episodeId,e.orderID,e.timeOfCollection,e.patientDetailsTbl.masterPatientcategoryTbl.patientCategoryDesc,e.patientDetailsTbl.masterPatientcategoryTbl.patientCategoryId ");
			switch(sortColumn) {
				case 0:
					queryBuf.append(" order by e.patientDetailsTbl.patientId "+sortDirection+"");
					break;
				case 1:
					queryBuf.append(" order by e.patientDetailsTbl.firstName "+sortDirection+"");
					break;	
				case 2:
					queryBuf.append(" order by e.patientDetailsTbl.masterGenderTbl.genderDesc "+sortDirection+"");
					break;
				case 3:
					queryBuf.append(" order by e.patientDetailsTbl.dob "+sortDirection+"");
					break;
				case 4:
					queryBuf.append(" order by e.episodeDetailsTbl.episodeId "+sortDirection+"");
					break;
				case 5:
					queryBuf.append(" order by e.orderID "+sortDirection+"");
					break;
				case 6:
					queryBuf.append(" order by e.timeOfCollection "+sortDirection+"");
					break;
				case 7:
					queryBuf.append(" order by e.patientDetailsTbl.masterPatientcategoryTbl.patientCategoryDesc "+sortDirection+"");
					break;
					
			}
			String query			=	queryBuf.toString();
			screeningListSize=session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<LabSampleMcTbl>) qry.list();
			session.getTransaction().commit();
		} catch(Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return new EntityWithPageCount(screeningList, screeningListSize.size());
	}
	
	@SuppressWarnings("unlikely-arg-type")
	public EntityWithPageCount searchSampleAck(Date fromDate,Date toDate,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String datFormat) {
		SimpleDateFormat sdf						=	new SimpleDateFormat(datFormat);
		List<LabSampleMcTbl> screeningList		= 	null;
		List<LabSampleMcTbl> screeningListSize 	= 	null;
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
			StringBuffer queryBuf  		= 	new StringBuffer("select e.patientDetailsTbl.patientId,e.patientDetailsTbl.firstName,e.patientDetailsTbl.lastName,e.patientDetailsTbl.masterGenderTbl.genderDesc,e.patientDetailsTbl.dob,e.episodeDetailsTbl.episodeId,e.orderID,dateOfAck,(select count(p.priority) from EpisodeServiceRenderedTbl p where p.orderId=e.orderID and  p.priority=1),e.patientDetailsTbl.masterPatientcategoryTbl.patientCategoryDesc,e.patientDetailsTbl.masterPatientcategoryTbl.patientCategoryId from  LabSampleMcTbl e where  e.isAcknowledged =1 ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and e.dateOfCollection >= '"+sdf.format(fromDate)+"' and e.dateOfCollection < '"+sdf.format(tDate)+"'");
			}else{
				queryBuf.append(" and date(e.dateOfAck) >= '"+util.getCurrentServerDate()+"'");
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and ((UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+searchString+"%')  or (UPPER(e.episodeDetailsTbl.episodeId) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.episodeType) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.status) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.masterGenderTbl.genderDesc) like '%"+searchString+"%') or (UPPER(e.orderID) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.masterPatientcategoryTbl.patientCategoryDesc) like '%"+searchString+"%'))");
			}
			queryBuf.append(" group by e.patientDetailsTbl.patientId,e.patientDetailsTbl.firstName,e.patientDetailsTbl.lastName,e.patientDetailsTbl.masterGenderTbl.genderDesc,e.patientDetailsTbl.dob,e.episodeDetailsTbl.episodeId,e.orderID,e.dateOfAck,e.patientDetailsTbl.masterPatientcategoryTbl.patientCategoryDesc,e.patientDetailsTbl.masterPatientcategoryTbl.patientCategoryId ");
			switch(sortColumn) {
				case 0:
					queryBuf.append(" order by e.patientDetailsTbl.patientId "+sortDirection+"");
					break;
				case 1:
					queryBuf.append(" order by e.patientDetailsTbl.firstName "+sortDirection+"");
					break;	
				case 2:
					queryBuf.append(" order by e.patientDetailsTbl.masterGenderTbl.genderDesc "+sortDirection+"");
					break;
				case 3:
					queryBuf.append(" order by e.patientDetailsTbl.dob "+sortDirection+"");
					break;
				case 4:
					queryBuf.append(" order by e.episodeDetailsTbl.episodeId "+sortDirection+"");
					break;
				case 5:
					queryBuf.append(" order by e.orderID "+sortDirection+"");
					break;
				case 6:
					queryBuf.append(" order by e.dateOfAck "+sortDirection+"");
					break;
				case 7:
					queryBuf.append(" order by e.patientDetailsTbl.masterPatientcategoryTbl.patientCategoryDesc "+sortDirection+"");
					break;
			}
			String query			=	queryBuf.toString();
			screeningListSize=session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<LabSampleMcTbl>) qry.list();
			session.getTransaction().commit();
		} catch(Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return new EntityWithPageCount(screeningList, screeningListSize.size());
	}
	//Offline Lab
	public ArrayList<PackageGroupTestTbl> getPendingOrderList(String episodeId,String patientId,String orderId){
		ArrayList<PackageGroupTestTbl> list	=	new ArrayList<PackageGroupTestTbl>();
		Session session  	=	HibernateUtil.getSessionFactory().openSession();	
		try{
			session.beginTransaction();
			StringBuffer qry	=	new StringBuffer("from PackageGroupTestTbl p where p.patientDetailsTbl.patientId='"+patientId+"' and p.episodeDetailsTbl.episodeId='"+episodeId+"' and p.orderId='"+orderId+"' and p.episodeServiceRenderedTbl.deleteFlag='1' ");
			list				=	(ArrayList<PackageGroupTestTbl>)session.createQuery(qry.toString()).list();
			session.getTransaction().commit();
		}catch(Exception e){
			e.printStackTrace();
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){session.close();}
		}
		return list;
	}
	//Newly Added for Lab HistoPathology WL
	@SuppressWarnings("unlikely-arg-type")
	public EntityWithPageCount searchHistoWL(Date fromDate,Date toDate,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String datFormat) {
		SimpleDateFormat sdf						=	new SimpleDateFormat(datFormat);
		List<EpisodeDetailsTbl> screeningList		= 	null;
		List<EpisodeDetailsTbl> screeningListSize 	= 	null;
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
			StringBuffer queryBuf  		    = 	new StringBuffer("select e.patientDetailsTbl.patientId,e.patientDetailsTbl.firstName,e.patientDetailsTbl.lastName,e.episodeDetailsTbl.episodeId,e.orderID,e.episodeServiceRenderedTbl.serviceAlias,e.episodeServiceRenderedTbl.generatedTime,e.episodeServiceRenderedTbl.serviceRenderedId,e.patientDetailsTbl.middleName from LabSampleMcTbl e where  e.isAcknowledged='1' and e.episodeServiceRenderedTbl.msMatServiceHeaderSpTbl.masterDepartmentTbl.deptId='1484' and e.sampleId not in (select r.labSampleMcTbl.sampleId from LabResultMcTbl r  where r.patientDetailsTbl.patientId=e.patientDetailsTbl.patientId) ");

			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and e.dateOfCollection >= '"+sdf.format(fromDate)+"' and e.dateOfCollection <= '"+sdf.format(tDate)+"'");
			}else{
				queryBuf.append(" and e.dateOfCollection >= '"+util.getCurrentServerDate()+"'");
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and ((UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.middleName) like '%"+searchString+"%')  or (UPPER(e.episodeDetailsTbl.episodeId) like '%"+searchString+"%') or (UPPER(e.episodeServiceRenderedTbl.serviceAlias) like '%"+searchString+"%')  or (UPPER(e.orderID) like '%"+searchString+"%'))");
			}
			queryBuf.append(" group by e.patientDetailsTbl.patientId,e.patientDetailsTbl.firstName,e.patientDetailsTbl.lastName,e.episodeDetailsTbl.episodeId,e.orderID,e.episodeServiceRenderedTbl.serviceAlias,e.episodeServiceRenderedTbl.generatedTime,e.episodeServiceRenderedTbl.serviceRenderedId,e.patientDetailsTbl.middleName ");
			switch(sortColumn) {
				case 0:
					queryBuf.append(" order by e.episodeServiceRenderedTbl.generatedTime,e.orderID,e.patientDetailsTbl.firstName,e.episodeServiceRenderedTbl.serviceAlias desc");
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
					queryBuf.append(" order by e.orderID "+sortDirection+"");
					break;
				case 6:
					queryBuf.append(" order by e.episodeServiceRenderedTbl.serviceAlias "+sortDirection+"");
					break;	
				case 7:
					queryBuf.append(" order by e.episodeServiceRenderedTbl.generatedTime "+sortDirection+"");
					break;	
					
			}
			String query			=	queryBuf.toString();
			screeningListSize = session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<EpisodeDetailsTbl>) qry.list();
			session.getTransaction().commit();
		} catch(Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return new EntityWithPageCount(screeningList, screeningListSize.size());
	}
	
	
	//update barcodeId in packageGroupTestTbl
	public boolean	updateContainerInPackGrpTestTbl(Integer packId,Integer id){
		Boolean flag	=	false;
		Session session  	=	HibernateUtil.getSessionFactory().openSession();	
		try{
			session.beginTransaction();
			StringBuffer qry	=	new StringBuffer("update PackageGroupTestTbl p set p.masterContainerTypeTbl.containerTypeId='"+id+"' where p.packageGroupTestId='"+packId+"' ");
			int i	=	session.createQuery(qry.toString()).executeUpdate();
			session.getTransaction().commit();
			if(i!=0){
				flag	=	true;
			}
		}catch(Exception e){
			e.printStackTrace();
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){session.close();}
		}
		return flag;
	}

}