package com.cgsl.neura.administration;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;
import com.cgsl.neura.bean.CashierWorkListVO;
import com.cgsl.neura.bean.DiscountHeaderTbl;
import com.cgsl.neura.bean.EpisodePayerPlanTbl;
import com.cgsl.neura.bean.EpisodeServiceRenderedTbl;
import com.cgsl.neura.bean.PatientPaymentApportionmentTbl;
import com.cgsl.neura.bean.RadiologyPatientAcknowledgementTbl;
import com.cgsl.neura.bean.RefundHeaderTbl;
import com.cgsl.neura.clinical.RadiologyDAO;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;

@SuppressWarnings({"rawtypes","unchecked","unlikely-arg-type"})
public class RadiologyWorkListDAO {
	Utility util				=	Utility.getInstance();
	org.apache.log4j.Logger log	=	Logger.getLogger(RadiologyWorkListDAO.class);	
	SimpleDateFormat sdf		=	new SimpleDateFormat("yyyy-MM-dd");
		
	/**
	 * @param inputVO
	 * @param request
	 * @return list
	 */
	
	/*Method added from Labortory*/
	public EntityWithPageCount searchOpd(Date fromDate,Date toDate,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String datFormat) {
		log.info("-----: search searchOpd Method :-----");
		SimpleDateFormat sdf						=	new SimpleDateFormat(datFormat);
		List<EpisodeServiceRenderedTbl> screeningList		= 	null;
		List<EpisodeServiceRenderedTbl> screeningListSize 	= 	null;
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
			StringBuffer queryBuf  		= 	new StringBuffer("select e.patientDetailsTbl.patientId,e.patientDetailsTbl.firstName,e.patientDetailsTbl.lastName,e.serviceAlias,e.patientDetailsTbl.masterGenderTbl.genderDesc,e.patientDetailsTbl.dob,e.episodeDetailsTbl.episodeId,e.generatedBy,e.generatedTime,e.status,e.serviceRenderedId," +
																	"(select count(p.priority) from EpisodeServiceRenderedTbl p where p.orderId=e.orderId and  p.priority=1)," +
																	"(select p.empDetailsTblOnBehalfOrderBy.masterTitleTbl.titleDesc from  EpisodeServiceRenderedTbl p where p.serviceRenderedId=e.serviceRenderedId)," +
																	"(select p.empDetailsTblOnBehalfOrderBy.firstName from EpisodeServiceRenderedTbl p where p.serviceRenderedId=e.serviceRenderedId)," +
																	"(select p.empDetailsTblOnBehalfOrderBy.lastName from EpisodeServiceRenderedTbl p where p.serviceRenderedId=e.serviceRenderedId) "+
																	" from EpisodeServiceRenderedTbl e where e.paymentFlag='1' and e.deleteFlag='1' and e.episodeDetailsTbl.episodeType in('opd','proc','diag','hlck') and e.masterMaterialGroupSpTbl.materialGroupSpId='38'");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and e.generatedDate >= '"+sdf.format(fromDate)+"' and e.generatedDate <= '"+sdf.format(tDate)+"'");
			}else{
				queryBuf.append(" and e.generatedDate >= '"+util.getCurrentServerDate()+"'");
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and ((UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+searchString+"%')  or (UPPER(e.episodeDetailsTbl.episodeId) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.episodeType) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.status) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.masterGenderTbl.genderDesc) like '%"+searchString+"%') or (UPPER(e.serviceAlias) like '%"+searchString+"%') )");
			}
			queryBuf.append(" group by e.patientDetailsTbl.patientId,e.patientDetailsTbl.firstName,e.patientDetailsTbl.lastName,e.serviceAlias,e.patientDetailsTbl.masterGenderTbl.genderDesc,e.patientDetailsTbl.dob,e.episodeDetailsTbl.episodeId,e.generatedBy,e.generatedTime,e.orderId ,e.status,e.serviceRenderedId");
			switch(sortColumn) {
				case 0:
					String sortD	=	sortDirection.equals("asc") ? "desc" : "asc";
					queryBuf.append(" order by e.generatedTime "+sortD+"");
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
				case 5:
					queryBuf.append(" order by e.episodeDetailsTbl.episodeId "+sortDirection+"");
					break;
				case 6:
					queryBuf.append(" order by e.generatedBy "+sortDirection+"");
					break;	
				case 7:
					queryBuf.append(" order by e.generatedTime "+sortDirection+"");
					break;	
				case 8:
					queryBuf.append(" order by e.empDetailsTblOnBehalfOrderBy.firstName "+sortDirection+"");
					break;	
			}
			String query			=	queryBuf.toString();
			screeningListSize = session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<EpisodeServiceRenderedTbl>) qry.list();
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
	
	
	public EntityWithPageCount searchIpdEmgDac(Date fromDate,Date toDate,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String datFormat) {
		SimpleDateFormat sdf						=	new SimpleDateFormat(datFormat);
		List<EpisodeServiceRenderedTbl> screeningList		= 	null;
		List<EpisodeServiceRenderedTbl> screeningListSize 	= 	null;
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
			StringBuffer queryBuf  		= 	new StringBuffer("select e.patientDetailsTbl.patientId,e.patientDetailsTbl.firstName,e.patientDetailsTbl.lastName,e.serviceAlias,e.patientDetailsTbl.masterGenderTbl.genderDesc,e.patientDetailsTbl.dob,e.episodeDetailsTbl.episodeId,e.generatedBy,e.generatedTime,e.status,e.serviceRenderedId,(select count(p.priority) from EpisodeServiceRenderedTbl p where p.orderId=e.orderId and  p.priority=1),e.empDetailsTblOnBehalfOrderBy.masterTitleTbl.titleDesc,e.empDetailsTblOnBehalfOrderBy.firstName,e.empDetailsTblOnBehalfOrderBy.middleName,e.empDetailsTblOnBehalfOrderBy.lastName, e.priority from EpisodeServiceRenderedTbl e where e.deleteFlag='1' and e.episodeDetailsTbl.episodeType in('ipd','emg','dac')  and e.masterMaterialGroupSpTbl.materialGroupSpId='38' ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and e.generatedDate >= '"+sdf.format(fromDate)+"' and e.generatedDate < '"+sdf.format(tDate)+"'");
			}else{
				queryBuf.append(" and e.generatedDate >='"+util.getCurrentServerDate()+"'");
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and ((UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+searchString+"%')  or (UPPER(e.episodeDetailsTbl.episodeId) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.episodeType) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.status) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.masterGenderTbl.genderDesc) like '%"+searchString+"%') or (UPPER(e.serviceAlias) like '%"+searchString+"%') or (UPPER(e.empDetailsTblOnBehalfOrderBy.firstName) like '%"+searchString+"%') or (UPPER(e.empDetailsTblOnBehalfOrderBy.middleName) like '%"+searchString+"%') or (UPPER(e.empDetailsTblOnBehalfOrderBy.lastName) like '%"+searchString+"%') or (UPPER(e.generatedBy) like '%"+searchString+"%') or (UPPER(e.status) like '%"+searchString+"%'))");
			}
			queryBuf.append(" group by e.patientDetailsTbl.patientId,e.patientDetailsTbl.firstName,e.patientDetailsTbl.lastName,e.serviceAlias,e.patientDetailsTbl.masterGenderTbl.genderDesc,e.patientDetailsTbl.dob,e.episodeDetailsTbl.episodeId,e.generatedBy,e.generatedTime,e.orderId ,e.status,e.serviceRenderedId,e.empDetailsTblOnBehalfOrderBy.masterTitleTbl.titleDesc,e.empDetailsTblOnBehalfOrderBy.firstName,e.empDetailsTblOnBehalfOrderBy.middleName,e.empDetailsTblOnBehalfOrderBy.lastName, e.priority");
			switch(sortColumn) {
			
			case 1:
				queryBuf.append(" order by e.patientDetailsTbl.patientId "+sortDirection+"");
				break;
			case 2:
				queryBuf.append(" order by e.episodeDetailsTbl.episodeId "+sortDirection+"");
				break;
			case 3:
				queryBuf.append(" order by e.patientDetailsTbl.firstName "+sortDirection+"");
				break;	
			case 4:
				queryBuf.append(" order by e.patientDetailsTbl.masterGenderTbl.genderDesc "+sortDirection+"");
				break;
			case 5:
				queryBuf.append(" order by e.patientDetailsTbl.dob "+sortDirection+"");
				break;
			case 6:
				queryBuf.append(" order by e.serviceAlias "+sortDirection+"");
				break;
			case 7:
				queryBuf.append(" order by e.empDetailsTblOnBehalfOrderBy.firstName "+sortDirection+"");
				break;
			case 8:
				queryBuf.append(" order by e.generatedBy "+sortDirection+"");
				break;	
			case 9:
				queryBuf.append(" order by e.generatedTime "+sortDirection+"");
				break;
			case 13:
				queryBuf.append(" order by e.status "+sortDirection+"");
				break;
			}
			String query			=	queryBuf.toString();
			screeningListSize=session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<EpisodeServiceRenderedTbl>) qry.list();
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
	
