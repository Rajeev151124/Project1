package com.cgsl.neura.administration;

import java.awt.Color;
import java.io.FileOutputStream;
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

import com.cgsl.neura.bean.BookBedTbl;
import com.cgsl.neura.bean.DiscountServiceDetailsTbl;
import com.cgsl.neura.bean.EpisodeDetailsTbl;
import com.cgsl.neura.bean.EpisodePayerPlanTbl;
import com.cgsl.neura.bean.EpisodeServiceRenderedTbl;
import com.cgsl.neura.bean.FinancialDischargeOutputVO;
import com.cgsl.neura.bean.FinancialDischargeTbl;
import com.cgsl.neura.bean.FinancialDischargeWorkListVO;
import com.cgsl.neura.bean.IpdPackageHdrPatientTbl;
import com.cgsl.neura.bean.MasterMaterialGroupSpTbl;
import com.cgsl.neura.bean.MaterialGroupAmountVO;
import com.cgsl.neura.bean.MsCustomerSpTbl;
import com.cgsl.neura.bean.MsMatServiceHeaderSpTbl;
import com.cgsl.neura.bean.PatientDetailsTbl;
import com.cgsl.neura.bean.PatientPaymentApportionmentTbl;
import com.cgsl.neura.bean.PatientPaymentHeaderTbl;
import com.cgsl.neura.bean.PatientServiceWiseGstTbl;
import com.cgsl.neura.bean.PrintVO;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.lowagie.text.Element;
import com.lowagie.text.Font;
import com.lowagie.text.FontFactory;
import com.lowagie.text.Image;
import com.lowagie.text.PageSize;
import com.lowagie.text.Paragraph;
import com.lowagie.text.Rectangle;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;

@SuppressWarnings({"unchecked","rawtypes","deprecation","unlikely-arg-type"})
public class FinancialDischargeDAO {

	org.apache.log4j.Logger log		=	Logger.getLogger(FinancialDischargeDAO.class);
	Utility util 					= 	Utility.getInstance();
	public ArrayList search(FinancialDischargeOutputVO bean,ArrayList<EpisodeServiceRenderedTbl> ipdPackServiceList) {
		ArrayList list=new ArrayList();
		ArrayList finalList	 =	new ArrayList();
		String patientid	=	"";
		String episodeid	=	"";
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			patientid	=	bean.getPatientID();
			episodeid 	= 	bean.getEpisodeID();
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
						"sum(pp.tpa3Contribution),es.serviceRenderedId from PatientPaymentApportionmentTbl pp ,EpisodeServiceRenderedTbl es where pp.patientDetailsTbl.patientId = '"+patientid+"'  and pp.episodeDetailsTbl.episodeId='"+episodeid+"' and pp.episodeServiceRenderedTbl.serviceRenderedId=es.serviceRenderedId and es.serviceAvail=1 and es.deleteFlag=1 " +
								"group by es.masterMaterialGroupSpTbl.materialGroupSpId,es.servicePrice," +
								"es.quantity," +
								"es.confirmedQty," +
								"es.serviceAvail," +
								"pp.msCustomerSpTblByTpa1PayerPlanId.customerSpCode,es.serviceRenderedId").list();
				ArrayList patientPayAppMain =(ArrayList)util.tableDetails("PatientPaymentApportionmentTbl", "episodeDetailsTbl.episodeId", episodeid.toString());
				ArrayList finalList1 = util.getTableDetailsOrderByFourConditions("EpisodeServiceRenderedTbl", "episodeDetailsTbl.episodeId",episodeid, "msMatServiceHeaderSpTbl.masterMaterialGroupSpTbl.materialGroupSpId", "116", "serviceAvail", "1", "deleteFlag", "1", "serviceRenderedId");				

