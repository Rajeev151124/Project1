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
import com.cgsl.neura.bean.EpisodeServiceRenderedTbl;
import com.cgsl.neura.bean.PatientPaymentApportionmentTbl;
import com.cgsl.neura.bean.RefundHeaderTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
@SuppressWarnings({"unchecked","rawtypes","unlikely-arg-type"})
public class CashierWorkListDAO {
	Utility util				=	Utility.getInstance();
	org.apache.log4j.Logger log					=	Logger.getLogger(CashierWorkListDAO.class);	
	public EntityWithPageCount getPateintDetails(Date fromDate,Date toDate, Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count	) {
		Session session	=	null;
	
		//cashierWL start of ramu
		SimpleDateFormat sdf						=	new SimpleDateFormat(util.getDateFormat());
		List<Object[]> screeningList	 	= 	null;
		int size									=	0;
		Date   tDate = null;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}
		try{
			session  			=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer(" select e.patientDetailsTbl.patientId,concat(e.patientDetailsTbl.firstName,concat(' ',e.patientDetailsTbl.lastName))," +
															 " e.generatedDate,e.episodeDetailsTbl.episodeId,e.episodeDetailsTbl.episodeType,e.msMatServiceHeaderSpTbl.materialDesc," +
															 " e.masterMaterialGroupSpTbl.materialGroupSpDesc,(select ep.masterDepartmentTbl.departmentDesc from EpisodeServiceRenderedTbl ep where ep.serviceRenderedId=e.serviceRenderedId),e.servicePrice,e.quantity" +
															 " from EpisodeServiceRenderedTbl e where e.episodeDetailsTbl.status='open' and e.paymentFlag=0 and e.episodeDetailsTbl.episodeType not in('ipd','dac') and" +
															 " e.serviceRenderedId not in(select p.episodeServiceRenderedTbl.serviceRenderedId from PaymentServiceDetailsTbl p)  ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and e.generatedDate >= '"+sdf.format(fromDate)+"' and e.generatedDate < '"+sdf.format(tDate)+"'");
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and  ((UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.episodeId) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.episodeType) like '%"+searchString+"%') or (UPPER(e.msMatServiceHeaderSpTbl.materialDesc) like '%"+searchString+"%') or (UPPER(e.masterMaterialGroupSpTbl.materialGroupSpDesc) like '%"+searchString+"%') or (UPPER(e.masterDepartmentTbl.departmentDesc) like '%"+searchString+"%')) ");
			}
			switch(sortColumn) {
				case 0:
					String sortD=sortDirection.equals("asc") ? "desc" : "asc";
					queryBuf.append(" order by e.generatedDate "+sortD+"");
					break;
				case 1:
					queryBuf.append(" order by e.patientDetailsTbl.firstName "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.episodeDetailsTbl.episodeId "+sortDirection+"");
					break;	
				case 3:
					queryBuf.append(" order by e.episodeDetailsTbl.episodeType "+sortDirection+"");
					break;
				case 4:
					queryBuf.append(" order by e.msMatServiceHeaderSpTbl.materialDesc "+sortDirection+"");
					break;
				case 5:
					queryBuf.append(" order by e.masterMaterialGroupSpTbl.materialGroupSpDesc "+sortDirection+"");
					break;	
				case 6:
					queryBuf.append(" order by e.masterDepartmentTbl.departmentDesc "+sortDirection+"");
					break;	
			}
			StringBuffer queryBuf1  		= 	new StringBuffer("select count(e.serviceRenderedId) from EpisodeServiceRenderedTbl e where e.episodeDetailsTbl.status='open' and e.paymentFlag=0 and e.episodeDetailsTbl.episodeType not in('ipd','dac') and e.serviceRenderedId not in(select p.episodeServiceRenderedTbl.serviceRenderedId from PaymentServiceDetailsTbl p)  ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf1.append(" and e.generatedDate >= '"+sdf.format(fromDate)+"' and e.generatedDate < '"+sdf.format(tDate)+"'");
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(" and  ((UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.episodeId) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.episodeType) like '%"+searchString+"%') or (UPPER(e.msMatServiceHeaderSpTbl.materialDesc) like '%"+searchString+"%') or (UPPER(e.masterMaterialGroupSpTbl.materialGroupSpDesc) like '%"+searchString+"%') or (UPPER(e.masterDepartmentTbl.departmentDesc) like '%"+searchString+"%')) ");
			}
			String query					=	queryBuf.toString();
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			Query qry 						= 	session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList 					= 	(List<Object[]>) qry.list();
			session.getTransaction().commit();
		} catch(Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return new EntityWithPageCount(screeningList,size);
	}
	public ArrayList getServiceRender(CashierWorkListVO cwvo) {
		ArrayList list=new ArrayList();
		ArrayList eList=new ArrayList();
		SimpleDateFormat sdf=new SimpleDateFormat("yyyy-MM-dd");
		Session session = HibernateUtil.getSessionFactory().openSession();
		
		double service=0,minamount=0;
		
		try{			
			session.beginTransaction();			 
			String s="from EpisodeServiceRenderedTbl e where e.patientDetailsTbl.patientId='"+cwvo.getPatientID()+"' and e.episodeDetailsTbl.status='open' and e.confirmedQty>=0 order by e.confirmedQty,e.generatedDate";
			eList=(ArrayList)session.createQuery(s).list();
			session.getTransaction().commit();
		}catch (Exception e) {	
				session.getTransaction().rollback();
				log.error(e);
			}finally {
				if(session.isOpen()){session.close();}
			}
			try {
			Iterator it=eList.iterator();
			while(it.hasNext()){
				EpisodeServiceRenderedTbl e=(EpisodeServiceRenderedTbl)it.next();
				CashierWorkListVO ca=new CashierWorkListVO();
				ca.setDate(sdf.format(e.getGeneratedDate()));
				ca.setEpisodeID(e.getEpisodeDetailsTbl().getEpisodeId());
				ca.setPatientID(e.getPatientDetailsTbl().getPatientId());
				ca.setEpisodeType(e.getEpisodeDetailsTbl().getEpisodeType());										
				ca.setServiceAvail(e.getServiceAvail().toString());		
				ca.setDepartment(e.getMasterDepartmentTbl().getDepartmentDesc());
				ca.setDeptId(e.getMasterDepartmentTbl().getDeptId().toString());
				ca.setServiceRenderId(e.getServiceRenderedId().toString());
				
				ca.setConfirmedQty(e.getConfirmedQty());				
				service=e.getServicePrice()*e.getQuantity();
				ca.setServicePrice(service);				
				ca.setMinAmount(minamount);				
				ca.setAmountPaid(0);
				list.add(ca);
			}			
			
		}catch(Exception e){			
			log.error(e);
		}
		return list;	
	}
	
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
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		
		return d;
	}
	
	
	// this method used in Radiology module
public double getCreditLimt1(String patientid,String episodeid){
		ArrayList list				    =			new ArrayList();
		double d					    =			0;
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();			 
			String hql                  = "from EpisodePayerPlanTbl t where t.patientDetailsTbl.patientId = '"+patientid+"'and t.episodeDetailsTbl.episodeId ='"+episodeid+"'";
			list						= (ArrayList) session.createQuery(hql).list();	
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
	
	// this method used in Radiology module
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
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		
		return d;
	}
	// this method used in Radiology module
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
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		
		return q;
	}
  
  // this method used in Radiology module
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
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		
		return d;
	}
  // this method use in Radiology module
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
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return q;
	}
  // this method used in Radiology module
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
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return d;
	}
}