	/**
	 * @param cwvo
	 * @return list
	 */
	public ArrayList getPateintDetails(CashierWorkListVO cwvo){
		ArrayList list						=	new ArrayList();
		ArrayList epList					=	new ArrayList();
		Session session 		=	HibernateUtil.getSessionFactory().openSession();
		double service=0,minamount=0;
		try{			
			session.beginTransaction();
			String s			=	"from EpisodeServiceRenderedTbl e "+
									"where e.episodeDetailsTbl.status='open' and e.masterMaterialGroupSpTbl.materialGroupSpId='38' ";
			if(cwvo.getFromDate()!=null && !cwvo.getFromDate().equalsIgnoreCase("") && cwvo.getToDate()!=null && !cwvo.getToDate().equals("")){
				s				=	s+" and e.generatedDate between '"+cwvo.getFromDate()+"' and '"+cwvo.getToDate()+"' ";
			}
			s					=	s+" order by e.patientDetailsTbl.patientId";
			
			epList				=	(ArrayList)session.createQuery(s).list();
			Iterator it			=	epList.iterator();
			while(it.hasNext()){
				EpisodeServiceRenderedTbl ep	=	(EpisodeServiceRenderedTbl)it.next();
				CashierWorkListVO ca			=	new CashierWorkListVO();
				ca.setDate(ep.getGeneratedDate().toString());
				ca.setEpisodeID(ep.getEpisodeDetailsTbl().getEpisodeId());
				ca.setPatientID(ep.getPatientDetailsTbl().getPatientId());
				ca.setEpisodeType(ep.getEpisodeDetailsTbl().getEpisodeType());										
				ca.setDepartment(ep.getMasterDepartmentTbl().getDeptId().toString());
				ca.setServiceRenderId(ep.getServiceRenderedId().toString());
				if(ep.getServicePrice()!=null && ep.getQuantity()!=null){
					service=ep.getServicePrice()*ep.getQuantity();
					ca.setServicePrice(service);
				}
				ca.setMinAmount(minamount);						
				ca.setAmountPaid(0);
				list.add(ca);
			}
			
			session.getTransaction().commit();
		}catch(Exception e){
			log.error(e);
			session.getTransaction().rollback();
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
		Session session 		=	HibernateUtil.getSessionFactory().openSession();
		double service=0,minamount=0;
		try{			
			session.beginTransaction();
			String s						="from EpisodeServiceRenderedTbl e where e.patientDetailsTbl.patientId='"+cwvo.getPatientID()+"' and e.episodeDetailsTbl.status='open' and e.confirmedQty>=0 and deleteFlag=1 order by e.confirmedQty desc,e.generatedDate ";
			eList							=	(ArrayList)session.createQuery(s).list();
			Iterator it						=	eList.iterator();
			while(it.hasNext()){
				EpisodeServiceRenderedTbl e	=	(EpisodeServiceRenderedTbl)it.next();
				CashierWorkListVO ca		=	new CashierWorkListVO();
				if(e.getGeneratedDate()!=null){
					ca.setDate(sdf.format(e.getGeneratedDate()));
				}
				ca.setEpisodeID(e.getEpisodeDetailsTbl().getEpisodeId());
				ca.setPatientID(e.getPatientDetailsTbl().getPatientId());
				ca.setEpisodeType(e.getEpisodeDetailsTbl().getEpisodeType());										
				ca.setServiceAvail(e.getServiceAvail().toString());		
				if(e.getMasterDepartmentTbl()!=null){
					ca.setDepartment(e.getMasterDepartmentTbl().getDeptId().toString());
				}
				ca.setServiceRenderId(e.getServiceRenderedId().toString());
				ca.setConfirmedQty(e.getConfirmedQty());
				if(e.getServicePrice()!=null){
					ca.setServicePrice(e.getServicePrice());
					service						=	e.getServicePrice()*e.getQuantity();
					ca.setServicePrice(service);
				}
				ca.setMinAmount(minamount);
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
		Session session 		=	HibernateUtil.getSessionFactory().openSession();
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
		Session session 		=	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			String s						= 	"from EpisodePayerPlanTbl e where e.patientDetailsTbl.patientId='"+patientid+"' and e.episodeDetailsTbl.episodeId='"+episodeid+"'";
			list							=	(ArrayList)session.createQuery(s).list();
			Iterator it 					=	list.iterator();
			while(it.hasNext()){
				EpisodePayerPlanTbl ep		=	(EpisodePayerPlanTbl)it.next();
				CashierWorkListVO cvo		=	new CashierWorkListVO();
				if( cvo!=null && (cvo.getDescription()!=null) && (!cvo.getDescription().equals("")) && (cvo.getDescription().equalsIgnoreCase("self"))||(cvo.getDescription().equalsIgnoreCase("Corperate"))){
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
		Session session 					=	HibernateUtil.getSessionFactory().openSession();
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
		Session session 					=	HibernateUtil.getSessionFactory().openSession();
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
		Session session 					=	HibernateUtil.getSessionFactory().openSession();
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
		Session session 					=	HibernateUtil.getSessionFactory().openSession();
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
		Session session 					=	HibernateUtil.getSessionFactory().openSession();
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
	
	public ArrayList searchPendingRad(String patientID,String episodeID) {
		RadiologyDAO   radioDao                     =	new RadiologyDAO();
		ArrayList<RadiologyPatientAcknowledgementTbl>	sampleList	=	new ArrayList<RadiologyPatientAcknowledgementTbl>();
		ArrayList<EpisodeServiceRenderedTbl>	list		=	new ArrayList<EpisodeServiceRenderedTbl>();
		Session session  		=	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from EpisodeServiceRenderedTbl e where " );
			if(patientID!=null && !patientID.equals("")) {
				queryBuf.append(" e.patientDetailsTbl.patientId='"+patientID+"'  and ");
			}
			if(episodeID!=null && !episodeID.equals("")) {
				queryBuf.append(" e.episodeDetailsTbl.episodeId='"+episodeID+"'  and ");
			}
			queryBuf.append(" e.masterMaterialGroupSpTbl.materialGroupSpId='38' and e.");
			queryBuf.append(" e.serviceRenderedId not in(select rd.episodeServiceRenderedTbl.serviceRenderedId from RadiologyPatientAcknowledgementTbl rd ) ");
			Query query = session.createQuery(queryBuf.toString());
			list = (ArrayList)query.list();
			session.getTransaction().commit();
			RadiologyPatientAcknowledgementTbl radioackVO =	null;
			for(EpisodeServiceRenderedTbl ep :list){
				radioackVO = new RadiologyPatientAcknowledgementTbl();
				radioackVO.setPatientDetailsTbl(ep.getPatientDetailsTbl());
				radioackVO.setEpisodeDetailsTbl(ep.getEpisodeDetailsTbl());
				radioackVO.setEpisodeServiceRenderedTbl(ep);
				radioackVO.setMsMatServiceHeaderSpTbl(ep.getMsMatServiceHeaderSpTbl());
				radioackVO.setMasterRadiologyTestTypeTbl(radioDao.radiologyTestType(ep.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()));
				sampleList.add(radioackVO);
			}
		}catch(Exception e){
			session.getTransaction().rollback();
			util.printStackTraceMessage(e);
			log.error(e);
		}
		finally {
			if(session.isOpen()){session.close();}
		}
		
		return sampleList;
	}
	
}