				Iterator serIt	=	finalList1.iterator();
				double cgst=0.00;
				double sgst=0.00;
				double gst=0.00;
				double cgst1=0.00;
				double sgst1=0.00;
				double gst1=0.00;
				while (serIt.hasNext()){
					
					EpisodeServiceRenderedTbl  type = (EpisodeServiceRenderedTbl) serIt.next();
					PatientServiceWiseGstTbl type1		=	(PatientServiceWiseGstTbl)util.getObject("PatientServiceWiseGstTbl", "episodeServiceRenderedTbl.serviceRenderedId", "", type.getServiceRenderedId(), 0);
					if(patientPayAppMain!=null && !patientPayAppMain.equals("") && patientPayAppMain.size()>0){
						PatientPaymentApportionmentTbl patientPayApp=(PatientPaymentApportionmentTbl)util.getObject("PatientPaymentApportionmentTbl", "episodeServiceRenderedTbl.serviceRenderedId", type.getServiceRenderedId().toString(), 0, 0);
						if(patientPayApp!=null && !patientPayApp.equals("") && patientPayApp.getPatientContribution()<=0.0 && patientPayApp.getTpa1Contribution()>0.00){
							if(type1!=null && type1.getCgstPercentage()>0 && type1.getSgstPercentage()>0 && type.getServicePrice()>4999){
								cgst=cgst+type1.getCgstPercentage();
								sgst=sgst+type1.getSgstPercentage();
								gst=cgst+sgst;
							}
						}else{
							if(type1!=null && type1.getCgstPercentage()>0 && type1.getSgstPercentage()>0 && type.getServicePrice()>4999){
								cgst1=cgst1+type1.getCgstPercentage();
								sgst1=sgst1+type1.getSgstPercentage();
								gst1=cgst1+sgst1;
							}
						}
					}else{
						if(type1!=null && type1.getCgstPercentage()>0 && type1.getSgstPercentage()>0 && type.getServicePrice()>4999){
							cgst1=cgst1+type1.getCgstPercentage();
							sgst1=sgst1+type1.getSgstPercentage();
							gst1=cgst1+sgst1;
						}
					}
				}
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
						PatientServiceWiseGstTbl pswGstTbl			=	(PatientServiceWiseGstTbl)util.getObject("PatientServiceWiseGstTbl", "episodeServiceRenderedTbl.serviceRenderedId", "", Integer.parseInt(obj[11].toString()), 0);
						if(pswGstTbl!=null){
							vo1.setUnitPrice(Double.parseDouble(obj[1].toString())+pswGstTbl.getCgstPercentage()+pswGstTbl.getSgstPercentage());
						}else{
							vo1.setUnitPrice(Double.parseDouble(obj[1].toString()));
						}
						if(obj[5]!=null){
							vo1.setPayerPlanID(obj[5].toString());
						}
						if(pswGstTbl!=null){
							vo1.setNetPrice(Double.parseDouble(obj[8].toString())+pswGstTbl.getCgstPercentage()+pswGstTbl.getSgstPercentage());
						}else{
							vo1.setNetPrice(Double.parseDouble(obj[8].toString()));
						}
						if(obj[6]!=null && Double.parseDouble(obj[6].toString())>0.0){
							if(obj[11]!=null && Double.parseDouble(obj[11].toString())>0.0){
								vo1.setTpaShare(Double.parseDouble(obj[6].toString())+gst);
								if(gst>0.0){
									gst=0.00;
								}
							}else{
								vo1.setTpaShare(Double.parseDouble(obj[6].toString()));
							}
						}
						if(obj[9]!=null){
							vo1.setTpaShare2(Double.parseDouble(obj[9].toString()));
						}
						if(obj[10]!=null){
							vo1.setTpaShare3(Double.parseDouble(obj[10].toString()));
						}
						if(obj[7]!=null && Double.parseDouble(obj[7].toString())>0.0){
							if(pswGstTbl!=null){
								vo1.setPatientContribution(Double.parseDouble(obj[7].toString())+gst1);
								if(gst1>0.0){
									gst1=0.00;
								}
							}else{
								vo1.setPatientContribution(Double.parseDouble(obj[7].toString()));
							}
						}
						vo1.setServiceAvail(Integer.parseInt(obj[4].toString()));
						vo1.setDiscount(discount);
						vo1.setCreditNote(setCreditNote);
						vo1.setPatPaidAmt(patPaidAmt);
						vo1.setSpatPaidAmt(spatPaidAmt);
						list.add(vo1);
					}
				}
			}
			if(epd.getMsCustomerSpTbl().getCustomerSpCode().equalsIgnoreCase("0110000006") || list.size()==0){
				if(ipdPackServiceList!=null && ipdPackServiceList.size()>0){
					for(EpisodeServiceRenderedTbl ep:ipdPackServiceList){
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
					listEpSerRen	=	(ArrayList)session.createQuery("select es.masterMaterialGroupSpTbl.materialGroupSpId,es.servicePrice,sum(es.confirmedQty*es.servicePrice) as netprice,es.msCustomerSpTbl.customerSpCode,es.confirmedQty,sum(es.confirmedQty*es.servicePrice) as tapshare  from EpisodeServiceRenderedTbl es "
							+ "where es.patientDetailsTbl.patientId = '"+patientid+"'  and es.episodeDetailsTbl.episodeId='"+episodeid+"' and es.serviceAvail=1 and es.deleteFlag=1 group by  es.masterMaterialGroupSpTbl.materialGroupSpId,es.servicePrice,es.msCustomerSpTbl.customerSpCode,es.confirmedQty").list();
					
					String episodeServiceId="";
					for (int i = 0; i < listEpSerRen.size(); i++) {
						FinancialDischargeOutputVO vo = new FinancialDischargeOutputVO();
						Object[] ob	=	(Object[] )listEpSerRen.get(i);
						finalList = util.getTableDetailsOrderByFourConditions("EpisodeServiceRenderedTbl", "episodeDetailsTbl.episodeId",episodeid, "masterMaterialGroupSpTbl.materialGroupSpId", ob[0].toString(), "serviceAvail", "1", "deleteFlag", "1", "serviceRenderedId");				
						Iterator serIt	=	finalList.iterator();
						double cgst=0.00;
						double sgst=0.00;
						
						while (serIt.hasNext()){
							EpisodeServiceRenderedTbl  type = (EpisodeServiceRenderedTbl) serIt.next();
							
							PatientServiceWiseGstTbl type1		=	(PatientServiceWiseGstTbl)util.getObject("PatientServiceWiseGstTbl", "episodeServiceRenderedTbl.serviceRenderedId", "", type.getServiceRenderedId(), 0);
							if(type1!=null && type1.getCgstPercentage()>0 && !episodeServiceId.contains(type1.getEpisodeServiceRenderedTbl().getServiceRenderedId().toString())){
								cgst=cgst+type1.getCgstPercentage();
								sgst=sgst+type1.getSgstPercentage();
								episodeServiceId=episodeServiceId+","+type.getServiceRenderedId().toString();
							}
						}
						vo.setPatientID(patientid);
						vo.setEpisodeID(episodeid);
						vo.setSNo(i);
						if(ob[0]!=null){
							vo.setServiceID(Integer.parseInt(ob[0].toString()));
						}else{
							vo.setServiceID(0);
						}
						if(ob[1]!=null){
							if(cgst>0){
								vo.setUnitPrice(Double.parseDouble(ob[1].toString())+cgst+sgst);
							}else{
								vo.setUnitPrice(Double.parseDouble(ob[1].toString()));
							}
						}
						if(ob[2]!=null){
							if(cgst>0){
								vo.setNetPrice(Double.parseDouble(ob[2].toString())+cgst+sgst);
							}else{
								vo.setNetPrice(Double.parseDouble(ob[2].toString()));
							}
 						}else{
 							vo.setNetPrice(0.00);
 						}
						if(ob[3]!=null){
							vo.setPayerPlanID(ob[3].toString());//msCustomerSpTbl.customerSpCode
 						}
 						if(ob[5]!=null && Double.parseDouble(ob[5].toString())>0.0){
 							if(cgst>0){
								vo.setPatientContribution(Double.parseDouble(ob[5].toString())+cgst+sgst);
 							}else{
 								vo.setPatientContribution(Double.parseDouble(ob[5].toString()));
 							}
						}else{
								vo.setPatientContribution(0.00);
						}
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
			e.printStackTrace();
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
				queryBuf.append(" ((UPPER(md.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(md.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(md.patientDetailsTbl.lastName) like '%"+searchString+"%')  or (UPPER(md.episodeDetailsTbl.episodeId) like '%"+searchString+"%') or (UPPER(md.episodeDetailsTbl.episodeType) like '%"+searchString+"%') or (UPPER(bb.masterBedTbl.nursingCategoryTbl.masterNursingStationTbl.nursingStationDesc) like '%"+searchString+"%') or (UPPER(bb.masterRateTypeTbl.rateTypeDesc) like '%"+searchString+"%') or (UPPER(bb.masterBedTbl.bedCode) like '%"+searchString+"%') or (UPPER(md.status) like '%"+searchString+"%') or (UPPER(ep.msCustomerSpTbl.name1) like '%"+searchString+"%') or (UPPER(md.generatedBy) like '%"+searchString+"%'))");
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
				queryBuf1.append(" ((UPPER(md.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(md.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(md.patientDetailsTbl.lastName) like '%"+searchString+"%')  or (UPPER(md.episodeDetailsTbl.episodeId) like '%"+searchString+"%') or (UPPER(md.episodeDetailsTbl.episodeType) like '%"+searchString+"%') or (UPPER(bb.masterBedTbl.nursingCategoryTbl.masterNursingStationTbl.nursingStationDesc) like '%"+searchString+"%') or (UPPER(bb.masterRateTypeTbl.rateTypeDesc) like '%"+searchString+"%') or (UPPER(bb.masterBedTbl.bedCode) like '%"+searchString+"%') or (UPPER(md.status) like '%"+searchString+"%') or (UPPER(ep.msCustomerSpTbl.name1) like '%"+searchString+"%') or (UPPER(md.generatedBy) like '%"+searchString+"%'))");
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
	
	/**
	 * @param bean
	 * @return full pay
	 */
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
	
	//added method for billGeneration
	public String insertBill(PatientPaymentHeaderTbl pbean,UserProfilesTbl user,String payerType){
		String invoice 			= 	"";
		String id				= 	"";
		String paid				=	"";
		Session session 							= 	HibernateUtil.getSessionFactory().openSession();
		try{
			
			session.beginTransaction();
			
			int year 									= 	Calendar.getInstance().get(Calendar.YEAR);
			if(!payerType.equalsIgnoreCase("CASH")){
				id 										= 	util.getCurrentRunningNumberAndUpdateWithYear(1041,year,user.getMasterServiceEntityTbl().getServiceEntityId(),"");
				paid									=	util.getCurrentRunningNumberAndUpdateWithYear(2460,year,user.getMasterServiceEntityTbl().getServiceEntityId(),"");
					pbean.setBillNo(id);
					if(paid!=null && paid!=null){
						pbean.setPbillNo(paid);
					}
					util.save(pbean);
					session.createQuery("update PaymentDetailsTbl pp set pp.patientPaymentHeaderTbl.billNo='"+id+"',pp.invoiceNo='"+paid+"' where pp.patientDetailsTbl.patientId='"+pbean.getPatientDetailsTbl().getPatientId()+"' and episodeDetailsTbl.episodeId='"+pbean.getEpisodeDetailsTbl().getEpisodeId()+"'").executeUpdate();
				invoice = id;
			}else{
				id = util.getCurrentRunningNumberAndUpdateWithYear(1042,year,user.getMasterServiceEntityTbl().getServiceEntityId(),"");
				if(id!= null && !id.equals("")){
					pbean.setBillNo(id);
					util.save(pbean);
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
	
	
	//added method addAdministrativeCharges
	public String addAdministrationCharges(String patientId,String episodeId,HttpServletRequest request){
		String str 			= "";
		String query 		= "";
		Double price 		= 0.00;
		Double admCharge 	= 0.00;
		String orderId= "";
		Session session 					=	HibernateUtil.getSessionFactory().openSession();
		HttpSession httpSession			=	request.getSession(false);
		try{
			session.beginTransaction();
			query = "select sum(ee.servicePrice * ee.quantity) from EpisodeServiceRenderedTbl ee where ee.patientDetailsTbl.patientId='"+patientId+"' and ee.episodeDetailsTbl.episodeId='"+episodeId+"' and ee.masterMaterialGroupSpTbl.materialGroupSpId in ('166') and ee.deleteFlag=1 and capture_from not in ('OT Scheduling') ";
			price = (Double)session.createQuery(query).uniqueResult();
			
			if(price > 0.00){
				
			admCharge = (price * 5)/100; 
			//customer sp code : cash or insurance
			//get patient and episodeId
			PatientDetailsTbl	pat		=	new PatientDetailsTbl();
			EpisodeDetailsTbl	epi		=	new EpisodeDetailsTbl();
			MsCustomerSpTbl cust = new MsCustomerSpTbl();
			pat							=	(PatientDetailsTbl)getPatientDetails("PatientDetailsTbl", "patientId", patientId);
			epi							=	(EpisodeDetailsTbl)getPatientDetails("EpisodeDetailsTbl", "episodeId", episodeId);
			cust						=	(MsCustomerSpTbl)getPatientDetails("MsCustomerSpTbl", "episodeDetailsTbl.episodeId", episodeId);
			int year 				= 	Calendar.getInstance().get(Calendar.YEAR);
			UserProfilesTbl user	=	(UserProfilesTbl)httpSession.getAttribute("LoginDetails");
			
			EpisodeServiceRenderedTbl ep = new EpisodeServiceRenderedTbl();
			ep.setPatientDetailsTbl(pat);
			ep.setEpisodeDetailsTbl(epi);
			if(!epi.getEpisodeType().equals("emg")){
			orderId 			= 	util.getCurrentRunningOrderNumberAndUpdate(2248,year,user.getMasterServiceEntityTbl().getServiceEntityId(),"");
			}
			ep.setOrderId(orderId);
			ep.setServicePrice(admCharge);
			ep.setServiceAvail((byte)1);
			ep.setQuantity(1);
			ep.setGeneratedBy(epi.getGeneratedBy());
			ep.setGeneratedDate(epi.getGeneratedDate());
			ep.setGeneratedTime(epi.getGeneratedTime());
			ep.setProcessId(episodeId);
			ep.setCaptureFrom("ADMINISTRATION CHARGES");
			ep.setConfirmedQty(1);
			ep.setDeleteFlag((byte)1);
			ep.setDiscountFlag((byte)0);
			ep.setPaymentFlag((byte)1);
			ep.setServiceAlias("ADMINISTRATION CHARGES");
			ep.setMsCustomerSpTbl(cust);
			ep.setAuthorizeFlag((byte)0);
			ep.setRefundFlag((byte)0);
			
			MsMatServiceHeaderSpTbl service	= 	new MsMatServiceHeaderSpTbl();
			service.setMaterialServiceSpId("IP0126");
			ep.setMsMatServiceHeaderSpTbl(service);
			
			MasterMaterialGroupSpTbl msm 	= 	new MasterMaterialGroupSpTbl();
			msm.setMaterialGroupSpId(Long.parseLong("218"));
			ep.setMasterMaterialGroupSpTbl(msm);
			
			util.save(ep);
			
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
		return str;
	}
	
	//added
	public Object getPatientDetails(String tblName,String columnName,String id) {		
		Object obj          		=   null;
		Session session 			= 	null;
		try {
			session  				=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			StringBuffer queryBuf  	= 	new StringBuffer(" from "+tblName+" c");
			if(columnName!=null && !columnName.equals("") && id != null &&  !id.equals("")){
				queryBuf.append(" where c."+columnName+"='"+id+"'");
			}
			String hqlQuery 		= 	queryBuf.toString();
			obj 					= 	session.createQuery(hqlQuery).uniqueResult();			
			session.getTransaction().commit();
		}catch(Exception e){
			e.printStackTrace();//added
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally{
			 if(session.isOpen()){session.close();}
		}
		return obj;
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
	
	public ArrayList materialGroupAmount(String patientId,String episodeId,ArrayList<EpisodeServiceRenderedTbl> serList) {
		MaterialGroupAmountVO amountVO	=	null;
		ArrayList	list				=	new	ArrayList();
		Session session 				= 	null;		
		try {	
			if(serList!=null && serList.size()>0){
				ArrayList<PrintVO>	voList	=	util.getTotalIpdPackageGroupWise(serList);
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
	
	public ArrayList getPatientAndPayerAmount(String patientId, String episodeId){
		ArrayList list = null;
		Session session 		=	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			list = (ArrayList)session.createQuery("select sum(patientContribution),sum(tpa1Contribution + tpa2Contribution + tpa3Contribution) from PatientPaymentApportionmentTbl where patientDetailsTbl.patientId ='"+patientId+"' and episodeDetailsTbl.episodeId='"+episodeId+"'").list();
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
			session.save(bean);
			session.getTransaction().commit();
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
	// Added by raunak for financial discharge bill
	public String getFinDischrgeBill(String patientId,String episodeId,HttpServletRequest request)throws Exception {
		String	patientName	                    =  "";
  		String  wardType                        =  "";
  		String dispDate                         =  "";
   		String admDate                          =  "";
   		String bedName                          =  "";
   		String  referrelSource 					=  "";
		String  refSourceName					=  "";
  		SimpleDateFormat     sdf                =  new SimpleDateFormat("dd-MM-yyyy");
  		long serverTime 		=	System.currentTimeMillis(); // Get current server time.
		java.util.Date resultdate 	=	new java.util.Date(serverTime);
		try{
  			PatientDetailsTbl pat=(PatientDetailsTbl)util.getObject("PatientDetailsTbl","patientId", patientId,0,0);
  			EpisodeDetailsTbl epi=(EpisodeDetailsTbl)util.getObject("EpisodeDetailsTbl","episodeId", episodeId,0,0);
  			BookBedTbl      bed=(BookBedTbl)util.getObjectWithTwoConditions("BookBedTbl", "episodeDetailsTbl.episodeId", episodeId, "", "");
  			String payerType = util.getPatientPayerType(patientId, episodeId);
  			if(pat!=null ){
  				 patientName =  util.getPatientFullName(pat);	
  	    	 }
  			if(epi.getGeneratedTime()!=null){
				admDate = sdf.format(epi.getGeneratedTime());
			}
  			if(bed!=null && bed.getMasterBedTbl()!=null && bed.getMasterBedTbl().getNursingCategoryTbl()!=null && bed.getMasterBedTbl().getNursingCategoryTbl().getMasterNursingStationTbl()!=null && bed.getMasterBedTbl().getNursingCategoryTbl().getMasterNursingStationTbl().getNursingStationDesc()!=null){
  				wardType = bed.getMasterBedTbl().getNursingCategoryTbl().getMasterNursingStationTbl().getNursingStationDesc();
  			}
  			if(bed!=null && bed.getMasterBedTbl().getBedName()!=null){
  				 bedName = bed.getMasterBedTbl().getBedName();			
  			}
  			if(bed.getEpisodeDetailsTbl().getMasterReferralSourceTbl() != null && bed.getEpisodeDetailsTbl().getMasterReferralSourceTbl().getReferralSourceDesc() != null) {
				referrelSource		= bed.getEpisodeDetailsTbl().getMasterReferralSourceTbl().getReferralSourceDesc();
			}
  			if(bed.getEpisodeDetailsTbl().getRefDoctor()!=null && !bed.getEpisodeDetailsTbl().getRefDoctor().equals("")) {
				refSourceName		= bed.getEpisodeDetailsTbl().getRefDoctor();
			}
  			
  			dispDate = sdf.format(resultdate);
  			//pdf code
  			 com.lowagie.text.Document document 		=	 new com.lowagie.text.Document(PageSize.A4, 50, 50, 30, 30);
  			 String str 				=	 request.getRealPath("/");
  			 str 					=	 str+"/Prints/FinDischargeBill"+patientId+".pdf";
  			 PdfWriter.getInstance(document,new FileOutputStream(str));
  			 document.open();
  			
 			document.add(new Paragraph("\n"));
 			// logo and address by Rahiman 
			 float[] widthsH={1f};
       	        PdfPTable tableH = new PdfPTable(widthsH);
       	        tableH.getDefaultCell().setBorder(Rectangle.BOX);
       	        tableH.setWidthPercentage(105);
       	    	Image qrimgH;
       			qrimgH = Image.getInstance(request.getRealPath("/")+"/images/Print_logos/logoAndAddress.png");
       			qrimgH.scaleToFit(520, 720);
       			qrimgH.setAbsolutePosition(10, 500); 
       			qrimgH.setLeft(0f);
       			qrimgH.setAlignment(Image.ALIGN_LEFT);
       			PdfPCell n11HHImg = new PdfPCell();
       	    	n11HHImg.setBorder(PdfPCell.NO_BORDER);
       	    	n11HHImg.setFixedHeight(85f);
       	    	n11HHImg.addElement(qrimgH);
       	    	tableH.addCell(n11HHImg);
 			
 			Paragraph pa = new Paragraph(util.getHospitalFullName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,16,Font.BOLD,Color.BLACK));
 			pa.setAlignment(Element.ALIGN_CENTER);
 			
 			
 			
 			Paragraph pa11 = new Paragraph(util.getStreetAddress(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
 			pa11.setAlignment(Element.ALIGN_CENTER);
 			
 			Paragraph pa12 = new Paragraph(util.getMainAddress(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
 			pa12.setAlignment(Element.ALIGN_CENTER);
 			
 			PdfPCell n1M1 	= 	new PdfPCell();
 			n1M1.setBorder(PdfPCell.NO_BORDER);
 			n1M1.addElement(pa);	
 			n1M1.addElement(pa11);	
 			n1M1.addElement(pa12);
 			//tableH.addCell(n1M1);
 			PdfPCell n11HHImg1 = new PdfPCell();
 	    	n11HHImg1.setBorder(PdfPCell.NO_BORDER);
 			tableH.addCell(n11HHImg1);
 		    document.add(tableH);
 		    document.add(new Paragraph("\n"));
  			 String header="PATIENT DISCHARGE SLIP";
  			 Paragraph pForm			=	new Paragraph(header ,FontFactory.getFont(FontFactory.TIMES_ROMAN,14,Font.BOLD,Color.BLACK));
  			 pForm.setAlignment(Paragraph.ALIGN_CENTER);
  			 document.add(pForm);
  			 document.add(new Paragraph("\n"));
  			 
  			 float[] widths={0.25f,0.35f,0.20f,0.35f};
  			 PdfPTable table = new PdfPTable(widths);
  			 table.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
  			 table.setWidthPercentage(100);
  			
  			 PdfPCell a1 =	new PdfPCell(new  Paragraph("Patient Name :",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
  			 PdfPCell a2 =	new PdfPCell(new  Paragraph(""+patientName,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
  			 PdfPCell a3 =	new PdfPCell(new  Paragraph("DOA/Time :",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
  			 PdfPCell a4 =	new PdfPCell(new  Paragraph(""+admDate,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
  			
  			
  			 a1.disableBorderSide(Rectangle.BOX);
  			 a2.disableBorderSide(Rectangle.BOX);
  			 a3.disableBorderSide(Rectangle.BOX);
  			 a4.disableBorderSide(Rectangle.BOX);
  			 table.addCell(a1);
  			 table.addCell(a2);
  			 table.addCell(a3);
  			 table.addCell(a4);
  			 PdfPCell b1 =	new PdfPCell(new Paragraph("IP No :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
  			 PdfPCell b2 =	new PdfPCell(new Paragraph(""+episodeId,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
  			 PdfPCell b3 =	new PdfPCell(new  Paragraph("DOD/Time :",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
  			 PdfPCell b4 =	new PdfPCell(new  Paragraph(""+dispDate,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
  			 b1.disableBorderSide(Rectangle.BOX);
  			 b2.disableBorderSide(Rectangle.BOX);
  			 b3.disableBorderSide(Rectangle.BOX);
  			 b4.disableBorderSide(Rectangle.BOX);
  			 table.addCell(b1);
  			 table.addCell(b2);
  			 table.addCell(b3);
  			 table.addCell(b4);
  			 
  			 PdfPCell c1 =	new PdfPCell(new Paragraph("MR No:" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
  			 PdfPCell c2 =	new PdfPCell(new Paragraph(""+patientId,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
  			 PdfPCell c3 =	new PdfPCell(new  Paragraph("Ward Type :",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
  			 PdfPCell c4 =	new PdfPCell(new Paragraph(""+wardType,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
  			
  			 c1.disableBorderSide(Rectangle.BOX);
  			 c2.disableBorderSide(Rectangle.BOX);
  			 c3.disableBorderSide(Rectangle.BOX);
  			 c4.disableBorderSide(Rectangle.BOX);
  			 table.addCell(c1);
  			 table.addCell(c2);
  			 table.addCell(c3);
  			 table.addCell(c4);
  			 PdfPCell  d1 =	new PdfPCell(new  Paragraph("Category :",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
 			 PdfPCell d2 =	new PdfPCell(new Paragraph(""+payerType,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
 			 PdfPCell d3 =	new PdfPCell(new  Paragraph("Room/Bed:",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
  			 PdfPCell d4 =	new PdfPCell(new  Paragraph(""+bedName,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
 			 d1.disableBorderSide(Rectangle.BOX);
 			 d2.disableBorderSide(Rectangle.BOX);
 			 d3.disableBorderSide(Rectangle.BOX);
 			 d4.disableBorderSide(Rectangle.BOX);
 			 table.addCell(d1);
 			 table.addCell(d2);
 			 table.addCell(d3);
 			 table.addCell(d4);
 			 
 			 document.add(new Paragraph("\n"));
 			 document.add(new Paragraph("\n"));
 			 PdfPCell e1 =	new PdfPCell(new Paragraph("Bill Status" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
 			 PdfPCell e2 =	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
 			 PdfPCell e3 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
 			 PdfPCell e4 =	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
 			
 			 e1.disableBorderSide(Rectangle.BOX);
 			 e2.disableBorderSide(Rectangle.BOX);
 			 e3.disableBorderSide(Rectangle.BOX);
 			 e4.disableBorderSide(Rectangle.BOX);
 			 table.addCell(e1);
 			 table.addCell(e2);
 			 table.addCell(e3);
 			 table.addCell(e4);
 			 PdfPCell f1 =	new PdfPCell(new Paragraph("Remarks" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
 			 PdfPCell f2 =	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
 			 PdfPCell f3 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
 			 PdfPCell f4 =	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
 			
 			 f1.disableBorderSide(Rectangle.BOX);
 			 f2.disableBorderSide(Rectangle.BOX);
 			 f3.disableBorderSide(Rectangle.BOX);
 			 f4.disableBorderSide(Rectangle.BOX);
 			 table.addCell(f1);
 			 table.addCell(f2);
 			 table.addCell(f3);
 			 table.addCell(f4);
 			
 			 document.add(new Paragraph("\n"));
 			 PdfPCell g1 =	new PdfPCell(new Paragraph("Ward Secretary" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
 			 PdfPCell g2 =	new PdfPCell(new Paragraph("Nurse Incharge",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
 			 PdfPCell g3 =	new PdfPCell(new  Paragraph("Security",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
 			 PdfPCell g4 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
 			 g1.disableBorderSide(Rectangle.BOX);
 			 g2.disableBorderSide(Rectangle.BOX);
 			 g3.disableBorderSide(Rectangle.BOX);
 			 g4.disableBorderSide(Rectangle.BOX);
 			 table.addCell(g1);
 			 table.addCell(g2);
 			 table.addCell(g3);
 			 table.addCell(g4);
 			 
 			if(referrelSource!=null&&!referrelSource.equals("")){
				PdfPCell  p29 =	new PdfPCell(new  Paragraph("Referral Source :",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
				PdfPCell  p30 =	new PdfPCell(new  Paragraph(""+referrelSource,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
				p29.disableBorderSide(Rectangle.BOX);
				p30.disableBorderSide(Rectangle.BOX);
				table.addCell(p29);
				table.addCell(p30);
				PdfPCell  p31 =	new PdfPCell(new Paragraph("Ref Source Name:",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
				PdfPCell  p32 =	new PdfPCell(new Paragraph(""+refSourceName,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
				p31.disableBorderSide(Rectangle.BOX);
				p32.disableBorderSide(Rectangle.BOX);
				table.addCell(p31);
				table.addCell(p32);
			}
			
  		     document.add(table);
  			 document.close(); 
  		
	  	  }catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
	  	  }
		  return patientId;	
		}
	public ArrayList<IpdPackageHdrPatientTbl> getIpdPackageHdrList(String episodeId) {
		Session session = HibernateUtil.getSessionFactory().openSession();
		ArrayList<IpdPackageHdrPatientTbl>	list = null;
		try {
			session.beginTransaction();
			list =	(ArrayList<IpdPackageHdrPatientTbl>)session.createQuery("from IpdPackageHdrPatientTbl where episodeDetailsTbl.episodeId='"+episodeId+"' and cancelPackageFlag=0 ").list();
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
		return list;
	}
}	
