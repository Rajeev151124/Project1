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
import com.cgsl.neura.bean.DiscountServiceDetailsTbl;
import com.cgsl.neura.bean.EpisodeDetailsTbl;
import com.cgsl.neura.bean.EpisodePayerPlanTbl;
import com.cgsl.neura.bean.EpisodeServiceRenderedTbl;
import com.cgsl.neura.bean.FinancialDischargeOutputVO;
import com.cgsl.neura.bean.FinancialDischargeTbl;
import com.cgsl.neura.bean.FinancialDischargeWorkListVO;
import com.cgsl.neura.bean.MasterPaymentModeTbl;
import com.cgsl.neura.bean.MaterialGroupAmountVO;
import com.cgsl.neura.bean.MultiModePaymentDetailsTbl;
import com.cgsl.neura.bean.PatientDetailsTbl;
import com.cgsl.neura.bean.PatientPaymentApportionmentTbl;
import com.cgsl.neura.bean.PatientPaymentHeaderTbl;
import com.cgsl.neura.bean.PaymentDetailsTbl;
import com.cgsl.neura.bean.PrintVO;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;

@SuppressWarnings({"rawtypes","unchecked","unlikely-arg-type"})
public class RtFinancialDischargeDAO {

	org.apache.log4j.Logger log		=	Logger.getLogger(RtFinancialDischargeDAO.class);
	Utility util 					= 	Utility.getInstance();
	public ArrayList search(FinancialDischargeOutputVO bean,ArrayList<EpisodeServiceRenderedTbl> rtdPackServiceList) {
		ArrayList list=new ArrayList();
		String patientid	=	"";
		String episodeid	=	"";
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			patientid	=	bean.getPatientID();
			episodeid 	= bean.getEpisodeID();
			episodeid	=	util.getEpisodeId(bean.getPatientID(),bean.getEpisodeID());
		} catch (Exception e) {			
			log.error(e);
		}try {	
			session.beginTransaction();
			double patPaidAmt 	= 	0;
			String spatPaidAmt 	= 	""; 
			Double	patPaidAmt1	=	(Double)session.createQuery("select sum(totalAmount) from PaymentDetailsTbl p  where p.patientDetailsTbl.patientId ='"+patientid+"'  and p.episodeDetailsTbl.episodeId='"+episodeid+"'").uniqueResult();
			if(patPaidAmt1!=null){
				patPaidAmt	=	patPaidAmt1.doubleValue();
				spatPaidAmt = 	patPaidAmt1.doubleValue()+"";
			}
			double discount	= 0;
			Double	discount1	=	(Double)session.createQuery("select sum(d.totalDiscountAmount) from DiscountHeaderTbl d  where d.patientDetailsTbl.patientId = '"+patientid+"'  and d.episodeDetailsTbl.episodeId='"+episodeid+"'").uniqueResult();
			if(discount1!=null){
				discount	=	discount1.doubleValue();
			}
			double setCreditNote = 0;
			Double	returnsAmt1	=	(Double)session.createQuery("select creditNoteAmount from CreditNoteTbl t where t.patientDetailsTbl.patientId ='"+patientid+"'  and t.episodeDetailsTbl.episodeId='"+episodeid+"'").uniqueResult();
			if(returnsAmt1!=null){
				setCreditNote	=	returnsAmt1.doubleValue();
			}
			ArrayList	listEpSerRen	=	new ArrayList();
			EpisodePayerPlanTbl epd=	(EpisodePayerPlanTbl)session.createQuery("from EpisodePayerPlanTbl e where e.patientDetailsTbl.patientId='"+patientid+"' and e.episodeDetailsTbl.episodeId='"+episodeid+"' and activePayer=1").uniqueResult();
			
			if(!epd.getMsCustomerSpTbl().getCustomerSpCode().equalsIgnoreCase("0110000006")){
				ArrayList list3	=	new ArrayList();
				list3	=	(ArrayList)session.createQuery("select es.masterMaterialGroupSpTbl.materialGroupSpId," +
						"es.servicePrice," +
						"es.quantity," +
						"es.confirmedQty," +
						"es.serviceAvail," +
						"pp.msCustomerSpTblByTpa1PayerPlanId.customerSpCode," +
						"sum(pp.tpa1Contribution),sum(pp.patientContribution)," +
						"sum(es.confirmedQty*es.servicePrice)," +
						"sum(pp.tpa2Contribution)," +
						"sum(pp.tpa3Contribution) from PatientPaymentApportionmentTbl pp ,EpisodeServiceRenderedTbl es where pp.patientDetailsTbl.patientId = '"+patientid+"'  and pp.episodeDetailsTbl.episodeId='"+episodeid+"' and pp.episodeServiceRenderedTbl.serviceRenderedId=es.serviceRenderedId and es.serviceAvail=1 and es.deleteFlag=1 " +
								"group by es.masterMaterialGroupSpTbl.materialGroupSpId,es.servicePrice," +
								"es.quantity," +
								"es.confirmedQty," +
								"es.serviceAvail," +
								"pp.msCustomerSpTblByTpa1PayerPlanId.customerSpCode").list();
				if(list3!=null && list3.size()>0){
					for (int k = 0; k < list3.size(); k++) {
						FinancialDischargeOutputVO vo1 = new FinancialDischargeOutputVO();
						Object[] obj	=	(Object[])list3.get(k);
						vo1.setPatientID(patientid);
						vo1.setEpisodeID(episodeid);
						if(obj[0]!=null){
							vo1.setServiceID(Integer.parseInt(obj[0].toString()));
						}else{
							vo1.setServiceID(0);
						}
						vo1.setUnitPrice(Double.parseDouble(obj[1].toString()));
						if(obj[5]!=null){
							vo1.setPayerPlanID(obj[5].toString());
						}
						vo1.setNetPrice(Double.parseDouble(obj[8].toString()));
						if(obj[6]!=null){
							vo1.setTpaShare(Double.parseDouble(obj[6].toString()));
						}
						if(obj[9]!=null){
							vo1.setTpaShare2(Double.parseDouble(obj[9].toString()));
						}
						if(obj[10]!=null){
							vo1.setTpaShare3(Double.parseDouble(obj[10].toString()));
						}
						vo1.setPatientContribution(Double.parseDouble(obj[7].toString()));
						vo1.setServiceAvail(Integer.parseInt(obj[4].toString()));
						vo1.setDiscount(discount);
						vo1.setCreditNote(setCreditNote);
						vo1.setPatPaidAmt(patPaidAmt);
						vo1.setSpatPaidAmt(spatPaidAmt);
						list.add(vo1);
					}
				}
			}
			//(if patient is self) or (patient is not self and apportionment not done)
			if(epd.getMsCustomerSpTbl().getCustomerSpCode().equalsIgnoreCase("0110000006") || list.size()==0){
				if(rtdPackServiceList!=null && rtdPackServiceList.size()>0){
					for(EpisodeServiceRenderedTbl ep:rtdPackServiceList){
						FinancialDischargeOutputVO vo = new FinancialDischargeOutputVO();
						if(ep.getPatientDetailsTbl()!=null){
							vo.setPatientID(ep.getPatientDetailsTbl().getPatientId());
						}
						if(ep.getEpisodeDetailsTbl()!=null){
							vo.setEpisodeID(ep.getEpisodeDetailsTbl().getEpisodeId());
						}
						if(ep.getMsCustomerSpTbl()!=null){
							vo.setPayerPlanID(ep.getMsCustomerSpTbl().getCustomerSpCode());
						}
						vo.setNetPrice(ep.getServicePrice()*ep.getConfirmedQty());
						vo.setPatientContribution(ep.getServicePrice()*ep.getConfirmedQty());
						vo.setDiscount(discount);
						vo.setCreditNote(setCreditNote);
						vo.setPatPaidAmt(patPaidAmt);
						vo.setSpatPaidAmt(spatPaidAmt);
						list.add(vo);
					}
				}else{
					listEpSerRen	=	(ArrayList)session.createQuery("select es.masterMaterialGroupSpTbl.materialGroupSpId,es.servicePrice,sum(es.confirmedQty*es.servicePrice) as netprice,es.msCustomerSpTbl.customerSpCode,es.confirmedQty,sum(es.confirmedQty*es.servicePrice) as tapshare from EpisodeServiceRenderedTbl es where es.patientDetailsTbl.patientId = '"+patientid+"'  and es.episodeDetailsTbl.episodeId='"+episodeid+"' and es.serviceAvail=1 and es.deleteFlag=1 group by  es.masterMaterialGroupSpTbl.materialGroupSpId,es.servicePrice,es.msCustomerSpTbl.customerSpCode,es.confirmedQty").list();
					for (int i = 0; i < listEpSerRen.size(); i++) {
						FinancialDischargeOutputVO vo = new FinancialDischargeOutputVO();
						Object[] ob	=	(Object[] )listEpSerRen.get(i);
						vo.setPatientID(patientid);
						vo.setEpisodeID(episodeid);
						vo.setSNo(i);
						if(ob[0]!=null){
							vo.setServiceID(Integer.parseInt(ob[0].toString()));
						}else{
							vo.setServiceID(0);
						}
						vo.setUnitPrice(Double.parseDouble(ob[1].toString()));
						vo.setPayerPlanID(ob[3].toString());//msCustomerSpTbl.customerSpCode
						vo.setNetPrice(Double.parseDouble(ob[2].toString()));
						vo.setPatientContribution(Double.parseDouble(ob[5].toString()));
						vo.setDiscount(discount);
						vo.setCreditNote(setCreditNote);
						vo.setPatPaidAmt(patPaidAmt);
						vo.setSpatPaidAmt(spatPaidAmt);
						list.add(vo);	
					}
				}
			}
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
	public int closeEpisode(String patientID,String episodeID) {
		int i = 0;
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			String hql="Update EpisodeDetailsTbl e set e.status='close' where e.patientDetailsTbl.patientId = '"+patientID+"'  and e.episodeId='"+episodeID+"'";
			i	=	(Integer)session.createQuery(hql).executeUpdate();
			session.getTransaction().commit();
		}catch (Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return i;
	}
	/**
	 * @param bedID
	 * @return i
	 */
	public int updateBedStatus(int bedID) {
		int i = 0;
		Session session = HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			i =	(int)session.createQuery("update MasterBedTbl  b set b.currentStatus='FD' where b.bedId="+bedID+"").executeUpdate();
			session.getTransaction().commit();
		} 
		catch (Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return i;
	}
	// Financial Discharge WorkList
	
	/**
	 * Search Financial Discharge WorkList Details
	 * @param bean
	 * @return
	 */
	public EntityWithPageCount searchFinancialDischargeWorkList(Date fromDate,Date toDate, Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		SimpleDateFormat sdf						=	new SimpleDateFormat(util.getDateFormat());
		List screeningList	 	= 	null;
		ArrayList finalList		=	null;
		int	size				=	0;
		boolean firstClause 	= 	true;
		boolean firstClause1 	= 	true;
		Date   tDate = null;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}
		Session session 		= 	HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("select md.patientDetailsTbl.patientId,md.patientDetailsTbl.firstName," +
								"md.patientDetailsTbl.lastName,md.episodeDetailsTbl.episodeType,md.episodeDetailsTbl.episodeId," +
								"bb.masterBedTbl.nursingCategoryTbl.masterNursingStationTbl.nursingStationDesc," +
								"bb.masterRateTypeTbl.rateTypeDesc as room,bb.masterBedTbl.bedName,md.dischargeDate,md.status,md.episodeDetailsTbl.generatedTime," +
								"md.statusUpdatedBy,ep.msCustomerSpTbl.name1,md.dischargeId" +
								" from MedicalDischargeDetailsTbl md,BookBedTbl bb,EpisodePayerPlanTbl ep ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(firstClause ? " where " : " and ");
				//queryBuf.append(" ("+util.getDateFunction()+" (md.generatedDate) between '"+sdf.format(fromDate)+"' and '"+sdf.format(toDate)+"' )");
				queryBuf.append(" md.generatedDate >= '"+sdf.format(fromDate)+"' and md.generatedDate < '"+sdf.format(tDate)+"'");
			    firstClause 		= 	false;
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" ((UPPER(md.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(md.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(md.patientDetailsTbl.lastName) like '%"+searchString+"%')  or (UPPER(md.episodeDetailsTbl.episodeId) like '%"+searchString+"%') or (UPPER(md.episodeDetailsTbl.episodeType) like '%"+searchString+"%') or (UPPER(bb.masterBedTbl.nursingCategoryTbl.masterNursingStationTbl.nursingStationDesc) like '%"+searchString+"%') or (UPPER(bb.masterRateTypeTbl.rateTypeDesc) like '%"+searchString+"%') or (UPPER(bb.masterBedTbl.bedCode) like '%"+searchString+"%') or (UPPER(md.episodeDetailsTbl.generatedTime) like '%"+searchString+"%') or (UPPER(md.status) like '%"+searchString+"%') or (UPPER(ep.msCustomerSpTbl.name1) like '%"+searchString+"%') or (UPPER(md.generatedBy) like '%"+searchString+"%') or (UPPER(md.dischargeDate) like '%"+searchString+"%'))");
				firstClause 		= 	false;
			}
			queryBuf.append(firstClause ? " where " : " and ");
			queryBuf.append(" md.episodeDetailsTbl.episodeId=bb.episodeDetailsTbl.episodeId and md.episodeDetailsTbl.episodeId=ep.episodeDetailsTbl.episodeId and ep.activePayer='1' and md.episodeDetailsTbl.status='open' and md.episodeDetailsTbl.episodeType in ('emg','dac','ipd') and md.cancelFlag=0 ");
			switch(sortColumn) {
				case 0:
					String sortD=sortDirection.equals("asc") ? "desc" : "asc";
					queryBuf.append(" order by md.dischargeId "+sortD+"");
					break;
				case 1:
					queryBuf.append(" order by md.patientDetailsTbl.patientId "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by md.episodeDetailsTbl.episodeId "+sortDirection+"");
					break;	
				case 3:
					queryBuf.append(" order by md.episodeDetailsTbl.episodeType "+sortDirection+"");
					break;		
				case 4:
					queryBuf.append(" order by md.patientDetailsTbl.firstName "+sortDirection+"");
					break;
				case 5:
					queryBuf.append(" order by md.episodeDetailsTbl.generatedTime "+sortDirection+"");
					break;	
				case 6:
					queryBuf.append(" order by md.dischargeDate "+sortDirection+"");
					break;		
				case 7:
					queryBuf.append(" order by bb.masterBedTbl.nursingCategoryTbl.masterNursingStationTbl.nursingStationDesc "+sortDirection+"");
					break;
				case 8:
					queryBuf.append(" order by ep.msCustomerSpTbl.name1 "+sortDirection+"");
					break;	
				case 9:
					queryBuf.append(" order by md.statusUpdatedBy "+sortDirection+"");
					break;
				case 11:
					queryBuf.append(" order by md.status "+sortDirection+"");
					break;	
			}
			StringBuffer queryBuf1  		= 	new StringBuffer("select count(md.dischargeId) from MedicalDischargeDetailsTbl md,BookBedTbl bb,EpisodePayerPlanTbl ep ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf1.append(firstClause1 ? " where " : " and ");
				queryBuf1.append(" md.generatedDate >= '"+sdf.format(fromDate)+"' and md.generatedDate < '"+sdf.format(tDate)+"'");
			    firstClause1 		= 	false;
			}
			
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(firstClause1 ? " where " : " and ");
				queryBuf1.append(" ((UPPER(md.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(md.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(md.patientDetailsTbl.lastName) like '%"+searchString+"%')  or (UPPER(md.episodeDetailsTbl.episodeId) like '%"+searchString+"%') or (UPPER(md.episodeDetailsTbl.episodeType) like '%"+searchString+"%') or (UPPER(bb.masterBedTbl.nursingCategoryTbl.masterNursingStationTbl.nursingStationDesc) like '%"+searchString+"%') or (UPPER(bb.masterRateTypeTbl.rateTypeDesc) like '%"+searchString+"%') or (UPPER(bb.masterBedTbl.bedCode) like '%"+searchString+"%') or (UPPER(md.episodeDetailsTbl.generatedTime) like '%"+searchString+"%') or (UPPER(md.status) like '%"+searchString+"%') or (UPPER(ep.msCustomerSpTbl.name1) like '%"+searchString+"%') or (UPPER(md.generatedBy) like '%"+searchString+"%') or (UPPER(md.dischargeDate) like '%"+searchString+"%'))");
				firstClause1 		= 	false;
			}
			queryBuf1.append(firstClause1 ? " where " : " and ");
			queryBuf1.append(" md.episodeDetailsTbl.episodeId=bb.episodeDetailsTbl.episodeId and md.episodeDetailsTbl.episodeId=ep.episodeDetailsTbl.episodeId and ep.activePayer='1' and md.episodeDetailsTbl.status='open' and md.episodeDetailsTbl.episodeType in ('emg','dac','ipd') and md.cancelFlag=0 ");
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			String query					=	queryBuf.toString();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<EpisodeServiceRenderedTbl>) qry.list();
			Iterator it						=	screeningList.iterator();
			finalList						=	new ArrayList();
			FinancialDischargeWorkListVO vo = null;
			while(it.hasNext()){
				Object[] obj				=	(Object[])it.next();
				vo = new FinancialDischargeWorkListVO();
				if(obj[0]!=null){
					vo.setPatientId(obj[0].toString());
				}else{
					vo.setPatientId("");
				}
				String patName="";
				if(obj[1]!=null){
					patName =	obj[1].toString();
				}else{
					patName =	"";
				}
				if(obj[2]!=null){
					patName = patName+" "+obj[2].toString();
				}
				vo.setPatientName(patName);
				if(obj[3]!=null){
					vo.setEpisodeType(obj[3].toString());
				}else{
					vo.setEpisodeType("");
				}
				if(obj[4]!=null){
					vo.setEpisodeId(obj[4].toString());
				}else{
					vo.setEpisodeId("");
				}
				if(obj[5]!=null){
					vo.setNursingStation(obj[5].toString());
				}else{
					vo.setNursingStation("");
				}
				if(obj[6]!=null){
					vo.setRateType(obj[6].toString());
				}else{
					vo.setRateType("");
				}
				if(obj[7]!=null){
					vo.setBedNumber(obj[7].toString());
				}else{
					vo.setBedNumber("");
				}
				if(obj[8]!=null){
					vo.setDischargeDate((Date)obj[8]);
				}
				if(obj[9]!=null){
					vo.setStatus(obj[9].toString());
				}
				if(obj[10]!=null){
					vo.setAdmissionDate((Date)obj[10]);
				}
				if(obj[11]!=null){
					vo.setGeneratedBy(obj[11].toString());
				}
				if(obj[12]!=null){
					vo.setPayerName(obj[12].toString());
				}
				if(obj[13]!=null){
					vo.setMedicalDischargeId(obj[13].toString());
				}
				finalList.add(vo);
			}
			
			session.getTransaction().commit();
		}catch(Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return new EntityWithPageCount(finalList, size);		
	}
	
	/**
	 * Search Financial Discharge WorkList Details
	 * @param bean
	 * @return
	 */
	public EntityWithPageCount searchFinancialDischargeWorkListForCashier(Date fromDate,Date toDate, Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		SimpleDateFormat sdf						=	new SimpleDateFormat(util.getDateFormat());
		List screeningList	 	= 	null;
		ArrayList finalList		=	null;
		int	size				=	0;
		boolean firstClause 	= 	true;
		boolean firstClause1 	= 	true;
		Date   tDate = null;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}
		Session session 		= 	HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("select md.patientDetailsTbl.patientId,md.patientDetailsTbl.firstName," +
								"md.patientDetailsTbl.lastName,md.episodeDetailsTbl.episodeType,md.episodeDetailsTbl.episodeId," +
								"bb.masterBedTbl.nursingCategoryTbl.masterNursingStationTbl.nursingStationDesc," +
								"bb.masterRateTypeTbl.rateTypeDesc as room,bb.masterBedTbl.bedName,md.dischargeDate,md.status,md.episodeDetailsTbl.generatedTime," +
								"md.statusUpdatedBy,ep.msCustomerSpTbl.name1,md.dischargeId" +
								" from MedicalDischargeDetailsTbl md,BookBedTbl bb,EpisodePayerPlanTbl ep ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" md.generatedDate >= '"+sdf.format(fromDate)+"' and md.generatedDate < '"+sdf.format(tDate)+"'");
			    firstClause 		= 	false;
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" ((UPPER(md.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(md.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(md.patientDetailsTbl.lastName) like '%"+searchString+"%')  or (UPPER(md.episodeDetailsTbl.episodeId) like '%"+searchString+"%') or (UPPER(md.episodeDetailsTbl.episodeType) like '%"+searchString+"%') or (UPPER(bb.masterBedTbl.nursingCategoryTbl.masterNursingStationTbl.nursingStationDesc) like '%"+searchString+"%') or (UPPER(bb.masterRateTypeTbl.rateTypeDesc) like '%"+searchString+"%') or (UPPER(bb.masterBedTbl.bedCode) like '%"+searchString+"%') or (UPPER(md.episodeDetailsTbl.generatedTime) like '%"+searchString+"%') or (UPPER(md.status) like '%"+searchString+"%') or (UPPER(ep.msCustomerSpTbl.name1) like '%"+searchString+"%') or (UPPER(md.generatedBy) like '%"+searchString+"%') or (UPPER(md.dischargeDate) like '%"+searchString+"%'))");
				firstClause 		= 	false;
			}
			queryBuf.append(firstClause ? " where " : " and ");
			queryBuf.append(" md.episodeDetailsTbl.episodeId=bb.episodeDetailsTbl.episodeId and md.episodeDetailsTbl.episodeId=ep.episodeDetailsTbl.episodeId and ep.activePayer='1' and md.episodeDetailsTbl.status='open' and md.episodeDetailsTbl.episodeType in ('emg','dac','ipd') and md.cancelFlag=0 and md.status='Sent to Cashier Work List' ");
			switch(sortColumn) {
				case 0:
					String sortD=sortDirection.equals("asc") ? "desc" : "asc";
					queryBuf.append(" order by md.dischargeId "+sortD+"");
					break;
				case 1:
					queryBuf.append(" order by md.patientDetailsTbl.patientId "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by md.episodeDetailsTbl.episodeId "+sortDirection+"");
					break;	
				case 3:
					queryBuf.append(" order by md.episodeDetailsTbl.episodeType "+sortDirection+"");
					break;		
				case 4:
					queryBuf.append(" order by md.patientDetailsTbl.firstName "+sortDirection+"");
					break;
				case 5:
					queryBuf.append(" order by md.episodeDetailsTbl.generatedTime "+sortDirection+"");
					break;	
				case 6:
					queryBuf.append(" order by md.dischargeDate "+sortDirection+"");
					break;		
				case 7:
					queryBuf.append(" order by bb.masterBedTbl.nursingCategoryTbl.masterNursingStationTbl.nursingStationDesc "+sortDirection+"");
					break;
				case 8:
					queryBuf.append(" order by ep.msCustomerSpTbl.name1 "+sortDirection+"");
					break;	
				case 9:
					queryBuf.append(" order by md.statusUpdatedBy "+sortDirection+"");
					break;
				case 11:
					queryBuf.append(" order by md.status "+sortDirection+"");
					break;	
			}
			StringBuffer queryBuf1  		= 	new StringBuffer("select count(md.dischargeId) from MedicalDischargeDetailsTbl md,BookBedTbl bb,EpisodePayerPlanTbl ep ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf1.append(firstClause1 ? " where " : " and ");
				queryBuf1.append(" md.generatedDate >= '"+sdf.format(fromDate)+"' and md.generatedDate < '"+sdf.format(tDate)+"'");
			    firstClause1 		= 	false;
			}
			
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(firstClause1 ? " where " : " and ");
				queryBuf1.append(" ((UPPER(md.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(md.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(md.patientDetailsTbl.lastName) like '%"+searchString+"%')  or (UPPER(md.episodeDetailsTbl.episodeId) like '%"+searchString+"%') or (UPPER(md.episodeDetailsTbl.episodeType) like '%"+searchString+"%') or (UPPER(bb.masterBedTbl.nursingCategoryTbl.masterNursingStationTbl.nursingStationDesc) like '%"+searchString+"%') or (UPPER(bb.masterRateTypeTbl.rateTypeDesc) like '%"+searchString+"%') or (UPPER(bb.masterBedTbl.bedCode) like '%"+searchString+"%') or (UPPER(md.episodeDetailsTbl.generatedTime) like '%"+searchString+"%') or (UPPER(md.status) like '%"+searchString+"%') or (UPPER(ep.msCustomerSpTbl.name1) like '%"+searchString+"%') or (UPPER(md.generatedBy) like '%"+searchString+"%') or (UPPER(md.dischargeDate) like '%"+searchString+"%'))");
				firstClause1 		= 	false;
			}
			queryBuf1.append(firstClause1 ? " where " : " and ");
			queryBuf1.append(" md.episodeDetailsTbl.episodeId=bb.episodeDetailsTbl.episodeId and md.episodeDetailsTbl.episodeId=ep.episodeDetailsTbl.episodeId and ep.activePayer='1' and md.episodeDetailsTbl.status='open' and md.episodeDetailsTbl.episodeType in ('emg','dac','ipd') and md.cancelFlag=0 and md.status='Sent to Cashier Work List'");
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			String query					=	queryBuf.toString();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<EpisodeServiceRenderedTbl>) qry.list();
			Iterator it						=	screeningList.iterator();
			finalList						=	new ArrayList();
			FinancialDischargeWorkListVO vo = null;
			while(it.hasNext()){
				Object[] obj				=	(Object[])it.next();
				vo = new FinancialDischargeWorkListVO();
				if(obj[0]!=null){
					vo.setPatientId(obj[0].toString());
				}else{
					vo.setPatientId("");
				}
				String patName="";
				if(obj[1]!=null){
					patName =	obj[1].toString();
				}else{
					patName =	"";
				}
				if(obj[2]!=null){
					patName = patName+" "+obj[2].toString();
				}
				vo.setPatientName(patName);
				if(obj[3]!=null){
					vo.setEpisodeType(obj[3].toString());
				}else{
					vo.setEpisodeType("");
				}
				if(obj[4]!=null){
					vo.setEpisodeId(obj[4].toString());
				}else{
					vo.setEpisodeId("");
				}
				if(obj[5]!=null){
					vo.setNursingStation(obj[5].toString());
				}else{
					vo.setNursingStation("");
				}
				if(obj[6]!=null){
					vo.setRateType(obj[6].toString());
				}else{
					vo.setRateType("");
				}
				if(obj[7]!=null){
					vo.setBedNumber(obj[7].toString());
				}else{
					vo.setBedNumber("");
				}
				if(obj[8]!=null){
					vo.setDischargeDate((Date)obj[8]);
				}
				if(obj[9]!=null){
					vo.setStatus(obj[9].toString());
				}
				if(obj[10]!=null){
					vo.setAdmissionDate((Date)obj[10]);
				}
				if(obj[11]!=null){
					vo.setGeneratedBy(obj[11].toString());
				}
				if(obj[12]!=null){
					vo.setPayerName(obj[12].toString());
				}
				if(obj[13]!=null){
					vo.setMedicalDischargeId(obj[13].toString());
				}
				finalList.add(vo);
			}
			
			session.getTransaction().commit();
		}catch(Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return new EntityWithPageCount(finalList, size);		
	}
	
	public String getFinancialDischargedPatientId(String patID,String epiId) {
		Session session 		= 	null;
		String patid			=	"";
		try {
			session  						=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			patid							=	(String)session.createQuery("select f.patientDetailsTbl.patientId from FinancialDischargeTbl f where f.patientDetailsTbl.patientId = '"+patID+"' and f.episodeDetailsTbl.episodeId='"+epiId+"' and f.isFinancialDischarge=1").uniqueResult();	
			session.getTransaction().commit();
		}catch (Exception e) {	
			session.getTransaction().rollback();
			log.error(e);
	    }finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return patid; 
	}
	
	public ArrayList materialGroupAmount(String patientId,String episodeId,ArrayList<EpisodeServiceRenderedTbl> serList) {
		MaterialGroupAmountVO amountVO	=	null;
		ArrayList	list				=	new	ArrayList();
		Session session 				= 	null;		
		try {	
			if(serList!=null && serList.size()>0){
				ArrayList<PrintVO>	voList	=	util.getTotalRtdPackageGroupWise(serList);
				
				for(PrintVO	vo:voList){
					amountVO			=	new MaterialGroupAmountVO();
					amountVO.setTotalAmount(vo.getAmount());
					amountVO.setMaterialGroupSpId(vo.getServiceGroupId());
					amountVO.setMaterialGroupSpDesc(vo.getServiceGroupName());
					list.add(amountVO);
				}			
			}else{
				session 			=	HibernateUtil.getSessionFactory().openSession();
				session.beginTransaction();
				Iterator it			=	session.createQuery("select sum(e.confirmedQty*e.servicePrice),e.masterMaterialGroupSpTbl.materialGroupSpId,m.materialGroupSpDesc from EpisodeServiceRenderedTbl e,MasterMaterialGroupSpTbl m where e.masterMaterialGroupSpTbl.materialGroupSpId=m.materialGroupSpId and e.patientDetailsTbl.patientId ='"+patientId+"'and e.episodeDetailsTbl.episodeId ='"+episodeId+"' and e.deleteFlag=1 and (e.paymentFlag=0 or e.authorizeFlag=1) group by e.patientDetailsTbl.patientId,e.episodeDetailsTbl.episodeId,e.masterMaterialGroupSpTbl.materialGroupSpId,m.materialGroupSpDesc").iterate();
				while(it.hasNext()){
					amountVO			=	new MaterialGroupAmountVO();
					Object[] bean		=	(Object[])it.next();
					amountVO.setTotalAmount(Double.parseDouble(String.valueOf(bean[0])));
					amountVO.setMaterialGroupSpId((String.valueOf(bean[1])));
					amountVO.setMaterialGroupSpDesc(String.valueOf(bean[2]));
					list.add(amountVO);
				}
				session.getTransaction().commit();
			}
		}catch (Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session!=null && session.isOpen()){
				session.close();
			}
		}	
		return list;
	}
	
	public ArrayList<EpisodeServiceRenderedTbl> selectFromDbForEpisodeRender(String patid, String epiid,ArrayList<EpisodeServiceRenderedTbl> serList) {
		ArrayList<EpisodeServiceRenderedTbl> serviceRenderedList 		= 	new ArrayList<EpisodeServiceRenderedTbl>();
		Session session 				=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			if(serList!=null && serList.size()>0){
				for(EpisodeServiceRenderedTbl ep:serList){
					Double disAmtByService		=	0.0;	
					if(ep.getDiscountHeaderTbl()!=null){
						disAmtByService		=	(Double)session.createQuery("select d.discountAmount  from DiscountServiceDetailsTbl d where d.episodeServiceRenderedTbl.serviceRenderedId='"+ep.getServiceRenderedId()+"'").uniqueResult();
						if(disAmtByService!=null){
							ep.setDisByService(disAmtByService);
						}else{
							ep.setDisByService(0.00);
						}
					}else{
						ep.setDisByService(0.00);
					}
					serviceRenderedList.add(ep);
				}
			}else{
				List<EpisodeServiceRenderedTbl> list		=	session.createQuery("from EpisodeServiceRenderedTbl e where e.episodeDetailsTbl.patientDetailsTbl.patientId='"+patid+"' "+"and e.deleteFlag='1' and e.serviceAvail=1 and e.episodeDetailsTbl.episodeId='"+epiid+"'").list();
				for(EpisodeServiceRenderedTbl ep:list){
					Double disAmtByService		=	0.0;	
					if(ep.getDiscountHeaderTbl()!=null){
						disAmtByService		=	(Double)session.createQuery("select d.discountAmount from DiscountServiceDetailsTbl d where d.episodeServiceRenderedTbl.serviceRenderedId='"+ep.getServiceRenderedId()+"'").uniqueResult();
						if(disAmtByService!=null){
							ep.setDisByService(disAmtByService);
						}else{
							ep.setDisByService(0.00);
						}
					}else{
						ep.setDisByService(0.00);
					}
					serviceRenderedList.add(ep);
				}
			}
			session.getTransaction().commit();
		}catch (Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return serviceRenderedList;
	}
	
	public Integer getPatientCategory(String patientId) {		
		Session session 		= 	null;
		Integer id         		=   0;
		try {
			session  			=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			id					=	(Integer)session.createQuery("select p.masterPatientcategoryTbl.patientCategoryId from PatientDetailsTbl p where p.patientId='"+patientId+"'").uniqueResult();	
			session.getTransaction().commit();
		}catch (Exception e) {	
			session.getTransaction().rollback();
			log.error(e);
	    }finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return id;
	}
	
	public ArrayList getTPAWiseAmount(FinancialDischargeOutputVO bean) {
		ArrayList finalList	 	=	new ArrayList();
		double totalPatientAmt	=	0;
		double totalPayerAmt	=	0;
		double discount 		= 	0;
		String patientid		=	"";
		String episodeid		=	"";
		Session session 		=	HibernateUtil.getSessionFactory().openSession();
		try {
			patientid	=	bean.getPatientID();
			episodeid	=	bean.getEpisodeID();
		}catch (Exception e) {				
			   log.error(e);
		}
		try {
			session.beginTransaction();			
			Double	discount1	=	(Double)session.createQuery("select sum(d.totalDiscountAmount) from DiscountHeaderTbl d  where d.patientDetailsTbl.patientId = '"+patientid+"'  and d.episodeDetailsTbl.episodeId='"+episodeid+"'").uniqueResult();
			if(discount1!=null){
				discount	=	discount1.doubleValue();
			}
			Object[] obj=(Object[])session.createQuery("select sum(patientContribution),sum(tpa1Contribution),sum(tpa2Contribution),sum(tpa3Contribution) from PatientPaymentApportionmentTbl where patientDetailsTbl.patientId ='"+patientid+"'  and episodeDetailsTbl.episodeId='"+episodeid+"'").uniqueResult();
			if(obj!=null){
				if(obj[0]!=null){
					totalPatientAmt	=	Double.parseDouble(obj[0].toString());
				}
				if(obj[1]!=null){
					totalPayerAmt	=	Double.parseDouble(obj[1].toString());
				}
			}
			List<PatientPaymentApportionmentTbl> appList=session.createQuery("from PatientPaymentApportionmentTbl where patientDetailsTbl.patientId ='"+patientid+"'  and episodeDetailsTbl.episodeId='"+episodeid+"'").list();
			for(PatientPaymentApportionmentTbl pay:appList){
				DiscountServiceDetailsTbl disc=(DiscountServiceDetailsTbl)session.createQuery("from DiscountServiceDetailsTbl d where d.episodeServiceRenderedTbl.serviceRenderedId="+pay.getEpisodeServiceRenderedTbl().getServiceRenderedId()+"").uniqueResult();
				if(disc!=null){
					pay.setDiscountAmount(disc.getDiscountAmount());
				}else{
					pay.setDiscountAmount(0.00);
				}
				pay.setTotalDiscountAmount(discount);
				pay.setTotalPatientAmount(totalPatientAmt);
				pay.setTotalPayerAmount(totalPayerAmt);
				finalList.add(pay);
			}
			//PaymentInvoiceVO
			session.getTransaction().commit();
		} catch (Exception e) {
			session.getTransaction().rollback();
		    log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return finalList;
	}
	
	
	

	public Double getDiscountByService(Integer id){
		Double disAmtByService	=	0.00;
		Session session 				=	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			disAmtByService		=	(Double)session.createQuery("select d.discountAmount from DiscountServiceDetailsTbl d where d.episodeServiceRenderedTbl.serviceRenderedId='"+id+"'").uniqueResult();
			if(disAmtByService ==null){
				disAmtByService	=	0.00;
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
		return disAmtByService;
	}
	
	public void updateStatus(String id,String value,String genBy){
		Session session 				=	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			session.createQuery("update MedicalDischargeDetailsTbl set status='"+value+"',statusUpdatedBy='"+genBy+"' where dischargeId='"+id+"'").executeUpdate();
			session.getTransaction().commit();
		}catch(Exception e){
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
	}
	
	/** Govind
     * @param saving object into table .
     * @return boolean.
     */
	public boolean save(Object bean) {
		boolean flag 					= 	false;
		Session session 	 		= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			//session.flush();
			session.save(bean);
			session.getTransaction().commit();
			//session.flush();
			flag 						= 	true;
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
            session.getTransaction().rollback();			
		}
		finally{
			 if(session.isOpen()){session.close();}
		}
		return flag;
	}
	public int checkfullpayment(FinancialDischargeTbl bean){
		int fullpay=0;
		ArrayList list									=	new ArrayList();
		Session session 							= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction(); 			
			list										=	(ArrayList)session.createQuery("select p.episodeDetailsTbl.episodeId from PatientPaymentHeaderTbl p where p.patientDetailsTbl.patientId='"+bean.getPatientDetailsTbl().getPatientId()+"' and p.episodeDetailsTbl.episodeId='"+bean.getEpisodeDetailsTbl().getEpisodeId()+"'").list();
			if(list!=null && list.size()>0){
				fullpay									=	list.size();
			}
			session.getTransaction().commit();
		} catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){
				session.close();
			}
		}
		return fullpay;
	} 
	public String insertBill(PatientPaymentHeaderTbl pbean,UserProfilesTbl user,String payerType){
		String invoice 			= 	"";
		String id				= 	"";
		String paid				=	"";
		Session session 							= 	HibernateUtil.getSessionFactory().openSession();
		try{
			long serverTime 					=	System.currentTimeMillis(); // Get current server time.
			java.util.Date resultdate 			=	new java.util.Date(serverTime);
			session.beginTransaction();
			Calendar cal = Calendar.getInstance();
		 	cal.getTime();
			String genBy				=	user.getUserName()+"-";
			if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMasterTitleTbl()!=null){
				genBy				=	genBy+user.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
			}
			if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getFirstName()!=null){
				genBy				=	genBy+" "+user.getEmpDetailsTbl().getFirstName();
			}
			if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMiddleName()!=null){
				genBy				=	genBy+" "+user.getEmpDetailsTbl().getMiddleName();
			}
			if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getLastName()!=null){
				genBy				=	genBy+" "+user.getEmpDetailsTbl().getLastName();
			}
			
			int year 									= 	Calendar.getInstance().get(Calendar.YEAR);
			if(!payerType.equalsIgnoreCase("CASH")){
				id 										= 	util.getCurrentRunningNumberAndUpdateWithYear(2444,year,user.getMasterServiceEntityTbl().getServiceEntityId(),"");
				 paid								=	util.getCurrentRunningNumberAndUpdateWithYear(2461,year,user.getMasterServiceEntityTbl().getServiceEntityId(),"");
				if(id!= null && !id.equals("")){
					pbean.setBillNo(id);
					if(paid!=null && paid!=null){
						pbean.setPbillNo(paid);
					}
					util.save(pbean);
					if(!paid.equals("") && paid!= null){
						updateInvoiceNo(pbean.getPatientDetailsTbl().getPatientId(), pbean.getEpisodeDetailsTbl().getEpisodeId(),paid);
					}
					session.createQuery("update PaymentDetailsTbl pp set pp.patientPaymentHeaderTbl.billNo='"+id+"' where pp.patientDetailsTbl.patientId='"+pbean.getPatientDetailsTbl().getPatientId()+"' and episodeDetailsTbl.episodeId='"+pbean.getEpisodeDetailsTbl().getEpisodeId()+"'").executeUpdate();
				}
				invoice = id;
			}else{
					id 										= 	util.getCurrentRunningNumberAndUpdateWithYear(2435,year,user.getMasterServiceEntityTbl().getServiceEntityId(),"");
					if(id!= null && !id.equals("")){
					pbean.setBillNo(id);
					boolean flag=util.save(pbean);
					if(flag){
						String RTRC 							=	util.getCurrentRunningNumberAndUpdateWithYear(2433,year,user.getMasterServiceEntityTbl().getServiceEntityId(),"");
						PaymentDetailsTbl pdbean	   = new PaymentDetailsTbl();
						PatientDetailsTbl pat						=	new PatientDetailsTbl();
						EpisodeDetailsTbl epd						=	new EpisodeDetailsTbl();
						pat.setPatientId(pbean.getPatientDetailsTbl().getPatientId());
						epd.setEpisodeId(pbean.getEpisodeDetailsTbl().getEpisodeId());
						pdbean.setPatientDetailsTbl(pat);
						pdbean.setEpisodeDetailsTbl(epd);
						pdbean.setTotalAmount(0.0);
						pdbean.setPaymentType("RTRC");
						pdbean.setFullPayment((byte)1);
						pdbean.setGeneratedBy(genBy);
						pdbean.setGeneratedDate(resultdate);
						pdbean.setGeneratedTime(cal.getTime());
						PatientPaymentHeaderTbl ppbean = new PatientPaymentHeaderTbl();
						ppbean.setBillNo(id);
						pdbean.setPatientPaymentHeaderTbl(ppbean);
						pdbean.setReceiptId(RTRC);
						util.save(pdbean);
						MultiModePaymentDetailsTbl multiModePay		=	new MultiModePaymentDetailsTbl();
						MasterPaymentModeTbl		payMode			=	new  MasterPaymentModeTbl();
						payMode.setPaymentModeId(1001);
						multiModePay.setMasterPaymentModeTbl(payMode);
						multiModePay.setAmount(0.0);
						multiModePay.setGeneratedBy(genBy);
						multiModePay.setGeneratedDate(cal.getTime());
						multiModePay.setPaymentDetailsTbl(pdbean);
						util.save(multiModePay);
					}
					
					if(!id.equals("") && id!= null){
						updateInvoiceNo(pbean.getPatientDetailsTbl().getPatientId(), pbean.getEpisodeDetailsTbl().getEpisodeId(),paid);
					}
					session.createQuery("update PaymentDetailsTbl pp set pp.patientPaymentHeaderTbl.billNo='"+id+"' where pp.patientDetailsTbl.patientId='"+pbean.getPatientDetailsTbl().getPatientId()+"' and episodeDetailsTbl.episodeId='"+pbean.getEpisodeDetailsTbl().getEpisodeId()+"'").executeUpdate();
				}
				invoice = id;
			}
			
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return invoice;
	}
	public boolean updateInvoiceNo(String patientId, String episodeId, String billNo){
		boolean status = false;
		int count = 0;
		Session session 					=	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			String query = "update PaymentDetailsTbl pp set pp.invoiceNo='"+billNo+"' where pp.patientDetailsTbl.patientId='"+patientId+"' and pp.episodeDetailsTbl.episodeId='"+episodeId+"'";
			count = session.createQuery(query).executeUpdate();
			if(count>0){
				status = true;
			}
			session.getTransaction().commit();
		}catch(Exception e){
			status=false;
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		
		return status;
		
	}
	
}