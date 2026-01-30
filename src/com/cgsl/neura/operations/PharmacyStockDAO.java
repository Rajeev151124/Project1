package com.cgsl.neura.operations;

import java.awt.Color;
import java.io.FileOutputStream;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Random;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import org.apache.commons.codec.binary.Base64;
import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.BookBedTbl;
import com.cgsl.neura.bean.DrugsReturnVO;
import com.cgsl.neura.bean.DrugsVo;
import com.cgsl.neura.bean.EpisodeDetailsTbl;
import com.cgsl.neura.bean.EpisodePayerPlanTbl;
import com.cgsl.neura.bean.EpisodeServiceRenderedTbl;
import com.cgsl.neura.bean.InventoryBatchTbl;
import com.cgsl.neura.bean.MasterDepartmentTbl;
import com.cgsl.neura.bean.MasterLocationTbl;
import com.cgsl.neura.bean.MasterMaterialGroupSpTbl;
import com.cgsl.neura.bean.MasterStoreTbl;
import com.cgsl.neura.bean.MsMatServiceHeaderSpTbl;
import com.cgsl.neura.bean.MultiModePaymentDetailsTbl;
import com.cgsl.neura.bean.PatientClinicalRecordTbl;
import com.cgsl.neura.bean.PatientDetailsTbl;
import com.cgsl.neura.bean.PatientPrescribeDrugsTbl;
import com.cgsl.neura.bean.PaymentDetailsTbl;
import com.cgsl.neura.bean.PharStockIssueHeaderTbl;
import com.cgsl.neura.bean.PharmacyStockIssueHeaderTbl;
import com.cgsl.neura.bean.PharmacyStockIssueItemTbl;
import com.cgsl.neura.bean.RetServiceDrugsItemTbl;
import com.cgsl.neura.bean.ReturnedServiceDrugsHeaderTbl;
import com.cgsl.neura.bean.ReturnedServiceDrugsItemTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.dao.UtilityDAO;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonIOException;
import com.lowagie.text.Element;
import com.lowagie.text.Font;
import com.lowagie.text.FontFactory;
import com.lowagie.text.Image;
import com.lowagie.text.PageSize;
import com.lowagie.text.Paragraph;
import com.lowagie.text.Rectangle;
import com.lowagie.text.Table;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;

@SuppressWarnings({"unchecked","rawtypes","deprecation","unlikely-arg-type"})
public class PharmacyStockDAO {
	
	org.apache.log4j.Logger log		=	Logger.getLogger(PharmacyStockDAO.class);
	SimpleDateFormat sdf			=	new SimpleDateFormat("dd/MM/yyyy");
	SimpleDateFormat sdfDB			=	new SimpleDateFormat("yyyy-MM-dd");
	SimpleDateFormat stfDB			=	new SimpleDateFormat("HH:mm:ss");
	SimpleDateFormat stf			=	new SimpleDateFormat("HH:mm:ss");
	SimpleDateFormat sdf1	=	new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
	Utility util					=	 Utility.getInstance();
	
	/**
	 * getting Patient Details 
	 * @param patId
	 * @return
	 */	
	public PharmacyStockIssueItemTbl getPatientDetails(String patId) {
		PharmacyStockIssueItemTbl bean				=  	new PharmacyStockIssueItemTbl();
		PharStockIssueHeaderTbl	pshBean				=	new PharStockIssueHeaderTbl();
		PatientClinicalRecordTbl cr = 	new PatientClinicalRecordTbl();
		Session session			=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			Query objqry 			= 	session.createQuery("from PatientClinicalRecordTbl where patientDetailsTbl.patientId='"+patId+"'");
			Iterator it				=	objqry.iterate();
			if(!it.hasNext()) {
				bean 				=	null;
			}
			while(it.hasNext()) {
				cr					=	(PatientClinicalRecordTbl)it.next();
				pshBean.setPatientDetailsTbl(cr.getPatientDetailsTbl());
				pshBean.setEpisodeDetailsTbl(cr.getEpisodeDetailsTbl());
				pshBean.setPatientClinicalRecordTbl(cr);
				pshBean.setCustomerType("opd");
				bean.setPharStockIssueHeaderTbl(pshBean);
			}
			session.getTransaction().commit();
		} catch (Exception e) {	
			session.getTransaction().rollback();
			util.printStackTraceMessage(e);
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return bean;	
	}
	
	/**
	 * getting Prescribed Drug Details 
	 * @param bean
	 * @return
	 */
	public ArrayList getPrescribedDetails(String patId,String epiId,UserProfilesTbl user) {
		ArrayList<PharmacyStockIssueItemTbl> list	= 	new ArrayList<PharmacyStockIssueItemTbl>();
		Session session			=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			String qry1				=	"SELECT i.materialDocumentId,g.lineItemNo," +
										" g.MsMatServiceHeaderSpTbl.materialServiceSpId,g.MsMatServiceHeaderSpTbl.materialDesc, " +
										" (i.quantity-i.issueQuantity),i.batchNo,i.expDate,p.patientDetailsTbl.patientId,p.episodeDetailsTbl.episodeId,c.price,p.quantity," +
										" i.masterLocationTbl.locationId,i.masterStoreTbl.storeId,"+
										" m.manufacturerName,m.manufacturerPrefix,m.scheduled,p.id" +
										" FROM GoodsReceiveItemTbl g, PatientPrescribeDrugsTbl p, InventoryBatchTbl i, ConditionRecordsServiceTbl c ,MasterMaterialPharmacyTbl m" +
										" WHERE g.MsMatServiceHeaderSpTbl.materialServiceSpId = p.MsMatServiceHeaderSpTbl.materialServiceSpId " +
										" AND g.MsMatServiceHeaderSpTbl.materialServiceSpId = m.MsMatServiceHeaderSpTbl.materialServiceSpId" +
										" AND i.MsMatServiceHeaderSpTbl.materialServiceSpId = g.MsMatServiceHeaderSpTbl.materialServiceSpId " +
										" AND c.MsMatServiceHeaderSpTbl.materialServiceSpId = g.MsMatServiceHeaderSpTbl.materialServiceSpId " +
										" AND c.masterPayerPlanTbl.payerPlanId=1001 AND i.quantity>i.issueQuantity AND i.expDate > current_date" +
										" AND c.price != 0.00" +
										" AND p.patientDetailsTbl.patientId='"+patId+"'" +
										" AND p.episodeDetailsTbl.episodeId='"+epiId+"'"+
										" AND p.paymentFlag=0"+
										" AND i.masterLocationTbl.locationId="+user.getMasterLocationTbl().getLocationId()+"";
			if(user.getMasterStoreTbl()!=null){
				qry1=qry1+" AND i.masterStoreTbl.storeId ="+user.getMasterStoreTbl().getStoreId()+"";	
			}
			qry1					=	qry1+" GROUP BY i.materialDocumentId";
			Query queryobj1 		= 	session.createQuery(qry1);	
			Iterator it1			=	queryobj1.iterate();
			while (it1.hasNext()) {
				Object[] obj1		=	(Object[])it1.next();
				PharmacyStockIssueItemTbl psi		=	new PharmacyStockIssueItemTbl();
				PharStockIssueHeaderTbl psh		=	new PharStockIssueHeaderTbl();
				psi.setDocumentId(obj1[0].toString());
				psi.setLineItemNo(Integer.parseInt(obj1[1].toString()));
				MsMatServiceHeaderSpTbl mms 	= 	new MsMatServiceHeaderSpTbl();
				mms.setMaterialServiceSpId(obj1[2].toString());
				mms.setMaterialDesc(obj1[3].toString());
				psi.setMsMatServiceHeaderSpTbl(mms);
				psi.setTotalStock(Integer.parseInt(obj1[4].toString()));
				psi.setBatchNo(obj1[5].toString());
				psi.setExpDate(sdfDB.parse(obj1[6].toString()));
				PatientDetailsTbl pat 				= 	new PatientDetailsTbl();
				pat.setPatientId(obj1[7].toString());
				psh.setPatientDetailsTbl(pat);
				EpisodeDetailsTbl ed				=	new EpisodeDetailsTbl();
				ed.setEpisodeId(obj1[8].toString());
				psh.setEpisodeDetailsTbl(ed);
				psi.setPrice(Double.parseDouble(obj1[9].toString()));
				psi.setPharStockIssueHeaderTbl(psh);
				psi.setReqQuantity(Integer.parseInt(obj1[10].toString()));
				psi.setLocationId(obj1[11].toString());
				psi.setStoreId(obj1[12].toString());
				psi.setManufacturerName(obj1[13].toString());
				psi.setManufacturerPrefix(obj1[14].toString());
				psi.setScheduled(obj1[15].toString());
				psi.setId(Long.parseLong(obj1[16].toString()));
				list.add(psi);
			}
			session.getTransaction().commit();
		} catch (Exception e) {	
			session.getTransaction().rollback();
			util.printStackTraceMessage(e);
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return list;
	}
	
	/** Updating Material Stock Details
	 * @param bean
	 * @return
	 */
	public int updateMaterialDetails(PharmacyStockIssueItemTbl bean) {
		int i = 0;
		Session session			=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			i						=	(int)session.createQuery("update GoodsReceiveItemTbl set qtyDeliverd= qtyDeliverd+"+bean.getConfirmQuantity()+" where goodsReceiveHeaderTbl.materialDocumentId='"+bean.getDocumentId()+"' and lineItemNo ="+bean.getLineItemNo()+" and MsMatServiceHeaderSpTbl.materialServiceSpId="+bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()+" and batchNo='"+bean.getBatchNo()+"' and masterLocationTbl.locationId="+bean.getLocationId()+" and masterStoreTbl.storeId="+bean.getStoreId()+"").executeUpdate();
			i						=	(int)session.createQuery("update MasterMaterialStoreTbl set totalStock= totalStock-"+bean.getConfirmQuantity()+" where MsMatServiceHeaderSpTbl.materialServiceSpId="+bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()+" and masterLocationTbl.locationId="+bean.getLocationId()+" and masterStoreTbl.storeId="+bean.getStoreId()+"").executeUpdate();
			i						=	(int)session.createQuery("update InventoryBatchTbl set issueQuantity= issueQuantity+"+bean.getConfirmQuantity()+" where MsMatServiceHeaderSpTbl.materialServiceSpId="+bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()+" and batchNo='"+bean.getBatchNo()+"' and materialDocumentId='"+bean.getDocumentId()+"' and masterLocationTbl.locationId="+bean.getLocationId()+" and masterStoreTbl.storeId="+bean.getStoreId()+"").executeUpdate();
			session.getTransaction().commit();
		} catch (Exception e) {	
			session.getTransaction().rollback();
			util.printStackTraceMessage(e);
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return i;
	}
	
	/**
	 * searching Pharmacy Stock return Details 
	 * @param bean
	 * @return
	 */
	public ArrayList<PharmacyStockIssueItemTbl> searchPharmacyStockRetrieve(String billNo) {
		ArrayList<PharmacyStockIssueItemTbl> list	= 	new ArrayList<PharmacyStockIssueItemTbl>();
		Session session			=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			StringBuffer queryBuf     				= 	new StringBuffer();
			if(billNo!=null){
				queryBuf.append("from PharmacyStockIssueItemTbl p where p.pharStockIssueHeaderTbl.invoiceNo='"+billNo+"'");
				list	=	(ArrayList)session.createQuery(queryBuf.toString()).list();
			}
			session.getTransaction().commit();
		} catch (Exception e) {	
			session.getTransaction().rollback();
			util.printStackTraceMessage(e);
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return list;
	}
	
	public ArrayList searchPharmacyStockReturn(ReturnedServiceDrugsItemTbl bean) {
		ArrayList<ReturnedServiceDrugsItemTbl> list	= 	new ArrayList<ReturnedServiceDrugsItemTbl>();
		Session session			=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			if(bean.getReturnedServiceDrugsHeaderTbl().getPatientDetailsTbl() != null && bean.getReturnedServiceDrugsHeaderTbl().getEpisodeDetailsTbl() != null &&  bean.getReturnedServiceDrugsHeaderTbl().getInvoiceNo() == null) {
				String qry1				=	"select ppr.patientDetailsTbl.patientId,ppr.episodeDetailsTbl.episodeId,ppr.episodeServiceRenderedTbl.serviceRenderedId,esr.masterMaterialGroupSpTbl.materialGroupSpId,esr.masterMaterialGroupSpTbl.materialGroupSpDesc,esr.masterDepartmentTbl.deptId,esr.masterDepartmentTbl.departmentDesc,esr.msMatServiceHeaderSpTbl.materialServiceSpId,esr.msMatServiceHeaderSpTbl.materialDesc," +
											" esr.quantity,esr.durationUom,esr.dosage,esr.servicePrice,esr.minAmount,ppr.batchNo,ppr.expDate,ppr.masterStoreTbl.storeId,ppr.masterStoreTbl.storeDesc,ppr.masterLocationTbl.locationId,ppr.masterLocationTbl.locationDesc,sum(ppr.confirmedQuantity)," +
											" (SELECT sum(rdi.returnedQuantity) from ReturnedServiceDrugsItemTbl rdi WHERE rdi.returnedServiceDrugsHeaderTbl.patientDetailsTbl.patientId='"+bean.getReturnedServiceDrugsHeaderTbl().getPatientDetailsTbl().getPatientId()+"' and  rdi.returnedServiceDrugsHeaderTbl.episodeDetailsTbl.episodeId='"+bean.getReturnedServiceDrugsHeaderTbl().getEpisodeDetailsTbl().getEpisodeId()+"' group by rdi.episodeServiceRenderedTbl.serviceRenderedId)," +
											" (SELECT rdi.deliveryDate from ReturnedServiceDrugsItemTbl rdi WHERE rdi.returnedServiceDrugsHeaderTbl.patientDetailsTbl.patientId='"+bean.getReturnedServiceDrugsHeaderTbl().getPatientDetailsTbl().getPatientId()+"' and  rdi.returnedServiceDrugsHeaderTbl.episodeDetailsTbl.episodeId='"+bean.getReturnedServiceDrugsHeaderTbl().getEpisodeDetailsTbl().getEpisodeId()+"' group by rdi.episodeServiceRenderedTbl.serviceRenderedId)" +
											" from EpisodeServiceRenderedTbl esr,PatientPharmacyReceivedTbl ppr, masterMaterialGroupSpTbl smg where ppr.patientDetailsTbl.patientId='"+bean.getReturnedServiceDrugsHeaderTbl().getPatientDetailsTbl().getPatientId()+"' and ppr.episodeDetailsTbl.episodeId='"+bean.getReturnedServiceDrugsHeaderTbl().getEpisodeDetailsTbl().getEpisodeId()+"' and smg.isStockable=1 group by ppr.episodeServiceRenderedTbl.serviceRenderedId";
				Query queryobj1 		= 	session.createQuery(qry1);
				Iterator it1			=	queryobj1.iterate();
				while (it1.hasNext()) {
					Object[] obj1		=	(Object[])it1.next();
					ReturnedServiceDrugsItemTbl rdi		=	new ReturnedServiceDrugsItemTbl();
					ReturnedServiceDrugsHeaderTbl rdh	=	new ReturnedServiceDrugsHeaderTbl();
					PatientDetailsTbl pd				=	new PatientDetailsTbl();
					pd.setPatientId(obj1[0].toString());
					rdh.setPatientDetailsTbl(pd);
					EpisodeDetailsTbl ed				=	new EpisodeDetailsTbl();
					ed.setEpisodeId(obj1[1].toString());
					rdh.setEpisodeDetailsTbl(ed);
					rdi.setReturnedServiceDrugsHeaderTbl(rdh);
					EpisodeServiceRenderedTbl esr		=	new EpisodeServiceRenderedTbl();
					esr.setServiceRenderedId(Integer.parseInt(obj1[2].toString()));
					rdi.setEpisodeServiceRenderedTbl(esr);
					MasterMaterialGroupSpTbl smg	=	new MasterMaterialGroupSpTbl();
					smg.setMaterialGroupSpId(Long.parseLong(obj1[3].toString()));
					smg.setMaterialGroupSpDesc(obj1[4].toString());
					rdi.setMasterMaterialGroupSpTbl(smg);
					MasterDepartmentTbl dept			= 	new MasterDepartmentTbl();
					dept.setDeptId(Integer.parseInt(obj1[5].toString()));
					dept.setDepartmentDesc(obj1[6].toString());
					rdi.setMasterDepartmentTbl(dept);
					MsMatServiceHeaderSpTbl msh	=	new MsMatServiceHeaderSpTbl();
					msh.setMaterialServiceSpId(obj1[7].toString());
					msh.setMaterialDesc(obj1[8].toString());
					rdi.setOrderedQuantity(Integer.parseInt(obj1[9].toString()));
					rdi.setUnitMeasure(obj1[10].toString());
					rdi.setDosage(Integer.parseInt(obj1[11].toString()));
					rdi.setUnitPrice(Double.parseDouble(obj1[12].toString()));
					rdi.setMinAmount(Double.parseDouble(obj1[13].toString()));
					rdi.setBatchNo(obj1[14].toString());
					rdi.setExpDate(sdfDB.parse(obj1[15].toString()));
					MasterStoreTbl store				=	new MasterStoreTbl();
					store.setStoreId(Integer.parseInt(obj1[16].toString()));
					store.setStoreDesc(obj1[17].toString());
					rdi.setMasterStoreTbl(store);
					MasterLocationTbl loc				=	new MasterLocationTbl();
					loc.setLocationId(Integer.parseInt(obj1[18].toString()));
					loc.setLocationDesc(obj1[19].toString());
					rdi.setMasterLocationTbl(loc);
					rdi.setConfirmedQty(Integer.parseInt(obj1[20].toString()));
					if(obj1[21] != null) {
						rdi.setReturnedQuantity(Integer.parseInt(obj1[21].toString()));
					} else {
						rdi.setReturnedQuantity(0);
					}
					if(obj1[22] != null) {
						rdi.setDeliveryDate(sdfDB.parse(obj1[22].toString()));
					} else {
						rdi.setDeliveryDate(null);
					}
					list.add(rdi);
				}
			} else if(bean.getReturnedServiceDrugsHeaderTbl().getPatientDetailsTbl() != null && bean.getReturnedServiceDrugsHeaderTbl().getEpisodeDetailsTbl() != null && bean.getReturnedServiceDrugsHeaderTbl().getInvoiceNo() != null) {
				String qry2				=	"select esr.patientDetailsTbl.patientId,esr.episodeDetailsTbl.episodeId,esr.serviceRenderedId,esr.masterMaterialGroupSpTbl.materialGroupSpId,esr.masterMaterialGroupSpTbl.materialGroupSpDesc,esr.masterDepartmentTbl.deptId,esr.masterDepartmentTbl.departmentDesc,esr.msMatServiceHeaderSpTbl.materialServiceSpId,esr.masterMaterialGroupSpTbl.materialDesc," +
											" esr.quantity,esr.durationUom,esr.dosage,esr.servicePrice,esr.minAmount,ppr.batchNo,ppr.expDate,ppr.masterStoreTbl.storeId,ppr.masterStoreTbl.storeDesc,ppr.masterLocationTbl.locationId,ppr.masterLocationTbl.locationDesc,sum(ppr.confirmedQuantity)" +
											" from EpisodeServiceRenderedTbl esr,PatientPharmacyReceivedTbl ppr, masterMaterialGroupSpTbl smg,PatientPaymentHeaderTbl pph where ppr.patientDetailsTbl.patientId=coalesce('"+bean.getReturnedServiceDrugsHeaderTbl().getPatientDetailsTbl().getPatientId()+"',ppr.patientDetailsTbl.patientId) and ppr.episodeDetailsTbl.episodeId=coalesce('"+bean.getReturnedServiceDrugsHeaderTbl().getEpisodeDetailsTbl().getEpisodeId()+"',ppr.episodeDetailsTbl.episodeId) and pph.billNo=coalesce('"+bean.getReturnedServiceDrugsHeaderTbl().getInvoiceNo()+"',pph.billNo) and smg.isStockable=1 group by esr.serviceRenderedId";
				Query queryobj2 		= 	session.createQuery(qry2);
				Iterator it2			=	queryobj2.iterate();
				while (it2.hasNext()) {
					Object[] obj2		=	(Object[])it2.next();
					String qry3			=	" select sum(rdi.returnedQuantity),rdi.deliveryDate from ReturnedServiceDrugsItemTbl rdi WHERE rdi.returnedServiceDrugsHeaderTbl.patientDetailsTbl.patientId='"+bean.getReturnedServiceDrugsHeaderTbl().getPatientDetailsTbl().getPatientId()+"' and rdi.returnedServiceDrugsHeaderTbl.episodeDetailsTbl.episodeId='"+bean.getReturnedServiceDrugsHeaderTbl().getEpisodeDetailsTbl().getEpisodeId()+"'" +
											" and rdi.msMatServiceHeaderSpTbl.materialServiceSpId="+obj2[7].toString() +" group by rdi.episodeServiceRenderedTbl.serviceRenderedId";
					Query queryobj3 	= 	session.createQuery(qry3);	
					Iterator it3		=	queryobj3.iterate();
					while (it3.hasNext()) {
						Object[] obj3	=	(Object[])it3.next();
						ReturnedServiceDrugsItemTbl rdi		=	new ReturnedServiceDrugsItemTbl();
						ReturnedServiceDrugsHeaderTbl rdh	=	new ReturnedServiceDrugsHeaderTbl();
						PatientDetailsTbl pd				=	new PatientDetailsTbl();
						pd.setPatientId(obj2[0].toString());
						rdh.setPatientDetailsTbl(pd);
						EpisodeDetailsTbl ed				=	new EpisodeDetailsTbl();
						ed.setEpisodeId(obj2[1].toString());
						rdh.setEpisodeDetailsTbl(ed);
						rdi.setReturnedServiceDrugsHeaderTbl(rdh);
						EpisodeServiceRenderedTbl esr		=	new EpisodeServiceRenderedTbl();
						esr.setServiceRenderedId(Integer.parseInt(obj2[2].toString()));
						rdi.setEpisodeServiceRenderedTbl(esr);
						MasterMaterialGroupSpTbl smg	=	new MasterMaterialGroupSpTbl();
						smg.setMaterialGroupSpId(Long.parseLong(obj2[3].toString()));
						smg.setMaterialGroupSpDesc(obj2[4].toString());
						rdi.setMasterMaterialGroupSpTbl(smg);
						MasterDepartmentTbl dept			= 	new MasterDepartmentTbl();
						dept.setDeptId(Integer.parseInt(obj2[5].toString()));
						dept.setDepartmentDesc(obj2[6].toString());
						rdi.setMasterDepartmentTbl(dept);
						MsMatServiceHeaderSpTbl msh	=	new MsMatServiceHeaderSpTbl();
						msh.setMaterialServiceSpId(obj2[7].toString());
						msh.setMaterialDesc(obj2[8].toString());
//						rdi.setMasterMaterialServiceHeaderTbl(msh);
						rdi.setOrderedQuantity(Integer.parseInt(obj2[9].toString()));
						rdi.setUnitMeasure(obj2[10].toString());
						rdi.setDosage(Integer.parseInt(obj2[11].toString()));
						rdi.setUnitPrice(Double.parseDouble(obj2[12].toString()));
						rdi.setMinAmount(Double.parseDouble(obj2[13].toString()));
						rdi.setBatchNo(obj2[14].toString());
						rdi.setExpDate(sdfDB.parse(obj2[15].toString()));
						MasterStoreTbl store				=	new MasterStoreTbl();
						store.setStoreId(Integer.parseInt(obj2[16].toString()));
						store.setStoreDesc(obj2[17].toString());
						rdi.setMasterStoreTbl(store);
						MasterLocationTbl loc				=	new MasterLocationTbl();
						loc.setLocationId(Integer.parseInt(obj2[18].toString()));
						loc.setLocationDesc(obj2[19].toString());
						rdi.setMasterLocationTbl(loc);
						rdi.setConfirmedQty(Integer.parseInt(obj2[20].toString()));
						rdi.setReturnedQuantity(Integer.parseInt(obj3[0].toString()));
						rdi.setDeliveryDate(sdfDB.parse(obj3[1].toString()));
						list.add(rdi);
					}
				}
				//session.getTransaction().commit();
			} else if(bean.getReturnedServiceDrugsHeaderTbl().getPatientDetailsTbl() == null && bean.getReturnedServiceDrugsHeaderTbl().getEpisodeDetailsTbl() == null && bean.getReturnedServiceDrugsHeaderTbl().getInvoiceNo() != null) {
				String qry4				=	"select esr.patientDetailsTbl.patientId,esr.episodeDetailsTbl.episodeId,esr.serviceRenderedId,esr.masterMaterialGroupSpTbl.materialGroupSpId,esr.masterMaterialGroupSpTbl.materialGroupSpDesc,esr.masterDepartmentTbl.deptId,esr.masterDepartmentTbl.departmentDesc,esr.msMatServiceHeaderSpTbl.materialServiceSpId,esr.msMatServiceHeaderSpTbl.materialDesc," +
											" esr.quantity,esr.durationUom,esr.dosage,esr.servicePrice,esr.minAmount,ppr.batchNo,ppr.expDate,ppr.masterStoreTbl.storeId,ppr.masterStoreTbl.storeDesc,ppr.masterLocationTbl.locationId,ppr.masterLocationTbl.locationDesc,sum(ppr.confirmedQuantity)" +
											" from EpisodeServiceRenderedTbl esr,PatientPharmacyReceivedTbl ppr, masterMaterialGroupSpTbl smg,PatientPaymentHeaderTbl pph where ppr.patientDetailsTbl.patientId=coalesce(null,ppr.patientDetailsTbl.patientId) and ppr.episodeDetailsTbl.episodeId=coalesce(null,ppr.episodeDetailsTbl.episodeId) and pph.billNo=coalesce('"+bean.getReturnedServiceDrugsHeaderTbl().getInvoiceNo()+"',pph.billNo) and smg.isStockable=1 group by esr.serviceRenderedId";
				Query queryobj4 		= 	session.createQuery(qry4);
				Iterator it4			=	queryobj4.iterate();
				while (it4.hasNext()) {
				Object[] obj4			=	(Object[])it4.next();
				String qry5				=	" select sum(rdi.returnedQuantity),rdi.deliveryDate from ReturnedServiceDrugsItemTbl rdi WHERE rdi.returnedServiceDrugsHeaderTbl.patientDetailsTbl.patientId='"+obj4[0].toString()+"' and  rdi.returnedServiceDrugsHeaderTbl.episodeDetailsTbl.episodeId='"+obj4[1].toString()+"'" +
											" and rdi.msMatServiceHeaderSpTbl.materialServiceSpId="+obj4[7].toString()+" group by rdi.episodeServiceRenderedTbl.serviceRenderedId";
				Query queryobj5 		= 	session.createQuery(qry5);	
				Iterator it5			=	queryobj5.iterate();
					while (it5.hasNext()) {
						Object[] obj5	=	(Object[])it5.next();
						ReturnedServiceDrugsItemTbl rdi		=	new ReturnedServiceDrugsItemTbl();
						ReturnedServiceDrugsHeaderTbl rdh	=	new ReturnedServiceDrugsHeaderTbl();
						PatientDetailsTbl pd				=	new PatientDetailsTbl();
						pd.setPatientId(obj4[0].toString());
						rdh.setPatientDetailsTbl(pd);
						EpisodeDetailsTbl ed				=	new EpisodeDetailsTbl();
						ed.setEpisodeId(obj4[1].toString());
						rdh.setEpisodeDetailsTbl(ed);
						rdi.setReturnedServiceDrugsHeaderTbl(rdh);
						EpisodeServiceRenderedTbl esr		=	new EpisodeServiceRenderedTbl();
						esr.setServiceRenderedId(Integer.parseInt(obj4[2].toString()));
						rdi.setEpisodeServiceRenderedTbl(esr);
						MasterMaterialGroupSpTbl smg	=	new MasterMaterialGroupSpTbl();
						smg.setMaterialGroupSpId(Long.parseLong(obj4[3].toString()));
						smg.setMaterialGroupSpDesc(obj4[4].toString());
						rdi.setMasterMaterialGroupSpTbl(smg);
						MasterDepartmentTbl dept			= 	new MasterDepartmentTbl();
						dept.setDeptId(Integer.parseInt(obj4[5].toString()));
						dept.setDepartmentDesc(obj4[6].toString());
						rdi.setMasterDepartmentTbl(dept);
						MsMatServiceHeaderSpTbl msh	=	new MsMatServiceHeaderSpTbl();
						msh.setMaterialServiceSpId(obj4[7].toString());
						msh.setMaterialDesc(obj4[8].toString());
						rdi.setOrderedQuantity(Integer.parseInt(obj4[9].toString()));
						rdi.setUnitMeasure(obj4[10].toString());
						rdi.setDosage(Integer.parseInt(obj4[11].toString()));
						rdi.setUnitPrice(Double.parseDouble(obj4[12].toString()));
						rdi.setMinAmount(Double.parseDouble(obj4[13].toString()));
						rdi.setBatchNo(obj4[14].toString());
						rdi.setExpDate(sdfDB.parse(obj4[15].toString()));
						MasterStoreTbl store				=	new MasterStoreTbl();
						store.setStoreId(Integer.parseInt(obj4[16].toString()));
						store.setStoreDesc(obj4[17].toString());
						rdi.setMasterStoreTbl(store);
						MasterLocationTbl loc				=	new MasterLocationTbl();
						loc.setLocationId(Integer.parseInt(obj4[18].toString()));
						loc.setLocationDesc(obj4[19].toString());
						rdi.setMasterLocationTbl(loc);
						rdi.setConfirmedQty(Integer.parseInt(obj4[20].toString()));
						rdi.setReturnedQuantity(Integer.parseInt(obj5[0].toString()));
						rdi.setDeliveryDate(sdfDB.parse(obj5[1].toString()));
						list.add(rdi);
					}
				}
			}
			session.getTransaction().commit();
		} catch (Exception e) {	
			session.getTransaction().rollback();
			util.printStackTraceMessage(e);
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return list;
	}
	/** Updating Material Stock Details
	 * @param bean
	 * @return
	 */
	public int updateMaterialDetails(ReturnedServiceDrugsItemTbl bean) {
		int i = 0;
		Session session			=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			i						=	(int)session.createQuery("update MasterMaterialStoreTbl set totalStock= totalStock+"+bean.getReturnedQuantity()+" where MsMatServiceHeaderSpTbl.materialServiceSpId="+bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()+" and masterLocationTbl.locationId="+bean.getMasterLocationTbl().getLocationId()+"").executeUpdate();
			i						=	(int)session.createQuery("update InventoryBatchTbl set quantity= quantity+"+bean.getReturnedQuantity()+" where MsMatServiceHeaderSpTbl.materialServiceSpId="+bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()+" and batchNo='"+bean.getBatchNo()+"'").executeUpdate();
			session.getTransaction().commit();
		} catch (Exception e) {	
			session.getTransaction().rollback();
			util.printStackTraceMessage(e);
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return i;
	}

	/** saving in Accounts
	 * @param bean
	 * @return
	 */
	public int saveInAccounts(ReturnedServiceDrugsItemTbl bean) {
		int i = 0;
		Session session			=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			i						=	(int)session.createQuery("update MasterMaterialStoreTbl set totalStock= totalStock+"+bean.getReturnedQuantity()+" where MsMatServiceHeaderSpTbl.materialServiceSpId="+bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()+" and masterLocationTbl.locationId="+bean.getMasterLocationTbl().getLocationId()+"").executeUpdate();
			i						=	(int)session.createQuery("update InventoryBatchTbl set quantity= quantity+"+bean.getReturnedQuantity()+" where MsMatServiceHeaderSpTbl.materialServiceSpId="+bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()+" and batchNo='"+bean.getBatchNo()+"'").executeUpdate();
			session.getTransaction().commit();
		} catch (Exception e) {	
			session.getTransaction().rollback();
			util.printStackTraceMessage(e);
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return i;
	}
	/** Updating Material Stock Header Bill details
	 * @param bean
	 * @return
	 */
	public int updatePharmacyStockHeaderInvoice(PharStockIssueHeaderTbl bean, String invoiceNo) {
		int i = 0;
		Session session			=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			i						=	(int)session.createQuery("update PharStockIssueHeaderTbl set invoiceNo='"+invoiceNo+"' where stockIssueId ='"+bean.getStockIssueId()+"'").executeUpdate();
			session.getTransaction().commit();
		} catch (Exception e) {	
			session.getTransaction().rollback();
			util.printStackTraceMessage(e);
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return i;
	}
	public int updatePharmacyStockHeaderPayment(PharStockIssueHeaderTbl bean, String paymentNo,String clearanceNo) {
		int i = 0;
		Session session			=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			i						=	(int)session.createQuery("update PharStockIssueHeaderTbl set paymentNo='"+paymentNo+"', clearanceNo='"+clearanceNo+"' where stockIssueId ='"+bean.getStockIssueId()+"'").executeUpdate();
			session.getTransaction().commit();
		}  catch (Exception e) {	
			session.getTransaction().rollback();
			util.printStackTraceMessage(e);
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return i;
	}
	public int updatePharmacyStockHeader(PharmacyStockIssueHeaderTbl bean, String receiptId) {
		int i = 0;
		Session session			=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			i						=	(int)session.createQuery("update PharmacyStockIssueHeaderTbl set paymentDetailsTbl.receiptId='"+receiptId+"' where stockIssueId ='"+bean.getStockIssueId()+"'").executeUpdate();
			session.getTransaction().commit();
		} catch (Exception e) {	
			session.getTransaction().rollback();
			util.printStackTraceMessage(e);
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return i;
	}
	public ArrayList getPharmacyDetails(String invNo){
		ArrayList list		=	new ArrayList();
		Session session			=	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			list=(ArrayList)session.createQuery("from PharmacyStockIssueItemTbl where pharmacyStockIssueHeaderTbl.paymentDetailsTbl.invoiceNo='"+invNo+"'").list();
			session.getTransaction().commit();
		} catch (Exception e) {	
			session.getTransaction().rollback();
			util.printStackTraceMessage(e);
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return list;
	}
	
	public ArrayList getPharClearanceNo(String invNo){
		ArrayList list		=	new ArrayList();
		Session session			=	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			list=(ArrayList)session.createQuery("from PharmacyStockIssueItemTbl where pharmacyStockIssueHeaderTbl.paymentDetailsTbl.invoiceNo='"+invNo+"'").list();
			session.getTransaction().commit();
		} catch (Exception e) {	
			session.getTransaction().rollback();
			util.printStackTraceMessage(e);
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return list;
	}
	
	public ArrayList getPharDetails(String invNo){
		ArrayList list		=	new ArrayList();
		Session session			=	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			if(invNo!=null && !invNo.equals("")){
				if( invNo.startsWith("AUPH")){
					list=(ArrayList)session.createQuery("from PharmacyStockIssueItemTbl where pharStockIssueHeaderTbl.authorizeHeaderTbl.authorizeHeaderId='"+invNo+"'").list();
				}else{
					list=(ArrayList)session.createQuery("from PharmacyStockIssueItemTbl where pharStockIssueHeaderTbl.paymentDetailsTbl.receiptId='"+invNo+"'").list();
				}
				if(list==null || list.size()<=0){
					invNo=invNo+"SR";
					list=(ArrayList)session.createQuery("from PharmacyStockIssueItemTbl where pharStockIssueHeaderTbl.stockReductionRefNo='"+invNo+"'").list();
				}
			}
			session.getTransaction().commit();
		} catch (Exception e) {	
			session.getTransaction().rollback();
			util.printStackTraceMessage(e);
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return list;
	}
	
	/** Updating PaymentFlag
	 * @param bean
	 * @return
	 */
	public int updatePaymentFlag(Long id) {
		int i = 0;
		Session session			=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			i						=	(int)session.createQuery("update PatientPrescribeDrugsTbl set paymentFlag=1 where id ="+id+"").executeUpdate();
			session.getTransaction().commit();
		} catch (Exception e) {	
			session.getTransaction().rollback();
			util.printStackTraceMessage(e);
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return i;
	}
	
	public int getGlAccountFromPaymentMode(PatientDetailsTbl bean){
		int glAcNo=0;
		Session session			=	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			if(bean!=null && bean.getMasterPaymentModeTbl()!=null && bean.getMasterPaymentModeTbl().getPaymentModeId()!=null && !bean.getMasterPaymentModeTbl().getPaymentModeId().equals("")){
				glAcNo					=	(Integer)session.createQuery("select msGlAccountSpTbl.glAccountSpId from MasterPaymentModeTbl where paymentModeId="+bean.getMasterPaymentModeTbl().getPaymentModeId()+"").uniqueResult();
			}
			session.getTransaction().commit();
		} catch (Exception e) {	
			session.getTransaction().rollback();
			util.printStackTraceMessage(e);
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return glAcNo;
		
	}
	
	public int getRetQty(int retQty, String invoiceNo, String stockIssueId, String drugId){
		int retQnty	=	0;
		Session session			=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			Integer rQty				=	(Integer)session.createQuery("select returnQuantity from PharmacyStockIssueItemTbl where pharStockIssueHeaderTbl.invoiceNo='"+invoiceNo+"' and msMatServiceHeaderSpTbl.materialServiceSpId='"+drugId+"'").uniqueResult();
			if(rQty!=null && rQty>0){
				retQnty					=	rQty;
			}
			session.getTransaction().commit();
		} catch (Exception e) {	
			session.getTransaction().rollback();
			util.printStackTraceMessage(e);
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return retQnty;
	}
	
	
	public int updateRetQty(int returningQty,String invoiceNo, String stockIssueId, String drugId) {
		int i = 0;
		Session session			=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			PharmacyStockIssueItemTbl pp = (PharmacyStockIssueItemTbl)util.getObjectWithTwoConditions("PharmacyStockIssueItemTbl","msMatServiceHeaderSpTbl.materialServiceSpId",drugId ,"pharStockIssueHeaderTbl.invoiceNo", invoiceNo);
			String qry					 =	"update PharmacyStockIssueItemTbl a set a.returnQuantity="+returningQty+" where a.pharStockIssueHeaderTbl.stockIssueId ='"+pp.getPharStockIssueHeaderTbl().getStockIssueId()+"' and a.lineItemNo='"+pp.getLineItemNo()+"'";
			i							 =	(int)session.createQuery(qry).executeUpdate();
			session.getTransaction().commit();
		}  catch (Exception e) {	
			session.getTransaction().rollback();
			util.printStackTraceMessage(e);
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return i;
	}
	
	public int updateRetQtyForPharmacy(int returningQty,String invoiceNo, String stockIssueId, String drugId,String batchNo) {
		int i = 0;
		Session session			=	HibernateUtil.getSessionFactory().openSession();
		long serverTime 						=	System.currentTimeMillis(); // Get current server time.
		java.util.Date resultdate 				=	new java.util.Date(serverTime);
		try {
			session.beginTransaction();	
			String qry					 =	"update PharmacyStockIssueItemTbl a set a.returnQuantity="+returningQty+",a.returnDrugTime='"+sdf1.format(resultdate)+"' where a.pharStockIssueHeaderTbl.stockIssueId ='"+stockIssueId+"' and a.msMatServiceHeaderSpTbl.materialServiceSpId='"+drugId+"' and a.batchNo='"+batchNo+"'";
			i							 =	(int)session.createQuery(qry).executeUpdate();
			session.getTransaction().commit();
		} catch (Exception e) {	
			session.getTransaction().rollback();
			util.printStackTraceMessage(e);
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return i;
	}
	
	public int updateRetStockHeader(ReturnedServiceDrugsHeaderTbl retBean,String cancellationId,String invoiceNo) {
		int i = 0;
		Session session			=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			
			i						=	(int)session.createQuery("update ReturnedServiceDrugsHeaderTbl rdh set rdh.cancellationId='"+cancellationId+"' where rdh.returnedId ='"+retBean.getReturnedId()+"'").executeUpdate();
			session.getTransaction().commit();
		} catch (Exception e) {	
			session.getTransaction().rollback();
			util.printStackTraceMessage(e);
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return i;
	}
	
	public int updateRetStockHeaderForClearance(ReturnedServiceDrugsHeaderTbl retBean,String paymentRetNo,String clearanceRetNo,String invoiceNo) {
		int i = 0;
		Session session			=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			
			i						=	(int)session.createQuery("update ReturnedServiceDrugsHeaderTbl rdh set rdh.clearanceSpNo='"+clearanceRetNo+"',rdh.billSpNo='"+paymentRetNo+"' where rdh.returnedId ='"+retBean.getReturnedId()+"'").executeUpdate();
			session.getTransaction().commit();
		} catch (Exception e) {	
			session.getTransaction().rollback();
			util.printStackTraceMessage(e);
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return i;
	}
	
	public ArrayList<PharmacyStockIssueItemTbl> searchPharStockRetrvQnty(String billNo) {
		ArrayList<PharmacyStockIssueItemTbl> list	= 	new ArrayList<PharmacyStockIssueItemTbl>();
		Session session			=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			StringBuffer queryBuf     				= 	new StringBuffer();
			if(billNo!=null && billNo.startsWith("AUPH")){
				queryBuf.append("from PharmacyStockIssueItemTbl p where nvl(p.reqQuantity,0) != nvl(p.returnQuantity,0) and p.pharStockIssueHeaderTbl.authorizeHeaderTbl.authorizeHeaderId='"+billNo+"'");
				list	=	(ArrayList)session.createQuery(queryBuf.toString()).list();
			}else{
				queryBuf.append("from PharmacyStockIssueItemTbl p where nvl(p.reqQuantity,0) != nvl(p.returnQuantity,0) and p.pharStockIssueHeaderTbl.paymentDetailsTbl.receiptId='"+billNo+"'");
				list	=	(ArrayList)session.createQuery(queryBuf.toString()).list();
			}
			
			if(list==null || list.size()<=0){
				billNo=billNo+"SR";
				queryBuf     				= 	new StringBuffer();
				queryBuf.append("from PharmacyStockIssueItemTbl p where nvl(p.reqQuantity,0) != nvl(p.returnQuantity,0) and p.pharStockIssueHeaderTbl.stockReductionRefNo='"+billNo+"'");
				list	=	(ArrayList)session.createQuery(queryBuf.toString()).list();
			}
			session.getTransaction().commit();
		} catch (Exception e) {	
			session.getTransaction().rollback();
			util.printStackTraceMessage(e);
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return list;
	}
	
	public int updatePharInvCancel(String invoiceNo) {
		int i = 0;
		Session session			=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			i						=	(int)session.createQuery("update PharStockIssueHeaderTbl set cancelFlag='1' where paymentDetailsTbl.receiptId ='"+invoiceNo+"'").executeUpdate();
			session.getTransaction().commit();
		} catch (Exception e) {	
			session.getTransaction().rollback();
			util.printStackTraceMessage(e);
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return i;
	}
	public int updatePharmacyOPD(PatientPrescribeDrugsTbl bean) {
		int i = 0;
		Session session			=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			String reasonForChange	=	"";
			String matSpId			=	"";
			String matChangeSpId	=	"";
			String patId			=	"";
			Integer changeQty		=	0;
			Integer qty				=	0;
			if(bean.getPatientDetailsTbl()!=null && !bean.getPatientDetailsTbl().getPatientId().equals("") && bean.getPatientDetailsTbl().getPatientId()!=null){
				patId	=	bean.getPatientDetailsTbl().getPatientId();
			}
			if(bean.getChangeQuantity()!=null){
				changeQty	=	bean.getChangeQuantity();
			}
			if(bean.getReasonForChange()!=null){
				reasonForChange	=	bean.getReasonForChange();
			}
			if(bean.getQuantity()!=null){
				qty	=	bean.getQuantity();
			}
			if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()!=null && !bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().equals("")){
				matSpId	=	bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId();
			}
			if(bean.getMsMatServiceHeaderSpTblByChangeMaterialServiceSpId()!=null && !bean.getMsMatServiceHeaderSpTblByChangeMaterialServiceSpId().getMaterialServiceSpId().equals("") && bean.getMsMatServiceHeaderSpTblByChangeMaterialServiceSpId().getMaterialServiceSpId()!=null){
				matChangeSpId	=	bean.getMsMatServiceHeaderSpTblByChangeMaterialServiceSpId().getMaterialServiceSpId();
			}
			if(reasonForChange!=null && !reasonForChange.equals("")){
				i				=	(int)session.createQuery("update PatientPrescribeDrugsTbl set changeQuantity='"+qty+"',reasonForChange='"+reasonForChange+"',quantity='"+changeQty+"',msMatServiceHeaderSpTbl.materialServiceSpId='"+matSpId+"'  where patientDetailsTbl.patientId ='"+patId+"' and msMatServiceHeaderSpTbl.materialServiceSpId='"+matChangeSpId+"'").executeUpdate();
			}
			session.getTransaction().commit();
		} catch (Exception e) {	
			session.getTransaction().rollback();
			util.printStackTraceMessage(e);
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return i;
	}
	
	public int updatePharmacyIPD(EpisodeServiceRenderedTbl bean) {
		int i = 0;
		Session session			=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			String reasonForChange	=	"";
			String matSpId			=	"";
			String matChangeSpId	=	"";
			String patId			=	"";
			double servicePrice		=	0;
			Integer confirmedQty	=	0;
			Integer qty				=	0;
			if(bean.getPatientDetailsTbl()!=null && !bean.getPatientDetailsTbl().getPatientId().equals("") && bean.getPatientDetailsTbl().getPatientId()!=null){
				patId	=	bean.getPatientDetailsTbl().getPatientId();
			}
			if(bean.getConfirmedQty()!=null){
				confirmedQty	=	bean.getConfirmedQty();
			}
			if(bean.getQuantity()!=null){
				qty	=	bean.getQuantity();
			}
			if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()!=null && !bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().equals("")){
				matSpId	=	bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId();
			}
			if(bean.getServicePrice()!=null && !bean.getServicePrice().equals("")){
				servicePrice=bean.getServicePrice();
			}
			if(bean.getReasonForChange()!=null && !bean.getReasonForChange().equals("")){
				reasonForChange	=	bean.getReasonForChange();
			}
			if(bean.getMsMatServiceHeaderSpTblByChangeMaterialServiceSpId()!=null && !bean.getMsMatServiceHeaderSpTblByChangeMaterialServiceSpId().equals("")){
				matChangeSpId	=	bean.getMsMatServiceHeaderSpTblByChangeMaterialServiceSpId().getMaterialServiceSpId();
			}
			if(reasonForChange!=null && !reasonForChange.equals("")){
				String str		=	"update EpisodeServiceRenderedTbl set servicePrice='"+servicePrice+"',quantityChanged='"+confirmedQty+"',confirmedQty=confirmedQty+"+confirmedQty+",reasonForChange='"+reasonForChange+"',quantity='"+qty+"',msMatServiceHeaderSpTbl.materialServiceSpId='"+matSpId+"'  where patientDetailsTbl.patientId ='"+patId+"' and msMatServiceHeaderSpTbl.materialServiceSpId='"+matChangeSpId+"'";
				i				=	(int)session.createQuery(str).executeUpdate();
			}
			session.getTransaction().commit();
		} catch (Exception e) {	
			session.getTransaction().rollback();
			util.printStackTraceMessage(e);
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return i;
	}
	
	public int getIssueQty(String patId, String drugId){
		int issueQnty	=	0;
		Session session			=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			Integer changQty				=	(Integer)session.createQuery("select confirmedQty from EpisodeServiceRenderedTbl where patientDetailsTbl.patientId='"+patId+"' and msMatServiceHeaderSpTbl.materialServiceSpId='"+drugId+"'").uniqueResult();
			if(changQty!=null && changQty>0){
				issueQnty					=	changQty;
			}
			session.getTransaction().commit();
		} catch (Exception e) {	
			session.getTransaction().rollback();
			util.printStackTraceMessage(e);
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return issueQnty;
	}
	
	public int getOPDIssueQty(int issueQty, String patId, String drugId){
		int issueQnty	=	0;
		Session session			=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			Integer changQty				=	(Integer)session.createQuery("select changeQuantity from PatientPrescribeDrugsTbl where patientDetailsTbl.patientId='"+patId+"' and msMatServiceHeaderSpTbl.materialServiceSpId='"+drugId+"'").uniqueResult();
			if(changQty!=null && changQty>0){
				issueQnty					=	changQty;
			}
			session.getTransaction().commit();
		}  catch (Exception e) {	
			session.getTransaction().rollback();
			util.printStackTraceMessage(e);
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return issueQnty;
	}
	
	public int updateIssueQty(int cnfmQty,String patId, String drugId,int lineItem) {
		int i = 0;
		Session session			=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			String qry					 =	"update EpisodeServiceRenderedTbl set quantityChanged='"+cnfmQty+"',confirmedQty='"+cnfmQty+"' where patientDetailsTbl.patientId ='"+patId+"' and msMatServiceHeaderSpTbl.materialServiceSpId='"+drugId+"'";
			i							 =	(int)session.createQuery(qry).executeUpdate();
			session.getTransaction().commit();
		} catch (Exception e) {	
			session.getTransaction().rollback();
			util.printStackTraceMessage(e);
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return i;
	}
	
	public int updateOPDIssueQty(int cnfmQty,String patId, String drugId,int lineItem) {
		int i = 0;
		Session session			=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			String qry					 =	"update PatientPrescribeDrugsTbl set changeQuantity='"+cnfmQty+"' where patientDetailsTbl.patientId ='"+patId+"' and msMatServiceHeaderSpTbl.materialServiceSpId='"+drugId+"'";
			i							 =	(int)session.createQuery(qry).executeUpdate();
			session.getTransaction().commit();
		} catch (Exception e) {	
			session.getTransaction().rollback();
			util.printStackTraceMessage(e);
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return i;
	}
	
	public int getEpisodeServiceId(String patId, String drugId){
		int epiServRendId	=	0;
		Session session			=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			Integer serviceRendId				=	(Integer)session.createQuery("select serviceRenderedId from EpisodeServiceRenderedTbl where patientDetailsTbl.patientId='"+patId+"' and msMatServiceHeaderSpTbl.materialServiceSpId='"+drugId+"'").uniqueResult();
			if(serviceRendId!=null && serviceRendId>0){
				epiServRendId					=	serviceRendId;
			}
			session.getTransaction().commit();
		} catch (Exception e) {	
			session.getTransaction().rollback();
			util.printStackTraceMessage(e);
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return epiServRendId;
	}
	
	//for getting profitcenter for RFC
	public String getProfitCenter(String materialServiceId) {
		String profitCenter	=	"";
		Session session1			=	HibernateUtil.getSessionFactory().openSession();
		try {
			session1.beginTransaction();
			profitCenter 	=	(String)session1.createQuery("select e.msProfitCenterSpTbl.profitCenterSpId from MsPcPlantAssgnSpTbl e where e.msMatServiceHeaderSpTbl.materialServiceSpId='"+materialServiceId+"'").uniqueResult();
			session1.getTransaction().commit();
		} catch (Exception e) {	
			session1.getTransaction().rollback();
			util.printStackTraceMessage(e);
			log.error(e);
		}finally{
			if(session1.isOpen()){
				session1.close();
			}
		}
		return profitCenter;
	}
	//for sending the material description for RFC
	public String getMaterialDesc(String materialServiceId) {
		String profitCenter	=	"";
		Session session			=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			profitCenter 	=	(String)session.createQuery("select e.materialDesc from MsMatServiceHeaderSpTbl e where e.materialServiceSpId='"+materialServiceId+"'").uniqueResult();
			session.getTransaction().commit();
		} catch (Exception e) {	
			session.getTransaction().rollback();
			util.printStackTraceMessage(e);
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return profitCenter;
	}
	
	public int getGlAccountFromPaymentMode(Integer paymentModeId){
		int glAcNo=0;
		Session session			=	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			Integer glNo				=	(Integer)session.createQuery("select msGlAccountSpTbl.glAccountSpId from MasterPaymentModeTbl where paymentModeId="+paymentModeId+"").uniqueResult();
			if(glNo!=null){
				glAcNo					=	glNo;
			}
			session.getTransaction().commit();
		} catch (Exception e) {	
			session.getTransaction().rollback();
			util.printStackTraceMessage(e);
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return glAcNo;
	}
	
	public String printForIPDPharmacyStockIssue(String patientId,String stockIssueId,String episodeId,ArrayList itemList,Date dispensedDate,HttpServletRequest request){
		SimpleDateFormat sdf		=	new SimpleDateFormat(util.getDateFormat());
		SimpleDateFormat sdf1		=	new SimpleDateFormat("dd/MM/yyyy HH:mm");
		SimpleDateFormat sdf2		=	new SimpleDateFormat("dd/MM/yyyy");
		DecimalFormat df     		= 	new DecimalFormat("#0.00");
		HttpSession userSession	 	=	request.getSession(false);
		UserProfilesTbl user		= 	null;
		if(userSession != null)
		user		=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
		BookBedTbl	bookBed			=	null;
		try{
			String patientName 		= 	"";
			String age 				=	"";
			String roomAndBed 		= 	"";
			String floorAndNursing 	= 	"";
			String admDate 			= 	"";
			String dispDate 		= 	"";
			String prescribedBy 	= 	"";
			String dispBy			=	"";
			String gender="";
			int deptId2					= 0;
			byte[] barcode1;
            String barCodeConvert =null;
			if(user != null && user.getEmpDetailsTbl()!=null){
				dispBy = util.getDoctorFullName(user.getEmpDetailsTbl());
			}
			if(patientId!=null && !patientId.equals("")){
				bookBed = (BookBedTbl)util.getObjectWithTwoConditions("BookBedTbl", "patientDetailsTbl.patientId", patientId, "episodeDetailsTbl.episodeId", episodeId);
				if(bookBed.getPatientDetailsTbl()!=null){
					patientName = util.getPatientFullName(bookBed.getPatientDetailsTbl());
					if(bookBed.getPatientDetailsTbl().getDob()!=null){
						age = util.convertDatetoAge(sdf.format(bookBed.getPatientDetailsTbl().getDob()));
					}
					if(bookBed.getPatientDetailsTbl().getMasterGenderTbl()!=null){
						gender 	=	bookBed.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc();
					}
				}
				if(bookBed.getMasterRateTypeTbl()!=null){
					roomAndBed = bookBed.getMasterRateTypeTbl().getRateTypeDesc();
				}
				if(bookBed.getMasterBedTbl()!=null){
					roomAndBed = roomAndBed+"/"+bookBed.getMasterBedTbl().getBedName();
				}
				if(bookBed.getMasterBedTbl()!=null && bookBed.getMasterBedTbl().getNursingCategoryTbl()!=null && bookBed.getMasterBedTbl().getNursingCategoryTbl().getMasterFloorTbl()!=null){
					floorAndNursing = bookBed.getMasterBedTbl().getNursingCategoryTbl().getMasterFloorTbl().getFloorDesc();
				}
				if(bookBed.getMasterBedTbl()!=null && bookBed.getMasterBedTbl().getNursingCategoryTbl()!=null && bookBed.getMasterBedTbl().getNursingCategoryTbl().getMasterNursingStationTbl()!=null){
					floorAndNursing = floorAndNursing+"/"+bookBed.getMasterBedTbl().getNursingCategoryTbl().getMasterNursingStationTbl().getNursingStationDesc();
				}
				if(bookBed.getEpisodeDetailsTbl()!=null){
					admDate = sdf2.format(bookBed.getEpisodeDetailsTbl().getGeneratedDate());
				}
				dispDate = sdf1.format(dispensedDate);
			}
			
			//pdf cdode
			com.lowagie.text.Document document 		=	 new com.lowagie.text.Document(PageSize.A4, 50, 50, 30, 30);
			String str 				=	 request.getRealPath("/");
			str 					=	 str+"/Prints/Pharmacy"+stockIssueId+".pdf";
			PdfWriter.getInstance(document,new FileOutputStream(str));
			document.open();
			EpisodeDetailsTbl episodeDetailsTbl =(EpisodeDetailsTbl)util.getObjectWithTwoConditions("EpisodeDetailsTbl", "episodeId", episodeId, "patientDetailsTbl.patientId", patientId);
			if(episodeDetailsTbl!=null){
				deptId2=episodeDetailsTbl.getMasterDepartmentTbl().getDeptId();
			}
			//Added for barcode by srikar
			 //barcode start here 
           float[] widthBar={1f};
                   PdfPTable tableBar = new PdfPTable(widthBar);
                   tableBar.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
                   tableBar.setWidthPercentage(100);
                   if(episodeDetailsTbl.getPatientDetailsTbl().getBarcode()!=null && !episodeDetailsTbl.getPatientDetailsTbl().getBarcode().equals("")){			
       				 barcode1=Base64.encodeBase64(episodeDetailsTbl.getPatientDetailsTbl().getBarcode());
                        barCodeConvert = new String(barcode1); 
       			
                    byte[] imgCodeDecode = Base64.decodeBase64(barCodeConvert.getBytes()); 
                   Image barCodeImage =Image.getInstance(imgCodeDecode);
                   barCodeImage.scaleToFit(150, 100);
                   PdfPCell  tableBar1  =new PdfPCell(barCodeImage);
                   tableBar1.setFixedHeight(25);
   				tableBar1.setPaddingTop(2);
   				tableBar1.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
   				tableBar1.disableBorderSide(Rectangle.BOX);
   				tableBar.addCell(tableBar1);
                   PdfPCell  tableBar2  =new PdfPCell(new Paragraph(patientId,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
                  tableBar2.disableBorderSide(Rectangle.BOX);
   				tableBar2.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
   				tableBar2.setPaddingTop(0);
   				tableBar2.setPaddingRight(60);
   				tableBar.addCell(tableBar2);
   				 }
                  // document.add(tableBar);
               //barcode end here
		// logo and address by Rahiman 
			 float[] widthsH={1f};
       	        PdfPTable tableH = new PdfPTable(widthsH);
       	        tableH.getDefaultCell().setBorder(Rectangle.BOX);
       	        tableH.setWidthPercentage(105);
	    	Image qrimgH;
	    	int dept=1525;
		 	if(deptId2 == dept ) {    
		 		qrimgH = Image.getInstance(request.getRealPath("/")+"/images/Print_logos/logoAndAddress.png");
            }else{
            	qrimgH = Image.getInstance(request.getRealPath("/")+ "/images/Print_logos/logoAndAddress.png");
	 	    }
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
			
			Paragraph pa13 = new Paragraph(util.getPhoneNo(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			pa13.setAlignment(Element.ALIGN_CENTER);
			
			PdfPCell n1M1 	= 	new PdfPCell();
			n1M1.setBorder(PdfPCell.NO_BORDER);
			n1M1.addElement(pa);	
			n1M1.addElement(pa11);	
			n1M1.addElement(pa12);
			n1M1.addElement(pa13);
			//tableH.addCell(n1M1);
			PdfPCell n11HHImg1 = new PdfPCell();
	    	n11HHImg1.setBorder(PdfPCell.NO_BORDER);
			tableH.addCell(n11HHImg1);
		    document.add(tableH);
			
			document.add(new Paragraph("\n"));
			String subHeader	=	"Dispensing Sheet";
			Paragraph pForm1			=	new Paragraph(subHeader ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
			pForm1.setAlignment(Paragraph.ALIGN_CENTER);
			document.add(pForm1);
			String subSubHeader	=	"For Inpatient";
			Paragraph pForm2			=	new Paragraph(subSubHeader ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK));
			pForm2.setAlignment(Paragraph.ALIGN_CENTER);
			document.add(pForm2);
			document.add(tableBar);
			document.add(new Paragraph("\n"));
			
			float[] widths={0.24f,0.04f,0.35f,0.24f,0.04f,0.35f};
			PdfPTable table = new PdfPTable(widths);
			table.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table.setWidthPercentage(100);
			
			PdfPCell  a1 = new PdfPCell(new Paragraph("Patient Name" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  a2 = new PdfPCell(new Paragraph(":" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  a3 = new PdfPCell(new Paragraph(""+patientName,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell  a4 = new PdfPCell(new Paragraph("Patient Id" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  a5 = new PdfPCell(new Paragraph(":" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  a6 = new PdfPCell(new Paragraph(""+patientId,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			a1.disableBorderSide(Rectangle.BOX);
			a2.disableBorderSide(Rectangle.BOX);
			a3.disableBorderSide(Rectangle.BOX);
			a4.disableBorderSide(Rectangle.BOX);
			a5.disableBorderSide(Rectangle.BOX);
			a6.disableBorderSide(Rectangle.BOX);
			table.addCell(a1);
			table.addCell(a2);
			table.addCell(a3);
			table.addCell(a4);
			table.addCell(a5);
			table.addCell(a6);
			
			PdfPCell  b1 = new PdfPCell(new Paragraph("Age/Gender" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  b2 = new PdfPCell(new Paragraph(":" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  b3 = new PdfPCell(new Paragraph(""+age+"/"+gender,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell  b4 = new PdfPCell(new Paragraph("Episode Id" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  b5 = new PdfPCell(new Paragraph(":" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  b6 = new PdfPCell(new Paragraph(""+episodeId,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			b1.disableBorderSide(Rectangle.BOX);
			b2.disableBorderSide(Rectangle.BOX);
			b3.disableBorderSide(Rectangle.BOX);
			b4.disableBorderSide(Rectangle.BOX);
			b5.disableBorderSide(Rectangle.BOX);
			b6.disableBorderSide(Rectangle.BOX);
			table.addCell(b1);
			table.addCell(b2);
			table.addCell(b3);
			table.addCell(b4);
			table.addCell(b5);
			table.addCell(b6);
			
			PdfPCell  c1 = new PdfPCell(new Paragraph("Floor/NS" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  c2 = new PdfPCell(new Paragraph(":" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  c3 = new PdfPCell(new Paragraph(""+floorAndNursing,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell  c4 = new PdfPCell(new Paragraph("Room/Bed No." ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  c5 = new PdfPCell(new Paragraph(":" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  c6 = new PdfPCell(new Paragraph(""+roomAndBed,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			c1.disableBorderSide(Rectangle.BOX);
			c2.disableBorderSide(Rectangle.BOX);
			c3.disableBorderSide(Rectangle.BOX);
			c4.disableBorderSide(Rectangle.BOX);
			c5.disableBorderSide(Rectangle.BOX);
			c6.disableBorderSide(Rectangle.BOX);
			table.addCell(c1);
			table.addCell(c2);
			table.addCell(c3);
			table.addCell(c4);
			table.addCell(c5);
			table.addCell(c6);
			
			PdfPCell  d1 = new PdfPCell(new Paragraph("Admission Date" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  d2 = new PdfPCell(new Paragraph(":" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  d3 = new PdfPCell(new Paragraph(""+admDate,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell  d4 = new PdfPCell(new Paragraph("Dispensed Date" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  d5 = new PdfPCell(new Paragraph(":" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  d6 = new PdfPCell(new Paragraph(""+dispDate,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			d1.disableBorderSide(Rectangle.BOX);
			d2.disableBorderSide(Rectangle.BOX);
			d3.disableBorderSide(Rectangle.BOX);
			d4.disableBorderSide(Rectangle.BOX);
			d5.disableBorderSide(Rectangle.BOX);
			d6.disableBorderSide(Rectangle.BOX);
			table.addCell(d1);
			table.addCell(d2);
			table.addCell(d3);
			table.addCell(d4);
			table.addCell(d5);
			table.addCell(d6);
			
			document.add(table);
			document.add(new Paragraph("__________________________________________________________________________"));

			float[] widths1={0.08f,0.2f,0.125f,0.18f,0.125f,0.145f,0.2f,0.2f,0.125f,0.125f,0.130f};
			PdfPTable table1 = new PdfPTable(widths1);
			table1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table1.setWidthPercentage(100);
			PdfPCell  e0 = new PdfPCell(new Paragraph("S.No" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell  e1 = new PdfPCell(new Paragraph("Drug Name" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell  e2 = new PdfPCell(new Paragraph("Route" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell  e3 = new PdfPCell(new Paragraph("Frequency" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell  e4 = new PdfPCell(new Paragraph("Dosage Qty" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell  e5 = new PdfPCell(new Paragraph("Duration" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell  e6 = new PdfPCell(new Paragraph("Batch ID" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell  e7 = new PdfPCell(new Paragraph("Exp Date" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell  e8 = new PdfPCell(new Paragraph("MRP" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell  e9 = new PdfPCell(new Paragraph("Disp Qty" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell  e10 = new PdfPCell(new Paragraph("Amount" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			e0.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e1.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e2.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e3.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e4.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e5.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e6.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e7.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e8.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e9.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e10.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e0.disableBorderSide(Rectangle.BOX);
			e1.disableBorderSide(Rectangle.BOX);
			e2.disableBorderSide(Rectangle.BOX);
			e3.disableBorderSide(Rectangle.BOX);
			e4.disableBorderSide(Rectangle.BOX);
			e5.disableBorderSide(Rectangle.BOX);
			e6.disableBorderSide(Rectangle.BOX);
			e7.disableBorderSide(Rectangle.BOX);
			e8.disableBorderSide(Rectangle.BOX);
			e9.disableBorderSide(Rectangle.BOX);
			e10.disableBorderSide(Rectangle.BOX);
			table1.addCell(e0);
			table1.addCell(e1);
			table1.addCell(e2);
			table1.addCell(e3);
			table1.addCell(e4);
			table1.addCell(e5);
			table1.addCell(e6);
			table1.addCell(e7);
			table1.addCell(e8);
			table1.addCell(e9);
			table1.addCell(e10);
			document.add(table1);
			document.add(new Paragraph("__________________________________________________________________________"));
			
			PdfPTable table3 = new PdfPTable(widths1);
			table3.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table3.setWidthPercentage(100);
			Iterator it = itemList.iterator();
			int i=1;
			while(it.hasNext()){
				PharmacyStockIssueItemTbl vo = (PharmacyStockIssueItemTbl)it.next();
				if(prescribedBy.equals("")){
					if(vo.getEpisodeServiceRenderedTbl()!=null && vo.getEpisodeServiceRenderedTbl().getEmpDetailsTblOnBehalfOrderBy()!=null ){
						if(vo.getEpisodeServiceRenderedTbl().getEmpDetailsTblOnBehalfOrderBy().getMasterTitleTbl()!=null){
							prescribedBy = vo.getEpisodeServiceRenderedTbl().getEmpDetailsTblOnBehalfOrderBy().getMasterTitleTbl().getTitleDesc();
						}
						if(vo.getEpisodeServiceRenderedTbl().getEmpDetailsTblOnBehalfOrderBy().getFirstName()!=null){
							prescribedBy = prescribedBy+" "+vo.getEpisodeServiceRenderedTbl().getEmpDetailsTblOnBehalfOrderBy().getFirstName();
						}
						if(vo.getEpisodeServiceRenderedTbl().getEmpDetailsTblOnBehalfOrderBy().getMiddleName()!=null){
							prescribedBy = prescribedBy+" "+vo.getEpisodeServiceRenderedTbl().getEmpDetailsTblOnBehalfOrderBy().getMiddleName();
						}
						if(vo.getEpisodeServiceRenderedTbl().getEmpDetailsTblOnBehalfOrderBy().getLastName()!=null){
							prescribedBy = prescribedBy+" "+vo.getEpisodeServiceRenderedTbl().getEmpDetailsTblOnBehalfOrderBy().getLastName();
						}
					}
				}
				
				String drugName = "";
				if(vo.getMsMatServiceHeaderSpTbl()!=null){
					drugName = vo.getMsMatServiceHeaderSpTbl().getMaterialDesc();
				}
				PdfPCell f0 =	new PdfPCell(new  Paragraph(""+i,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
				PdfPCell f1 =	new PdfPCell(new  Paragraph(""+drugName,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
				PdfPCell f2 = null;
				if(vo.getEpisodeServiceRenderedTbl().getMasterRouteTbl()!=null){
					f2 =	new PdfPCell(new  Paragraph(""+vo.getEpisodeServiceRenderedTbl().getMasterRouteTbl().getRouteCode(),FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
				}else{
					f2 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
				}
				PdfPCell f3 = null;
				if(vo.getEpisodeServiceRenderedTbl().getDosage()!=null){
					f3 =	new PdfPCell(new  Paragraph(""+vo.getEpisodeServiceRenderedTbl().getDosage(),FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
				}else{
					f3 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
				}
				PdfPCell f4 = null;
				if(vo.getEpisodeServiceRenderedTbl().getDosageQuantity()!=null){
					f4 =	new PdfPCell(new  Paragraph(""+vo.getEpisodeServiceRenderedTbl().getDosageQuantity(),FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
				}else{
					f4 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
				}
				PdfPCell f5 = null;
				if(vo.getEpisodeServiceRenderedTbl().getPharmacyDuration()!=null && vo.getEpisodeServiceRenderedTbl().getDurationUom()!=null){
					f5 =	new PdfPCell(new  Paragraph(""+vo.getEpisodeServiceRenderedTbl().getPharmacyDuration()+" "+vo.getEpisodeServiceRenderedTbl().getDurationUom(),FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
				}else{
					f5 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
				}
				PdfPCell f6 = null;
				if(vo.getBatchNo()!=null){
					f6 =	new PdfPCell(new  Paragraph(""+vo.getBatchNo(),FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
				}else{
					f6 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
				}
				PdfPCell f7 = null;
				if(vo.getExpDate()!=null){
					f7 =	new PdfPCell(new  Paragraph(""+sdf2.format(vo.getExpDate()),FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
				}else{
					f7 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
				}
				PdfPCell f8 = null;
				if(vo.getMrp()!=null){
					f8 =	new PdfPCell(new  Paragraph(""+df.format(vo.getMrp()),FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
				}else{
					f8 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
				}
				PdfPCell f9 = null;
				if(vo.getConfirmQuantity()!=null){
					f9 =	new PdfPCell(new  Paragraph(""+vo.getConfirmQuantity(),FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
				}else{
					f9 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
				}
				PdfPCell f10 = null;
				if(vo.getAmount()!=null){
					f10 =	new PdfPCell(new  Paragraph(""+df.format(vo.getAmount()),FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
				}else{
					f10 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
				}
				f0.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				f1.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				f2.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				f3.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				f4.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				f5.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				f6.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				f7.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				f8.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				f9.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				f10.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				f0.disableBorderSide(Rectangle.BOX);
				f1.disableBorderSide(Rectangle.BOX);
				f2.disableBorderSide(Rectangle.BOX);
				f3.disableBorderSide(Rectangle.BOX);
				f4.disableBorderSide(Rectangle.BOX);
				f5.disableBorderSide(Rectangle.BOX);
				f6.disableBorderSide(Rectangle.BOX);
				f7.disableBorderSide(Rectangle.BOX);
				f8.disableBorderSide(Rectangle.BOX);
				f9.disableBorderSide(Rectangle.BOX);
				f10.disableBorderSide(Rectangle.BOX);
				table3.addCell(f0);
				table3.addCell(f1);
				table3.addCell(f2);
				table3.addCell(f3);
				table3.addCell(f4);
				table3.addCell(f5);
				table3.addCell(f6);
				table3.addCell(f7);
				table3.addCell(f8);
				table3.addCell(f9);
				table3.addCell(f10);
				i++;
			}
			document.add(table3);
			document.add(new Paragraph("__________________________________________________________________________"));
			
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			float[] widths2={0.20f,0.35f,0.20f,0.35f};
			PdfPTable table2 = new PdfPTable(widths2);
			table2.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table2.setWidthPercentage(100);
			
			PdfPCell  g1 = new PdfPCell(new Paragraph("Prescribed By :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  g2 = new PdfPCell(new Paragraph(""+prescribedBy,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  g3 = new PdfPCell(new Paragraph("Dispensed By :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  g4 = new PdfPCell(new Paragraph(""+dispBy,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			g1.disableBorderSide(Rectangle.BOX);
			g2.disableBorderSide(Rectangle.BOX);
			g3.disableBorderSide(Rectangle.BOX);
			g4.disableBorderSide(Rectangle.BOX);
			table2.addCell(g1);
			table2.addCell(g2);
			table2.addCell(g3);
			table2.addCell(g4);
			document.add(table2);
			
			document.close();
			
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.equals(e);
		}
		return stockIssueId;
	}
	
	public String reprintForIPDPharmacyStockIssue(String patientId,String stockIssueId,String episodeId,ArrayList itemList,Date dispensedDate,String dispensedBy,Integer printCount,String path,String EmpCode,String empId){
		long serverTime 					=	System.currentTimeMillis(); // Get current server time.
		java.util.Date resultdate 			=	new java.util.Date(serverTime);
		SimpleDateFormat sdf	=	new SimpleDateFormat(util.getDateFormat());
		SimpleDateFormat sd	=	new SimpleDateFormat("dd/MM/yyyy");
		SimpleDateFormat sdf1	=	new SimpleDateFormat("dd/MM/yyyy HH:mm");
		DecimalFormat df     	= 	new DecimalFormat("#0.00");
		BookBedTbl	bookBed		=	null;
		Random random = new Random();
		int random4Digits = random.nextInt(9000)+1000;
		try{
			String patientName = "";
			String age = "";
			String roomAndBed = "";
			String floorAndNursing = "";
			String admDate = "";
			String dispDate = "";
			String prescribedBy = "";
			String dispBy="";
			int deptId2					= 0;
			byte[] barcode1;
            String barCodeConvert =null;
			if(dispensedBy!=null){
				dispBy = dispensedBy;
			}
			
			if(patientId!=null && !patientId.equals("")){
				bookBed = (BookBedTbl)util.getObjectWithTwoConditions("BookBedTbl", "patientDetailsTbl.patientId", patientId, "episodeDetailsTbl.episodeId", episodeId);
				if(bookBed!=null && bookBed.getPatientDetailsTbl()!=null){
					patientName = util.getPatientFullName(bookBed.getPatientDetailsTbl());
					if(bookBed.getPatientDetailsTbl().getDob()!=null){
						age = util.convertDatetoAge(sdf.format(bookBed.getPatientDetailsTbl().getDob()));
					}
				}
				if(bookBed!=null && bookBed.getMasterRateTypeTbl()!=null){
					roomAndBed = bookBed.getMasterRateTypeTbl().getRateTypeDesc();
				}
				if(bookBed!=null && bookBed.getMasterBedTbl()!=null){
					roomAndBed = roomAndBed+"/"+bookBed.getMasterBedTbl().getBedName();
				}
				if(bookBed!=null && bookBed.getMasterBedTbl()!=null && bookBed.getMasterBedTbl().getNursingCategoryTbl()!=null && bookBed.getMasterBedTbl().getNursingCategoryTbl().getMasterFloorTbl()!=null){
					floorAndNursing = bookBed.getMasterBedTbl().getNursingCategoryTbl().getMasterFloorTbl().getFloorDesc();
				}
				if(bookBed!=null && bookBed.getMasterBedTbl()!=null && bookBed.getMasterBedTbl().getNursingCategoryTbl()!=null && bookBed.getMasterBedTbl().getNursingCategoryTbl().getMasterNursingStationTbl()!=null){
					floorAndNursing = floorAndNursing+"/"+bookBed.getMasterBedTbl().getNursingCategoryTbl().getMasterNursingStationTbl().getNursingStationDesc();
				}
				if(bookBed!=null && bookBed.getEpisodeDetailsTbl()!=null){
					admDate = sd.format(bookBed.getEpisodeDetailsTbl().getGeneratedDate());
				}
				dispDate = sdf1.format(dispensedDate);
			}
			updatePrintCount(stockIssueId,printCount+1);
			//pdf code
			com.lowagie.text.Document document 		=	 new com.lowagie.text.Document(PageSize.A4, 50, 50, 30, 30);
			String str 				=	 path;
			str 					=	 str+"/Prints/Pharmacy"+random4Digits+stockIssueId+".pdf";
			PdfWriter.getInstance(document,new FileOutputStream(str));
			document.open();
			
			//Added for barcode by srikar
			 //barcode start here 
          float[] widthBar={1f};
                  PdfPTable tableBar = new PdfPTable(widthBar);
                  tableBar.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
                  tableBar.setWidthPercentage(100);
					EpisodeDetailsTbl episodeDetailsTbl =(EpisodeDetailsTbl)util.getObjectWithTwoConditions("EpisodeDetailsTbl", "episodeId", episodeId, "patientDetailsTbl.patientId", patientId);
					if(episodeDetailsTbl!=null){
						 if(deptId2!=0){
			      				deptId2=episodeDetailsTbl.getMasterDepartmentTbl().getDeptId();
			      				}
					}
                  if(episodeDetailsTbl.getPatientDetailsTbl().getBarcode()!=null && !episodeDetailsTbl.getPatientDetailsTbl().getBarcode().equals("")){			
      				 barcode1=Base64.encodeBase64(episodeDetailsTbl.getPatientDetailsTbl().getBarcode());
                       barCodeConvert = new String(barcode1); 
      			
                   byte[] imgCodeDecode = Base64.decodeBase64(barCodeConvert.getBytes()); 
                  Image barCodeImage =Image.getInstance(imgCodeDecode);
                  barCodeImage.scaleToFit(150, 100);
                  PdfPCell  tableBar1  =new PdfPCell(barCodeImage);
                  tableBar1.setFixedHeight(25);
  				tableBar1.setPaddingTop(2);
  				tableBar1.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
  				tableBar1.disableBorderSide(Rectangle.BOX);
  				tableBar.addCell(tableBar1);
                  PdfPCell  tableBar2  =new PdfPCell(new Paragraph(patientId,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
                 tableBar2.disableBorderSide(Rectangle.BOX);
  				tableBar2.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
  				tableBar2.setPaddingTop(0);
  				tableBar2.setPaddingRight(60);
  				tableBar.addCell(tableBar2);
  				 }
                 // document.add(tableBar);
              //barcode end here
			
			// logo and address by Rahiman 
			 float[] widthsH={1f};
       	        PdfPTable tableH = new PdfPTable(widthsH);
       	        tableH.getDefaultCell().setBorder(Rectangle.BOX);
       	        tableH.setWidthPercentage(105);
	    	Image qrimgH;
	    	int dept=1525;
		 	if(deptId2 == dept ) {    
		 		qrimgH = Image.getInstance(path+"/images/Print_logos/logoAndAddress.png");
            }else{
            	qrimgH = Image.getInstance(path+"/images/Print_logos/logoAndAddress.png");
	 	    }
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
			
			Paragraph pa13 = new Paragraph(util.getPhoneNo(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			pa13.setAlignment(Element.ALIGN_CENTER);
			
			PdfPCell n1M1 	= 	new PdfPCell();
			n1M1.setBorder(PdfPCell.NO_BORDER);
			n1M1.addElement(pa);	
			n1M1.addElement(pa11);	
			n1M1.addElement(pa12);
			n1M1.addElement(pa13);
			//tableH.addCell(n1M1);
			PdfPCell n11HHImg1 = new PdfPCell();
	    	n11HHImg1.setBorder(PdfPCell.NO_BORDER);
			tableH.addCell(n11HHImg1);
		    document.add(tableH);
		    
			
			document.add(new Paragraph("\n"));
			float[] widths={0.24f,0.04f,0.35f,0.24f,0.04f,0.35f};
			PdfPTable table = new PdfPTable(widths);
			table.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table.setWidthPercentage(100);
			
			PdfPCell  a1 = new PdfPCell(new Paragraph("Patient Name" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  a2 = new PdfPCell(new Paragraph(":" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  a3 = new PdfPCell(new Paragraph(""+patientName,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell  a4 = new PdfPCell(new Paragraph("Patient Id" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  a5 = new PdfPCell(new Paragraph(":" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  a6 = new PdfPCell(new Paragraph(""+patientId,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			a1.disableBorderSide(Rectangle.BOX);
			a2.disableBorderSide(Rectangle.BOX);
			a3.disableBorderSide(Rectangle.BOX);
			a4.disableBorderSide(Rectangle.BOX);
			a5.disableBorderSide(Rectangle.BOX);
			a6.disableBorderSide(Rectangle.BOX);
			table.addCell(a1);
			table.addCell(a2);
			table.addCell(a3);
			table.addCell(a4);
			table.addCell(a5);
			table.addCell(a6);
			
			PdfPCell  b1 = new PdfPCell(new Paragraph("Age" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  b2 = new PdfPCell(new Paragraph(":" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  b3 = new PdfPCell(new Paragraph(""+age,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell  b4 = new PdfPCell(new Paragraph("Episode Id" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  b5 = new PdfPCell(new Paragraph(":" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  b6 = new PdfPCell(new Paragraph(""+episodeId,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			b1.disableBorderSide(Rectangle.BOX);
			b2.disableBorderSide(Rectangle.BOX);
			b3.disableBorderSide(Rectangle.BOX);
			b4.disableBorderSide(Rectangle.BOX);
			b5.disableBorderSide(Rectangle.BOX);
			b6.disableBorderSide(Rectangle.BOX);
			table.addCell(b1);
			table.addCell(b2);
			table.addCell(b3);
			table.addCell(b4);
			table.addCell(b5);
			table.addCell(b6);
			
			PdfPCell  c1 = new PdfPCell(new Paragraph("Floor/NS" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  c2 = new PdfPCell(new Paragraph(":" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  c3 = new PdfPCell(new Paragraph(""+floorAndNursing,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell  c4 = new PdfPCell(new Paragraph("Room/Bed No." ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  c5 = new PdfPCell(new Paragraph(":" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  c6 = new PdfPCell(new Paragraph(""+roomAndBed,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			c1.disableBorderSide(Rectangle.BOX);
			c2.disableBorderSide(Rectangle.BOX);
			c3.disableBorderSide(Rectangle.BOX);
			c4.disableBorderSide(Rectangle.BOX);
			c5.disableBorderSide(Rectangle.BOX);
			c6.disableBorderSide(Rectangle.BOX);
			table.addCell(c1);
			table.addCell(c2);
			table.addCell(c3);
			table.addCell(c4);
			table.addCell(c5);
			table.addCell(c6);
			
			PdfPCell  d1 = new PdfPCell(new Paragraph("Admission Date" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  d2 = new PdfPCell(new Paragraph(":" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  d3 = new PdfPCell(new Paragraph(""+admDate,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell  d4 = new PdfPCell(new Paragraph("Dispensed Date" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  d5 = new PdfPCell(new Paragraph(":" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  d6 = new PdfPCell(new Paragraph(""+dispDate,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			d1.disableBorderSide(Rectangle.BOX);
			d2.disableBorderSide(Rectangle.BOX);
			d3.disableBorderSide(Rectangle.BOX);
			d4.disableBorderSide(Rectangle.BOX);
			d5.disableBorderSide(Rectangle.BOX);
			d6.disableBorderSide(Rectangle.BOX);
			table.addCell(d1);
			table.addCell(d2);
			table.addCell(d3);
			table.addCell(d4);
			table.addCell(d5);
			table.addCell(d6);
			
			document.add(table);
			 document.add(tableBar);
			document.add(new Paragraph("__________________________________________________________________________"));

			float[] widths1={0.08f,0.2f,0.125f,0.18f,0.125f,0.145f,0.2f,0.2f,0.125f,0.125f,0.130f};
			PdfPTable table1 = new PdfPTable(widths1);
			table1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table1.setWidthPercentage(100);
			PdfPCell  e0 = new PdfPCell(new Paragraph("S.No" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell  e1 = new PdfPCell(new Paragraph("Drug Name" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell  e2 = new PdfPCell(new Paragraph("Route" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell  e3 = new PdfPCell(new Paragraph("Frequency" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell  e4 = new PdfPCell(new Paragraph("Dosage Qty" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell  e5 = new PdfPCell(new Paragraph("Duration" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell  e6 = new PdfPCell(new Paragraph("Batch ID" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell  e7 = new PdfPCell(new Paragraph("Exp Date" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell  e8 = new PdfPCell(new Paragraph("MRP" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell  e9 = new PdfPCell(new Paragraph("Disp Qty" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell  e10 = new PdfPCell(new Paragraph("Amount" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			e0.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e1.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e2.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e3.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e4.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e5.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e6.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e7.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e8.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e9.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e10.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e0.disableBorderSide(Rectangle.BOX);
			e1.disableBorderSide(Rectangle.BOX);
			e2.disableBorderSide(Rectangle.BOX);
			e3.disableBorderSide(Rectangle.BOX);
			e4.disableBorderSide(Rectangle.BOX);
			e5.disableBorderSide(Rectangle.BOX);
			e6.disableBorderSide(Rectangle.BOX);
			e7.disableBorderSide(Rectangle.BOX);
			e8.disableBorderSide(Rectangle.BOX);
			e9.disableBorderSide(Rectangle.BOX);
			e10.disableBorderSide(Rectangle.BOX);
			table1.addCell(e0);
			table1.addCell(e1);
			table1.addCell(e2);
			table1.addCell(e3);
			table1.addCell(e4);
			table1.addCell(e5);
			table1.addCell(e6);
			table1.addCell(e7);
			table1.addCell(e8);
			table1.addCell(e9);
			table1.addCell(e10);
			document.add(table1);
			document.add(new Paragraph("__________________________________________________________________________"));
			
			PdfPTable table3 = new PdfPTable(widths1);
			table3.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table3.setWidthPercentage(100);
			Iterator it = itemList.iterator();
			int i=1;
			while(it.hasNext()){
				PharmacyStockIssueItemTbl vo = (PharmacyStockIssueItemTbl)it.next();
				if(prescribedBy.equals("")){
					if(vo.getEpisodeServiceRenderedTbl()!=null && vo.getEpisodeServiceRenderedTbl().getEmpDetailsTblOnBehalfOrderBy()!=null ){
						if(vo.getEpisodeServiceRenderedTbl().getEmpDetailsTblOnBehalfOrderBy().getMasterTitleTbl()!=null){
							prescribedBy = vo.getEpisodeServiceRenderedTbl().getEmpDetailsTblOnBehalfOrderBy().getMasterTitleTbl().getTitleDesc();
						}
						if(vo.getEpisodeServiceRenderedTbl().getEmpDetailsTblOnBehalfOrderBy().getFirstName()!=null){
							prescribedBy = prescribedBy+" "+vo.getEpisodeServiceRenderedTbl().getEmpDetailsTblOnBehalfOrderBy().getFirstName();
						}
						if(vo.getEpisodeServiceRenderedTbl().getEmpDetailsTblOnBehalfOrderBy().getMiddleName()!=null){
							prescribedBy = prescribedBy+" "+vo.getEpisodeServiceRenderedTbl().getEmpDetailsTblOnBehalfOrderBy().getMiddleName();
						}
						if(vo.getEpisodeServiceRenderedTbl().getEmpDetailsTblOnBehalfOrderBy().getLastName()!=null){
							prescribedBy = prescribedBy+" "+vo.getEpisodeServiceRenderedTbl().getEmpDetailsTblOnBehalfOrderBy().getLastName();
						}
					}
				}
				String drugName = "";
				if(vo.getMsMatServiceHeaderSpTbl()!=null){
					drugName = vo.getMsMatServiceHeaderSpTbl().getMaterialDesc();
				}
				PdfPCell f0 =	new PdfPCell(new  Paragraph(""+i,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
				PdfPCell f1 =	new PdfPCell(new  Paragraph(""+drugName,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			
				PdfPCell f2 = null;
				if(vo.getEpisodeServiceRenderedTbl()!=null && vo.getEpisodeServiceRenderedTbl().getMasterRouteTbl()!=null){
					f2 =	new PdfPCell(new  Paragraph(""+vo.getEpisodeServiceRenderedTbl().getMasterRouteTbl().getRouteCode(),FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
				}else{
					f2 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
				}
				PdfPCell f3 = null;
				if(vo.getEpisodeServiceRenderedTbl()!=null && vo.getEpisodeServiceRenderedTbl().getDosage()!=null){
					f3 =	new PdfPCell(new  Paragraph(""+vo.getEpisodeServiceRenderedTbl().getDosage(),FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
				}else{
					f3 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
				}
				PdfPCell f4 = null;
				if(vo.getEpisodeServiceRenderedTbl()!=null && vo.getEpisodeServiceRenderedTbl().getDosageQuantity()!=null){
					f4 =	new PdfPCell(new  Paragraph(""+vo.getEpisodeServiceRenderedTbl().getDosageQuantity(),FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
				}else{
					f4 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
				}
				PdfPCell f5 = null;
				if(vo.getEpisodeServiceRenderedTbl()!=null && vo.getEpisodeServiceRenderedTbl().getPharmacyDuration()!=null && vo.getEpisodeServiceRenderedTbl().getDurationUom()!=null){
					f5 =	new PdfPCell(new  Paragraph(""+vo.getEpisodeServiceRenderedTbl().getPharmacyDuration()+" "+vo.getEpisodeServiceRenderedTbl().getDurationUom(),FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
				}else{
					f5 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
				}
				PdfPCell f6 = null;
				if(vo.getBatchNo()!=null){
					f6 =	new PdfPCell(new  Paragraph(""+vo.getBatchNo(),FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
				}else{
					f6 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
				}
				PdfPCell f7 = null;
				if(vo.getExpDate()!=null){
					f7 =	new PdfPCell(new  Paragraph(""+sd.format(vo.getExpDate()),FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
				}else{
					f7 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
				}
				PdfPCell f8 = null;
				if(vo.getMrp()!=null){
					f8 =	new PdfPCell(new  Paragraph(""+df.format(vo.getMrp()),FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
				}else{
					f8 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
				}
				PdfPCell f9 = null;
				if(vo.getConfirmQuantity()!=null){
					f9 =	new PdfPCell(new  Paragraph(""+vo.getConfirmQuantity(),FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
				}else{
					f9 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
				}
				PdfPCell f10 = null;
				if(vo.getAmount()!=null){
					f10 =	new PdfPCell(new  Paragraph(""+df.format(vo.getAmount()),FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
				}else{
					f10 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
				}
				f0.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				f1.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				f2.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				f3.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				f4.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				f5.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				f6.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				f7.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				f8.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				f9.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				f10.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				f0.disableBorderSide(Rectangle.BOX);
				f1.disableBorderSide(Rectangle.BOX);
				f2.disableBorderSide(Rectangle.BOX);
				f3.disableBorderSide(Rectangle.BOX);
				f4.disableBorderSide(Rectangle.BOX);
				f5.disableBorderSide(Rectangle.BOX);
				f6.disableBorderSide(Rectangle.BOX);
				f7.disableBorderSide(Rectangle.BOX);
				f8.disableBorderSide(Rectangle.BOX);
				f9.disableBorderSide(Rectangle.BOX);
				f10.disableBorderSide(Rectangle.BOX);
				table3.addCell(f0);
				table3.addCell(f1);
				table3.addCell(f2);
				table3.addCell(f3);
				table3.addCell(f4);
				table3.addCell(f5);
				table3.addCell(f6);
				table3.addCell(f7);
				table3.addCell(f8);
				table3.addCell(f9);
				table3.addCell(f10);
				i++;
			}
			document.add(table3);
			document.add(new Paragraph("__________________________________________________________________________"));
			document.add(new Paragraph("\n"));
			float[] widths2={0.20f,0.35f,0.20f,0.35f};
			PdfPTable table2 = new PdfPTable(widths2);
			table2.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table2.setWidthPercentage(100);
			
			PdfPCell  g1 = new PdfPCell(new Paragraph("Prescribed By :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  g2 = new PdfPCell(new Paragraph(""+prescribedBy,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  g3 = new PdfPCell(new Paragraph("" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  g4 = new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			g1.disableBorderSide(Rectangle.BOX);
			g2.disableBorderSide(Rectangle.BOX);
			g3.disableBorderSide(Rectangle.BOX);
			g4.disableBorderSide(Rectangle.BOX);
			table2.addCell(g1);
			table2.addCell(g2);
			table2.addCell(g3);
			table2.addCell(g4);
			document.add(table2);
			float[] widths4={0.15f,0.35f,0.20f,0.30f};
	        PdfPTable table4 = new PdfPTable(widths4);
	        table4.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
	        table4.setWidthPercentage(100);
			
			Paragraph p11 = new  Paragraph("Printed By" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph p12 = new  Paragraph(" "+EmpCode,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph p13 = new  Paragraph("Generated By",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph p14 = new  Paragraph(" "+dispBy,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			p11.setAlignment(Paragraph.ALIGN_RIGHT);
			p12.setAlignment(Paragraph.ALIGN_LEFT);
			p13.setAlignment(Paragraph.ALIGN_RIGHT);
			p14.setAlignment(Paragraph.ALIGN_LEFT);
			table4.addCell(p11);
			table4.addCell(p12);
			table4.addCell(p13);
			table4.addCell(p14);
			Paragraph n11 = 	new	 Paragraph("Printed Date" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph n12 =	new  Paragraph(" "+sdf1.format(resultdate),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph n13 =	new  Paragraph("Generated Date",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph n14 =	new  Paragraph(" "+sdf1.format(dispensedDate),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			n11.setAlignment(Paragraph.ALIGN_RIGHT);
			n12.setAlignment(Paragraph.ALIGN_LEFT);
			n13.setAlignment(Paragraph.ALIGN_RIGHT);
			n14.setAlignment(Paragraph.ALIGN_LEFT);
			table4.addCell(n11);
			table4.addCell(n12);
			table4.addCell(n13);
			table4.addCell(n14);
			document.add(table4);
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			Paragraph e44 =	new  Paragraph("Duplicate Copy No."+printCount,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK));
			e44.setAlignment(Paragraph.ALIGN_RIGHT);
			document.add(e44);
			document.close();
			
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.equals(e);
		}
		return random4Digits+stockIssueId;
	}
	public String reprintForIPDPharmacyStockIssue1(String patientId,String stockIssueId,String episodeId,ArrayList itemList,Date dispensedDate,String dispensedBy,Integer printCount,String path,String EmpCode,String empId){
		long serverTime 					=	System.currentTimeMillis(); // Get current server time.
		java.util.Date resultdate 			=	new java.util.Date(serverTime);
		SimpleDateFormat sdf	=	new SimpleDateFormat(util.getDateFormat());
		SimpleDateFormat sd	=	new SimpleDateFormat("dd/MM/yyyy");
		SimpleDateFormat sdf1	=	new SimpleDateFormat("dd/MM/yyyy HH:mm");
		DecimalFormat df     	= 	new DecimalFormat("#0.00");
		BookBedTbl	bookBed		=	null;
		Random random = new Random();
		int random4Digits = random.nextInt(9000)+1000;
		try{
			String patientName = "";
			String age = "";
			String roomAndBed = "";
			String floorAndNursing = "";
			String admDate = "";
			String dispDate = "";
			String prescribedBy = "";
			String dispBy="";
			int deptId2					= 0;
			byte[] barcode1;
	        String barCodeConvert =null;
			if(dispensedBy!=null){
				dispBy = dispensedBy;
			}
			if(patientId!=null && !patientId.equals("")){
				bookBed = (BookBedTbl)util.getObjectWithTwoConditions("BookBedTbl", "patientDetailsTbl.patientId", patientId, "episodeDetailsTbl.episodeId", episodeId);
				if(bookBed.getPatientDetailsTbl()!=null){
					patientName = util.getPatientFullName(bookBed.getPatientDetailsTbl());
					if(bookBed.getPatientDetailsTbl().getDob()!=null){
						age = util.convertDatetoAge(sdf.format(bookBed.getPatientDetailsTbl().getDob()));
					}
				}
				if(bookBed.getMasterRateTypeTbl()!=null){
					roomAndBed = bookBed.getMasterRateTypeTbl().getRateTypeDesc();
				}
				if(bookBed.getMasterBedTbl()!=null){
					roomAndBed = roomAndBed+"/"+bookBed.getMasterBedTbl().getBedName();
				}
				if(bookBed.getMasterBedTbl()!=null && bookBed.getMasterBedTbl().getNursingCategoryTbl()!=null && bookBed.getMasterBedTbl().getNursingCategoryTbl().getMasterFloorTbl()!=null){
					floorAndNursing = bookBed.getMasterBedTbl().getNursingCategoryTbl().getMasterFloorTbl().getFloorDesc();
				}
				if(bookBed.getMasterBedTbl()!=null && bookBed.getMasterBedTbl().getNursingCategoryTbl()!=null && bookBed.getMasterBedTbl().getNursingCategoryTbl().getMasterNursingStationTbl()!=null){
					floorAndNursing = floorAndNursing+"/"+bookBed.getMasterBedTbl().getNursingCategoryTbl().getMasterNursingStationTbl().getNursingStationDesc();
				}
				if(bookBed.getEpisodeDetailsTbl()!=null){
					admDate = sd.format(bookBed.getEpisodeDetailsTbl().getGeneratedDate());
				}
				dispDate = sdf1.format(dispensedDate);
			}
			updatePrintCount(stockIssueId,printCount+1);
			//pdf code
			com.lowagie.text.Document document 		=	 new com.lowagie.text.Document(PageSize.A4, 50, 50, 30, 30);
			String str 				=	 path;
			//str 					=	 str+"/Prints/"+random4Digits+"Pharmacy"+stockIssueId+".pdf";
			str 					=	 str+"/Prints/Pharmacy"+random4Digits+stockIssueId+".pdf";
			PdfWriter.getInstance(document,new FileOutputStream(str));
			document.open();
			  EpisodeDetailsTbl episodeDetailsTbl =(EpisodeDetailsTbl)util.getObjectWithTwoConditions("EpisodeDetailsTbl", "episodeId", episodeId, "patientDetailsTbl.patientId", patientId);
			    if(episodeDetailsTbl!=null){
			    	 if(deptId2!=0){
		      				deptId2=episodeDetailsTbl.getMasterDepartmentTbl().getDeptId();
		      				}
			    	 empId=episodeDetailsTbl.getEmpDetailsTbl().getEmpCode();
				}
			  //Added for barcode by srikar
				 //barcode start here 
	           float[] widthBar={1f};
	                   PdfPTable tableBar = new PdfPTable(widthBar);
	                   tableBar.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
	                   tableBar.setWidthPercentage(100);
	                   if(episodeDetailsTbl.getPatientDetailsTbl().getBarcode()!=null && !episodeDetailsTbl.getPatientDetailsTbl().getBarcode().equals("")){			
	       				 barcode1=Base64.encodeBase64(episodeDetailsTbl.getPatientDetailsTbl().getBarcode());
	                        barCodeConvert = new String(barcode1); 
	       			
	                    byte[] imgCodeDecode = Base64.decodeBase64(barCodeConvert.getBytes()); 
	                   Image barCodeImage =Image.getInstance(imgCodeDecode);
	                   barCodeImage.scaleToFit(150, 100);
	                   PdfPCell  tableBar1  =new PdfPCell(barCodeImage);
	                   tableBar1.setFixedHeight(25);
	   				tableBar1.setPaddingTop(2);
	   				tableBar1.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
	   				tableBar1.disableBorderSide(Rectangle.BOX);
	   				tableBar.addCell(tableBar1);
	                   PdfPCell  tableBar2  =new PdfPCell(new Paragraph(patientId,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
	                  tableBar2.disableBorderSide(Rectangle.BOX);
	   				tableBar2.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
	   				tableBar2.setPaddingTop(0);
	   				tableBar2.setPaddingRight(60);
	   				
	   				tableBar.addCell(tableBar2);
	                   }
	               //barcode end here
			//for reprint bill of pharmacy return by kapil
			// logo and address by Rahiman 
			 float[] widthsH={1f};
       	        PdfPTable tableH = new PdfPTable(widthsH);
       	        tableH.getDefaultCell().setBorder(Rectangle.BOX);
       	        tableH.setWidthPercentage(105);
       	    	Image qrimgH;
       			qrimgH = Image.getInstance(path+"/images/Print_logos/logoAndAddress.png");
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
			
			Paragraph pa13 = new Paragraph(util.getPhoneNo(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			pa13.setAlignment(Element.ALIGN_CENTER);
			
			PdfPCell n1M1 	= 	new PdfPCell();
			n1M1.setBorder(PdfPCell.NO_BORDER);
			n1M1.addElement(pa);	
			n1M1.addElement(pa11);	
			n1M1.addElement(pa12);
			n1M1.addElement(pa13);
			//tableH.addCell(n1M1);
			PdfPCell n11HHImg1 = new PdfPCell();
	    	n11HHImg1.setBorder(PdfPCell.NO_BORDER);
			tableH.addCell(n11HHImg1);
			
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			
			float[] widths={0.24f,0.04f,0.35f,0.24f,0.04f,0.35f};
			PdfPTable table = new PdfPTable(widths);
			table.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table.setWidthPercentage(100);
			
			PdfPCell  a1 = new PdfPCell(new Paragraph("Patient Name" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  a2 = new PdfPCell(new Paragraph(":" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  a3 = new PdfPCell(new Paragraph(""+patientName,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell  a4 = new PdfPCell(new Paragraph("Patient Id" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  a5 = new PdfPCell(new Paragraph(":" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  a6 = new PdfPCell(new Paragraph(""+patientId,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			a1.disableBorderSide(Rectangle.BOX);
			a2.disableBorderSide(Rectangle.BOX);
			a3.disableBorderSide(Rectangle.BOX);
			a4.disableBorderSide(Rectangle.BOX);
			a5.disableBorderSide(Rectangle.BOX);
			a6.disableBorderSide(Rectangle.BOX);
			table.addCell(a1);
			table.addCell(a2);
			table.addCell(a3);
			table.addCell(a4);
			table.addCell(a5);
			table.addCell(a6);
			
			PdfPCell  b1 = new PdfPCell(new Paragraph("Age" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  b2 = new PdfPCell(new Paragraph(":" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  b3 = new PdfPCell(new Paragraph(""+age,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell  b4 = new PdfPCell(new Paragraph("Episode Id" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  b5 = new PdfPCell(new Paragraph(":" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  b6 = new PdfPCell(new Paragraph(""+episodeId,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			b1.disableBorderSide(Rectangle.BOX);
			b2.disableBorderSide(Rectangle.BOX);
			b3.disableBorderSide(Rectangle.BOX);
			b4.disableBorderSide(Rectangle.BOX);
			b5.disableBorderSide(Rectangle.BOX);
			b6.disableBorderSide(Rectangle.BOX);
			table.addCell(b1);
			table.addCell(b2);
			table.addCell(b3);
			table.addCell(b4);
			table.addCell(b5);
			table.addCell(b6);
			
			PdfPCell  c1 = new PdfPCell(new Paragraph("Floor/NS" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  c2 = new PdfPCell(new Paragraph(":" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  c3 = new PdfPCell(new Paragraph(""+floorAndNursing,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell  c4 = new PdfPCell(new Paragraph("Room/Bed No." ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  c5 = new PdfPCell(new Paragraph(":" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  c6 = new PdfPCell(new Paragraph(""+roomAndBed,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			c1.disableBorderSide(Rectangle.BOX);
			c2.disableBorderSide(Rectangle.BOX);
			c3.disableBorderSide(Rectangle.BOX);
			c4.disableBorderSide(Rectangle.BOX);
			c5.disableBorderSide(Rectangle.BOX);
			c6.disableBorderSide(Rectangle.BOX);
			table.addCell(c1);
			table.addCell(c2);
			table.addCell(c3);
			table.addCell(c4);
			table.addCell(c5);
			table.addCell(c6);
			
			PdfPCell  d1 = new PdfPCell(new Paragraph("Admission Date" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  d2 = new PdfPCell(new Paragraph(":" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  d3 = new PdfPCell(new Paragraph(""+admDate,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell  d4 = new PdfPCell(new Paragraph("Dispensed Date" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  d5 = new PdfPCell(new Paragraph(":" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  d6 = new PdfPCell(new Paragraph(""+dispDate,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			d1.disableBorderSide(Rectangle.BOX);
			d2.disableBorderSide(Rectangle.BOX);
			d3.disableBorderSide(Rectangle.BOX);
			d4.disableBorderSide(Rectangle.BOX);
			d5.disableBorderSide(Rectangle.BOX);
			d6.disableBorderSide(Rectangle.BOX);
			table.addCell(d1);
			table.addCell(d2);
			table.addCell(d3);
			table.addCell(d4);
			table.addCell(d5);
			table.addCell(d6);
			
			document.add(table);
			document.add(new Paragraph("__________________________________________________________________________"));

			float[] widths1={0.08f,0.2f,0.125f,0.18f,0.125f,0.145f,0.2f,0.2f,0.125f,0.125f,0.130f};
			PdfPTable table1 = new PdfPTable(widths1);
			table1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table1.setWidthPercentage(100);
			PdfPCell  e0 = new PdfPCell(new Paragraph("S.No" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell  e1 = new PdfPCell(new Paragraph("Drug Name" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell  e2 = new PdfPCell(new Paragraph("Route" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell  e3 = new PdfPCell(new Paragraph("Frequency" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell  e4 = new PdfPCell(new Paragraph("Dosage Qty" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell  e5 = new PdfPCell(new Paragraph("Duration" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell  e6 = new PdfPCell(new Paragraph("Batch ID" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell  e7 = new PdfPCell(new Paragraph("Exp Date" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell  e8 = new PdfPCell(new Paragraph("MRP" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell  e9 = new PdfPCell(new Paragraph("Disp Qty" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell  e10 = new PdfPCell(new Paragraph("Amount" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			e0.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e1.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e2.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e3.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e4.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e5.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e6.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e7.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e8.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e9.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e10.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e0.disableBorderSide(Rectangle.BOX);
			e1.disableBorderSide(Rectangle.BOX);
			e2.disableBorderSide(Rectangle.BOX);
			e3.disableBorderSide(Rectangle.BOX);
			e4.disableBorderSide(Rectangle.BOX);
			e5.disableBorderSide(Rectangle.BOX);
			e6.disableBorderSide(Rectangle.BOX);
			e7.disableBorderSide(Rectangle.BOX);
			e8.disableBorderSide(Rectangle.BOX);
			e9.disableBorderSide(Rectangle.BOX);
			e10.disableBorderSide(Rectangle.BOX);
			table1.addCell(e0);
			table1.addCell(e1);
			table1.addCell(e2);
			table1.addCell(e3);
			table1.addCell(e4);
			table1.addCell(e5);
			table1.addCell(e6);
			table1.addCell(e7);
			table1.addCell(e8);
			table1.addCell(e9);
			table1.addCell(e10);
			document.add(table1);
			document.add(new Paragraph("__________________________________________________________________________"));
			
			PdfPTable table3 = new PdfPTable(widths1);
			table3.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table3.setWidthPercentage(100);
			Iterator it = itemList.iterator();
			int i=1;
			while(it.hasNext()){
				PharmacyStockIssueItemTbl vo = (PharmacyStockIssueItemTbl)it.next();
				if(prescribedBy.equals("")){
					if(vo.getEpisodeServiceRenderedTbl()!=null && vo.getEpisodeServiceRenderedTbl().getEmpDetailsTblOnBehalfOrderBy()!=null ){
						if(vo.getEpisodeServiceRenderedTbl().getEmpDetailsTblOnBehalfOrderBy().getMasterTitleTbl()!=null){
							prescribedBy = vo.getEpisodeServiceRenderedTbl().getEmpDetailsTblOnBehalfOrderBy().getMasterTitleTbl().getTitleDesc();
						}
						if(vo.getEpisodeServiceRenderedTbl().getEmpDetailsTblOnBehalfOrderBy().getFirstName()!=null){
							prescribedBy = prescribedBy+" "+vo.getEpisodeServiceRenderedTbl().getEmpDetailsTblOnBehalfOrderBy().getFirstName();
						}
						if(vo.getEpisodeServiceRenderedTbl().getEmpDetailsTblOnBehalfOrderBy().getMiddleName()!=null){
							prescribedBy = prescribedBy+" "+vo.getEpisodeServiceRenderedTbl().getEmpDetailsTblOnBehalfOrderBy().getMiddleName();
						}
						if(vo.getEpisodeServiceRenderedTbl().getEmpDetailsTblOnBehalfOrderBy().getLastName()!=null){
							prescribedBy = prescribedBy+" "+vo.getEpisodeServiceRenderedTbl().getEmpDetailsTblOnBehalfOrderBy().getLastName();
						}
					}
				}
				String drugName = "";
				if(vo.getMsMatServiceHeaderSpTbl()!=null){
					drugName = vo.getMsMatServiceHeaderSpTbl().getMaterialDesc();
				}
				PdfPCell f0 =	new PdfPCell(new  Paragraph(""+i,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
				PdfPCell f1 =	new PdfPCell(new  Paragraph(""+drugName,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
				PdfPCell f2 = null;
				if(vo.getEpisodeServiceRenderedTbl().getMasterRouteTbl()!=null){
					f2 =	new PdfPCell(new  Paragraph(""+vo.getEpisodeServiceRenderedTbl().getMasterRouteTbl().getRouteCode(),FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
				}else{
					f2 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
				}
				PdfPCell f3 = null;
				if(vo.getEpisodeServiceRenderedTbl().getDosage()!=null){
					f3 =	new PdfPCell(new  Paragraph(""+vo.getEpisodeServiceRenderedTbl().getDosage(),FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
				}else{
					f3 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
				}
				PdfPCell f4 = null;
				if(vo.getEpisodeServiceRenderedTbl().getDosageQuantity()!=null){
					f4 =	new PdfPCell(new  Paragraph(""+vo.getEpisodeServiceRenderedTbl().getDosageQuantity(),FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
				}else{
					f4 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
				}
				PdfPCell f5 = null;
				if(vo.getEpisodeServiceRenderedTbl().getPharmacyDuration()!=null && vo.getEpisodeServiceRenderedTbl().getDurationUom()!=null){
					f5 =	new PdfPCell(new  Paragraph(""+vo.getEpisodeServiceRenderedTbl().getPharmacyDuration()+" "+vo.getEpisodeServiceRenderedTbl().getDurationUom(),FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
				}else{
					f5 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
				}
				PdfPCell f6 = null;
				if(vo.getBatchNo()!=null){
					f6 =	new PdfPCell(new  Paragraph(""+vo.getBatchNo(),FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
				}else{
					f6 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
				}
				PdfPCell f7 = null;
				if(vo.getExpDate()!=null){
					f7 =	new PdfPCell(new  Paragraph(""+sd.format(vo.getExpDate()),FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
				}else{
					f7 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
				}
				PdfPCell f8 = null;
				if(vo.getMrp()!=null){
					f8 =	new PdfPCell(new  Paragraph(""+df.format(vo.getMrp()),FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
				}else{
					f8 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
				}
				PdfPCell f9 = null;
				if(vo.getConfirmQuantity()!=null){
					f9 =	new PdfPCell(new  Paragraph(""+vo.getConfirmQuantity(),FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
				}else{
					f9 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
				}
				PdfPCell f10 = null;
				if(vo.getAmount()!=null){
					f10 =	new PdfPCell(new  Paragraph(""+df.format(vo.getAmount()),FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
				}else{
					f10 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
				}
				f0.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				f1.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				f2.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				f3.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				f4.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				f5.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				f6.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				f7.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				f8.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				f9.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				f10.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				f0.disableBorderSide(Rectangle.BOX);
				f1.disableBorderSide(Rectangle.BOX);
				f2.disableBorderSide(Rectangle.BOX);
				f3.disableBorderSide(Rectangle.BOX);
				f4.disableBorderSide(Rectangle.BOX);
				f5.disableBorderSide(Rectangle.BOX);
				f6.disableBorderSide(Rectangle.BOX);
				f7.disableBorderSide(Rectangle.BOX);
				f8.disableBorderSide(Rectangle.BOX);
				f9.disableBorderSide(Rectangle.BOX);
				f10.disableBorderSide(Rectangle.BOX);
				table3.addCell(f0);
				table3.addCell(f1);
				table3.addCell(f2);
				table3.addCell(f3);
				table3.addCell(f4);
				table3.addCell(f5);
				table3.addCell(f6);
				table3.addCell(f7);
				table3.addCell(f8);
				table3.addCell(f9);
				table3.addCell(f10);
				i++;
			}
			document.add(table3);
			document.add(new Paragraph("__________________________________________________________________________"));
			document.add(new Paragraph("\n"));
			float[] widths2={0.20f,0.35f,0.20f,0.35f};
			PdfPTable table2 = new PdfPTable(widths2);
			table2.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table2.setWidthPercentage(100);
			
			PdfPCell  g1 = new PdfPCell(new Paragraph("Prescribed By :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  g2 = new PdfPCell(new Paragraph(""+prescribedBy,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  g3 = new PdfPCell(new Paragraph("" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  g4 = new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			g1.disableBorderSide(Rectangle.BOX);
			g2.disableBorderSide(Rectangle.BOX);
			g3.disableBorderSide(Rectangle.BOX);
			g4.disableBorderSide(Rectangle.BOX);
			table2.addCell(g1);
			table2.addCell(g2);
			table2.addCell(g3);
			table2.addCell(g4);
			document.add(table2);
			float[] widths4={0.15f,0.35f,0.20f,0.30f};
	        PdfPTable table4 = new PdfPTable(widths4);
	        table4.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
	        table4.setWidthPercentage(100);
			
			Paragraph p11 = new  Paragraph("Printed By" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph p12 = new  Paragraph(" "+EmpCode,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph p13 = new  Paragraph("Generated By",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph p14 = new  Paragraph(" "+dispBy,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			p11.setAlignment(Paragraph.ALIGN_RIGHT);
			p12.setAlignment(Paragraph.ALIGN_LEFT);
			p13.setAlignment(Paragraph.ALIGN_RIGHT);
			p14.setAlignment(Paragraph.ALIGN_LEFT);
			table4.addCell(p11);
			table4.addCell(p12);
			table4.addCell(p13);
			table4.addCell(p14);
			Paragraph n11 = 	new	 Paragraph("Printed Date" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph n12 =	new  Paragraph(" "+sdf1.format(resultdate),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph n13 =	new  Paragraph("Generated Date",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph n14 =	new  Paragraph(" "+sdf1.format(dispensedDate),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			n11.setAlignment(Paragraph.ALIGN_RIGHT);
			n12.setAlignment(Paragraph.ALIGN_LEFT);
			n13.setAlignment(Paragraph.ALIGN_RIGHT);
			n14.setAlignment(Paragraph.ALIGN_LEFT);
			table4.addCell(n11);
			table4.addCell(n12);
			table4.addCell(n13);
			table4.addCell(n14);
			document.add(table4);
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			Paragraph e44 =	new  Paragraph("Duplicate Copy No."+printCount,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK));
			e44.setAlignment(Paragraph.ALIGN_RIGHT);
			document.add(e44);
			document.close();
			
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.equals(e);
		}
		return random4Digits+stockIssueId;
	}
	public String printForPharmacyStockIssue(String receiptId, String genBy,String path,String authId,String EmpCode){
		Session session  = HibernateUtil.getSessionFactory().openSession();
		ArrayList<PharmacyStockIssueItemTbl> pharmacyStockIssueList = null;
		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
		DecimalFormat df = new DecimalFormat("#0.00");
		try{
			String patientId = "",patientName = "",prescribedBy = "";
			Date date = null;
			Date age2=null;
			String age="";
			String gender="";
			String episodeId="";
			byte[] barcode1;
	        String barCodeConvert =null;
	        double	patPaidnetAmtVal	=	0;
			session.beginTransaction();
			int deptId2					= 0;
			if(authId!=null && !authId.equals("")){
				pharmacyStockIssueList = (ArrayList<PharmacyStockIssueItemTbl>) session.createQuery("from PharmacyStockIssueItemTbl p where p.pharStockIssueHeaderTbl.authorizeHeaderTbl.authorizeHeaderId='"+authId+"'").list();
			}else{
				pharmacyStockIssueList = (ArrayList<PharmacyStockIssueItemTbl>) session.createQuery("from PharmacyStockIssueItemTbl p where p.pharStockIssueHeaderTbl.paymentDetailsTbl.receiptId='"+receiptId+"'").list();
				if(pharmacyStockIssueList==null || pharmacyStockIssueList.size()==0){
					pharmacyStockIssueList = (ArrayList<PharmacyStockIssueItemTbl>) session.createQuery("from PharmacyStockIssueItemTbl p where p.pharStockIssueHeaderTbl.invoiceRefNo='"+receiptId+"DR'").list();
				}
			}
			
			//session.getTransaction().commit();
			if(pharmacyStockIssueList!=null && pharmacyStockIssueList.size()>0){
				for (int i = 0; i < pharmacyStockIssueList.size(); i++) {
					PharmacyStockIssueItemTbl pharmacy = pharmacyStockIssueList.get(i);
					if(pharmacy.getPharStockIssueHeaderTbl()!=null && pharmacy.getPharStockIssueHeaderTbl().getPatientDetailsTbl()!=null){
						patientId = pharmacy.getPharStockIssueHeaderTbl().getPatientDetailsTbl().getPatientId();
						patientName = util.getPatientFullName(pharmacy.getPharStockIssueHeaderTbl().getPatientDetailsTbl());
					}
					if(pharmacy.getPharStockIssueHeaderTbl()!=null){
						episodeId=pharmacy.getPharStockIssueHeaderTbl().getEpisodeDetailsTbl().getEpisodeId();
						prescribedBy = pharmacy.getPharStockIssueHeaderTbl().getPrescribedBy();
						date = pharmacy.getPharStockIssueHeaderTbl().getGeneratedTime();
					}
					if(pharmacy.getPharStockIssueHeaderTbl()!=null && pharmacy.getPharStockIssueHeaderTbl().getPatientDetailsTbl().getDob()!=null){
						age2 = pharmacy.getPharStockIssueHeaderTbl().getPatientDetailsTbl().getDob();
						
						age=new SimpleDateFormat(util.getDateFormat()).format(age2);
						age=util.convertDatetoAge(age);
					}
					if(pharmacy.getPharStockIssueHeaderTbl()!=null && pharmacy.getPharStockIssueHeaderTbl().getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()!=null){
						gender = pharmacy.getPharStockIssueHeaderTbl().getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc();
					}
					if(pharmacy.getPharStockIssueHeaderTbl()!=null && pharmacy.getPharStockIssueHeaderTbl().getReceivingAmount()!=null){
						patPaidnetAmtVal=pharmacy.getPharStockIssueHeaderTbl().getReceivingAmount();
					}
					break;
				}
			}
			String AgeOrGender="";
			
			if(age.equals(""))
			{
				AgeOrGender=AgeOrGender+""+gender;
			}else{
			AgeOrGender=AgeOrGender+""+age+"/"+gender;
			}
			//pdf code
			com.lowagie.text.Document document 		=	 new com.lowagie.text.Document(PageSize.A4, 50, 50, 30, 30);
			String str 				=	 path;
			str 					=	 str+"/Prints/PharmacyIssueBill"+receiptId+".pdf";
			PdfWriter.getInstance(document,new FileOutputStream(str));
			document.open();
			//Added for barcode by srikar
			 //barcode start here 
           float[] widthBar={1f};
                   PdfPTable tableBar = new PdfPTable(widthBar);
                   tableBar.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
                   tableBar.setWidthPercentage(100);
					EpisodeDetailsTbl episodeDetailsTbl =(EpisodeDetailsTbl)util.getObjectWithTwoConditions("EpisodeDetailsTbl", "episodeId", episodeId, "patientDetailsTbl.patientId", patientId);
					if(episodeDetailsTbl!=null){
						 if(deptId2!=0){
			      				deptId2=episodeDetailsTbl.getMasterDepartmentTbl().getDeptId();
			      				}
					}
                   if(episodeDetailsTbl.getPatientDetailsTbl().getBarcode()!=null && !episodeDetailsTbl.getPatientDetailsTbl().getBarcode().equals("")){			
       				 barcode1=Base64.encodeBase64(episodeDetailsTbl.getPatientDetailsTbl().getBarcode());
                        barCodeConvert = new String(barcode1); 
       			
                    byte[] imgCodeDecode = Base64.decodeBase64(barCodeConvert.getBytes()); 
                   Image barCodeImage =Image.getInstance(imgCodeDecode);
                   barCodeImage.scaleToFit(150, 100);
                   PdfPCell  tableBar1  =new PdfPCell(barCodeImage);
                   tableBar1.setFixedHeight(25);
   				tableBar1.setPaddingTop(2);
   				tableBar1.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
   				tableBar1.disableBorderSide(Rectangle.BOX);
   				tableBar.addCell(tableBar1);
                   PdfPCell  tableBar2  =new PdfPCell(new Paragraph(patientId,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
                  tableBar2.disableBorderSide(Rectangle.BOX);
   				tableBar2.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
   				tableBar2.setPaddingTop(0);
   				tableBar2.setPaddingRight(60);
   				tableBar.addCell(tableBar2);
   				 }
                  // document.add(tableBar);
               //barcode end here
			//for showing logo in pdf page kapil
			float[] widthsH={1f};
	        PdfPTable tableH = new PdfPTable(widthsH);
	        tableH.getDefaultCell().setBorder(Rectangle.BOX);
	        tableH.setWidthPercentage(105);
	    	Image qrimgH;
	    	int dept=1525;
		 	if(deptId2 == dept ) {    
		 		qrimgH = Image.getInstance(path+"/images/Print_logos/logoAndAddress.png");
            }else{
            	qrimgH = Image.getInstance(path+"/images/Print_logos/logoAndAddress.png");
		    }
		 	qrimgH.scaleToFit(520, 720);
   			qrimgH.setAbsolutePosition(10, 500); 
   			qrimgH.setLeft(0f);
   			qrimgH.setAlignment(Image.ALIGN_LEFT);
   			PdfPCell n11HHImg = new PdfPCell();
   	    	n11HHImg.setBorder(PdfPCell.NO_BORDER);
   	    	n11HHImg.setFixedHeight(85f);
   	    	n11HHImg.addElement(qrimgH);
	    	tableH.addCell(n11HHImg);
			
			Paragraph pa = new Paragraph(util.getHospitalFullName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
			pa.setAlignment(Element.ALIGN_CENTER);
			
			Paragraph pa11 = new Paragraph(util.getStreetAddress(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			pa11.setAlignment(Element.ALIGN_CENTER);
			
			Paragraph pa12 = new Paragraph(util.getMainAddress(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			pa12.setAlignment(Element.ALIGN_CENTER);
			
			Paragraph pa13 = new Paragraph(util.getPhoneNo(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			pa13.setAlignment(Element.ALIGN_CENTER);
			
			PdfPCell n1M1 	= 	new PdfPCell();
			n1M1.setBorder(PdfPCell.NO_BORDER);
			n1M1.addElement(pa);	
			n1M1.addElement(pa11);	
			n1M1.addElement(pa12);
			n1M1.addElement(pa13);
			//tableH.addCell(n1M1);
			PdfPCell n11HHImg1 = new PdfPCell();
	    	n11HHImg1.setBorder(PdfPCell.NO_BORDER);
			tableH.addCell(n11HHImg1);
		    document.add(tableH);
			
		    String reportName	=	"Tax Invoice";
			Paragraph pForm3			=	new Paragraph(reportName ,FontFactory.getFont("Calibri",12,Font.BOLD,Color.BLACK));
			pForm3.setAlignment(Paragraph.ALIGN_CENTER);
			String reportName1	=	"PHARMACY BILL";
			Paragraph pForm1			=	new Paragraph(reportName1 ,FontFactory.getFont("Calibri",9,Font.BOLD,Color.BLACK));
			pForm1.setAlignment(Paragraph.ALIGN_CENTER);
			document.add(pForm3);
			document.add(pForm1);
			document.add(tableBar);
			document.add(new Paragraph("\n"));
			
			String	netAmtVal	=	"";
			if(receiptId!=null && !receiptId.equals("")){
				netAmtVal 				= 	util.getPaidAmtByPatidEpidBillNo(patientId,episodeId,receiptId);
			}else{
				netAmtVal="0.00";
			}
			
			
			float[] widths={0.28f,0.35f,0.25f,0.35f};
			PdfPTable table = new PdfPTable(widths);
			table.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table.setWidthPercentage(100);
			PdfPCell a1 =	new PdfPCell(new Paragraph("Patient ID :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
			PdfPCell a2 =	new PdfPCell(new Paragraph(""+patientId,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
			PdfPCell a3 =	new PdfPCell(new Paragraph("Bill No :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
			PdfPCell a4 =	new PdfPCell();
			if(authId!=null && !authId.equals("") && Double.parseDouble(netAmtVal)<=0){
				if(authId!=null && !authId.equals("")){
					a4	=new PdfPCell(new Paragraph(""+authId,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
				}else{
					a4	=new PdfPCell(new Paragraph(""+receiptId,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));	
				}
			}else{
				a4	=new PdfPCell(new Paragraph(""+receiptId,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
			}
			table.addCell(a1);
			table.addCell(a2);
			table.addCell(a3);
			table.addCell(a4);
			
			PdfPCell b1 =	new PdfPCell(new  Paragraph("Patient Name :",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
			PdfPCell b2 =	new PdfPCell(new  Paragraph(""+patientName,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
			PdfPCell kk1 =	new PdfPCell(new  Paragraph("Age/Gender :",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
			PdfPCell kk2 =	new PdfPCell(new  Paragraph(""+AgeOrGender,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
			table.addCell(b1);
			table.addCell(b2);
			table.addCell(kk1);
			table.addCell(kk2);
			
			PdfPCell v1 =	new PdfPCell(new  Paragraph("Doctor Name :",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
			PdfPCell v2 =	new PdfPCell(new  Paragraph(""+prescribedBy,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
			PdfPCell c1 =	new PdfPCell(new  Paragraph("Date&Time ",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
			PdfPCell c2 =	new PdfPCell(new  Paragraph(""+sdf.format(date),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
			table.addCell(v1);
			table.addCell(v2);
			table.addCell(c1);
			table.addCell(c2);
			
			PdfPCell  c11 =	new PdfPCell(new  Paragraph("DL No ",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));

			PdfPCell  c21 =	new PdfPCell(new  Paragraph("TS/HYD/2023-100214",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));

			PdfPCell  c31 =	new PdfPCell(new  Paragraph("GSTIN ",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));

			PdfPCell  c41 =	new PdfPCell(new  Paragraph("36AAJCV1075C1ZG",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));

		
			table.addCell(c11);
			table.addCell(c21);
			table.addCell(c31);
			table.addCell(c41);
			
			document.add(table);
			document.add(new Paragraph("\n"));
			
			float[] widths1={0.03f,0.08f,0.04f,0.04f,0.06f,0.06f,0.03f,0.04f,0.06f,0.05f,0.06f,0.04f,0.05f,0.05f,0.06f};
			PdfPTable table1 = new PdfPTable(widths1);
			table1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table1.setWidthPercentage(100);
			float[] emptyWidths={0.03f,0.08f,0.04f,0.04f,0.06f,0.06f,0.03f,0.04f,0.11f,0.10f,0.10f,0.06f};
			PdfPTable tableEmpty = new PdfPTable(emptyWidths);
			tableEmpty.setWidthPercentage(100);
			PdfPCell  e0 = new PdfPCell(new Paragraph("S.No" ,FontFactory.getFont("Calibri",7,Font.BOLD,Color.BLACK)));
			PdfPCell  e1 = new PdfPCell(new Paragraph("DESCRIPTION" ,FontFactory.getFont("Calibri",7,Font.BOLD,Color.BLACK)));
			PdfPCell  e2 = new PdfPCell(new Paragraph("HSN Code" ,FontFactory.getFont("Calibri",7,Font.BOLD,Color.BLACK)));
			PdfPCell  e3 = new PdfPCell(new Paragraph("SCH" ,FontFactory.getFont("Calibri",7,Font.BOLD,Color.BLACK)));
			PdfPCell  e4 = new PdfPCell(new Paragraph("Batch No" ,FontFactory.getFont("Calibri",7,Font.BOLD,Color.BLACK)));
			PdfPCell  e5 = new PdfPCell(new Paragraph("Exp.Date" ,FontFactory.getFont("Calibri",7,Font.BOLD,Color.BLACK)));
			PdfPCell  e6 = new PdfPCell(new Paragraph("Qty" ,FontFactory.getFont("Calibri",7,Font.BOLD,Color.BLACK)));
			PdfPCell  e7 = new PdfPCell(new Paragraph("Unit Price" ,FontFactory.getFont("Calibri",7,Font.BOLD,Color.BLACK)));
			PdfPCell  e8 = new PdfPCell(new Paragraph("(%)" ,FontFactory.getFont("Calibri",7,Font.BOLD,Color.BLACK)));
			PdfPCell  e9 = new PdfPCell(new Paragraph("Amt" ,FontFactory.getFont("Calibri",7,Font.BOLD,Color.BLACK)));
			PdfPCell  e10 = new PdfPCell(new Paragraph("(%)" ,FontFactory.getFont("Calibri",7,Font.BOLD,Color.BLACK)));
			PdfPCell  e11 = new PdfPCell(new Paragraph("Amt" ,FontFactory.getFont("Calibri",7,Font.BOLD,Color.BLACK)));
			PdfPCell  e12 = new PdfPCell(new Paragraph("(%)" ,FontFactory.getFont("Calibri",7,Font.BOLD,Color.BLACK)));
			PdfPCell  e13 = new PdfPCell(new Paragraph("Amt" ,FontFactory.getFont("Calibri",7,Font.BOLD,Color.BLACK)));
			PdfPCell  e14 = new PdfPCell(new Paragraph("Total" ,FontFactory.getFont("Calibri",7,Font.BOLD,Color.BLACK)));
			e0.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e1.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e2.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e3.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e4.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e5.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e6.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e7.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e8.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e9.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e10.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e11.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e12.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e13.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e14.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			
			e0.disableBorderSide(Rectangle.TOP);
			e1.disableBorderSide(Rectangle.TOP);
			e2.disableBorderSide(Rectangle.TOP);
			e3.disableBorderSide(Rectangle.TOP);
			e4.disableBorderSide(Rectangle.TOP);
			e5.disableBorderSide(Rectangle.TOP);
			e6.disableBorderSide(Rectangle.TOP);
			e7.disableBorderSide(Rectangle.TOP);
			e14.disableBorderSide(Rectangle.TOP);
			
			table1.addCell(e0);
			table1.addCell(e1);
			table1.addCell(e2);
			table1.addCell(e3);
			table1.addCell(e4);
			table1.addCell(e5);
			table1.addCell(e6);
			table1.addCell(e7);
			table1.addCell(e8);
			table1.addCell(e9);
			table1.addCell(e10);
			table1.addCell(e11);
			table1.addCell(e12);
			table1.addCell(e13);
			table1.addCell(e14);
			
			int sNo=0,qty=0;
			double mrp = 0.0,total=0.0,discAmnt=0.00,grandTotal = 0.0,rateTot=0.0,grandRateTot=0.0,grandSgstFinal=0.0,grandCgstFinal=0.0,grandIgstFinal=0.0;
			Date expDate = null;
			String matDesc = "",batchNo = "",hsnCode="";
			if(pharmacyStockIssueList!=null && pharmacyStockIssueList.size()>0){
				for (PharmacyStockIssueItemTbl pharmacy : pharmacyStockIssueList) {
					double cgstPer=0.0,cgstAmount=0.0,sgstPer=0.0,sgstAmount=0.0,igstPer=0.0,igstAmount=0.0,rate=0.0;
					sNo = sNo+1;
					PdfPCell  e15 = new PdfPCell(new Paragraph(""+sNo ,FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK)));
					matDesc = "";
					if(pharmacy.getMsMatServiceHeaderSpTbl()!=null){
						matDesc = pharmacy.getMsMatServiceHeaderSpTbl().getMaterialDesc();
					}
					PdfPCell  e16 = new PdfPCell(new Paragraph(matDesc ,FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK)));
					// HSN Code
					if(pharmacy.getMsMatServiceHeaderSpTbl()!=null && pharmacy.getMsMatServiceHeaderSpTbl().getHsnCode()!=null && !pharmacy.getMsMatServiceHeaderSpTbl().getHsnCode().equals("")){
						hsnCode = pharmacy.getMsMatServiceHeaderSpTbl().getHsnCode();
					}
					PdfPCell  e29 = new PdfPCell(new Paragraph(""+hsnCode ,FontFactory.getFont("Calibri",7,Font.NORMAL,Color.BLACK)));
					//SCH
					PdfPCell  e17 = new PdfPCell(new Paragraph("" ,FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK)));
					batchNo = "";
					if(pharmacy.getBatchNo()!=null){
						batchNo =  pharmacy.getBatchNo();
					}
					PdfPCell  e18 = new PdfPCell(new Paragraph(batchNo ,FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK)));
					if(pharmacy.getExpDate()!=null){
						expDate =  pharmacy.getExpDate();
					}
					PdfPCell  e19 = new PdfPCell(new Paragraph(sdf.format(expDate) ,FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK)));
					qty = 0;
					mrp = 0;
					
					if(pharmacy.getConfirmQuantity()!=null){
						qty = pharmacy.getConfirmQuantity();
					}
					PdfPCell  e20 = new PdfPCell(new Paragraph(""+qty ,FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK)));
					if(pharmacy.getMrp()!=null){
						mrp	= pharmacy.getMrp();
					}
					//rate
					if(pharmacy.getRateWiseAmt()!=null){
						rate = pharmacy.getRateWiseAmt();
					}
					rateTot = qty* rate;
					grandRateTot = grandRateTot+rateTot;
					
					total 		= 	qty*mrp;
					grandTotal	=	grandTotal + total;
					
					//rate
					PdfPCell  e22 = new PdfPCell(new Paragraph(""+df.format(total) ,FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK)));
					// CGST PERCENTAGE
					if(pharmacy.getCgstTaxId()!=null){
						cgstPer = pharmacy.getCgstTaxId().getTaxRate();
					}
					PdfPCell  e23 = new PdfPCell(new Paragraph(""+cgstPer ,FontFactory.getFont("Calibri",7,Font.NORMAL,Color.BLACK)));
					// SGST PERCENTAGE
					if(pharmacy.getSgstTaxId()!=null){
						sgstPer = pharmacy.getSgstTaxId().getTaxRate();
					}
					PdfPCell  e25 = new PdfPCell(new Paragraph(""+sgstPer ,FontFactory.getFont("Calibri",7,Font.NORMAL,Color.BLACK)));
					// IGST PERCENTAGE
					if(pharmacy.getIgstTaxId()!=null){
						igstPer = pharmacy.getIgstTaxId().getTaxRate();
					}
					PdfPCell  e27 = new PdfPCell(new Paragraph(""+igstPer ,FontFactory.getFont("Calibri",7,Font.NORMAL,Color.BLACK)));
					// CGST AMOUNT
					if(pharmacy.getCgstItemAmt()!=null){
						cgstAmount = pharmacy.getCgstItemAmt();
					}
					PdfPCell  e24 = new PdfPCell(new Paragraph(""+cgstAmount ,FontFactory.getFont("Calibri",7,Font.NORMAL,Color.BLACK)));
					// SGST AMOUNT
					if(pharmacy.getSgstItemAmt()!=null){
						sgstAmount = pharmacy.getSgstItemAmt();
					}
					PdfPCell  e26 = new PdfPCell(new Paragraph(""+sgstAmount ,FontFactory.getFont("Calibri",7,Font.NORMAL,Color.BLACK)));
					// IGST AMOUNT
					if(pharmacy.getIgstItemAmt()!=null){
						igstAmount = pharmacy.getIgstItemAmt();
					}
					grandSgstFinal = grandSgstFinal+sgstAmount;
					grandCgstFinal = grandCgstFinal+cgstAmount;
					grandIgstFinal = grandIgstFinal+igstAmount;
					
					PdfPCell  e28 = new PdfPCell(new Paragraph(""+igstAmount ,FontFactory.getFont("Calibri",7,Font.NORMAL,Color.BLACK)));
					
                    PdfPCell  e21 = new PdfPCell(new Paragraph(""+mrp ,FontFactory.getFont("Calibri",7,Font.NORMAL,Color.BLACK)));
					
					if(pharmacy.getDiscAmt()!=null){
						discAmnt	=	discAmnt + pharmacy.getDiscAmt();
					}
					e15.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					e16.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					e29.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					e17.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					e18.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					e19.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					e20.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					
					e22.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					e23.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					e24.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					e25.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					e26.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					e27.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					e28.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					table1.addCell(e15);
					table1.addCell(e16);
					table1.addCell(e29);
					table1.addCell(e17);
					table1.addCell(e18);
					table1.addCell(e19);
					table1.addCell(e20);
					table1.addCell(e21);
					
					table1.addCell(e23);
					table1.addCell(e24);
					table1.addCell(e25);
					table1.addCell(e26);
					table1.addCell(e27);
					table1.addCell(e28);
					table1.addCell(e22);
				}
				PdfPCell  d1 = new PdfPCell(new Paragraph(" ",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
				PdfPCell  cg = new PdfPCell(new Paragraph("CGST",FontFactory.getFont("Calibri",7,Font.BOLD,Color.BLACK)));
				PdfPCell  sg = new PdfPCell(new Paragraph("SGST",FontFactory.getFont("Calibri",7,Font.BOLD,Color.BLACK)));
				PdfPCell  ig = new PdfPCell(new Paragraph("IGST",FontFactory.getFont("Calibri",7,Font.BOLD,Color.BLACK)));
				d1.disableBorderSide(Rectangle.BOTTOM);
				cg.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				sg.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				ig.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				tableEmpty.addCell(d1);
				tableEmpty.addCell(d1);
				tableEmpty.addCell(d1);
				tableEmpty.addCell(d1);
				tableEmpty.addCell(d1);
				tableEmpty.addCell(d1);
				tableEmpty.addCell(d1);
				tableEmpty.addCell(d1);
				tableEmpty.addCell(cg);
				tableEmpty.addCell(sg);
				tableEmpty.addCell(ig);
				tableEmpty.addCell(d1);
				
				document.add(tableEmpty);
			}
			document.add(table1);
			float[] widths2 = {0.55f,0.30f,0.15f};
			PdfPTable table2 = new PdfPTable(widths2);        
			table2.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table2.setWidthPercentage(100);
			
			PdfPTable table220 = new PdfPTable(widths2);        
			table220.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table220.setWidthPercentage(100);
			
			//subtotal
			PdfPCell  m11  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
			PdfPCell  m21  =new PdfPCell(new Paragraph("Sub Total",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
			PdfPCell  m31  =new PdfPCell(new Paragraph(""+df.format(grandTotal),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
			m31.disableBorderSide(Rectangle.BOX);
			m21.disableBorderSide(Rectangle.BOX);
			m11.disableBorderSide(Rectangle.BOX);
			table220.addCell(m11);
			table220.addCell(m21);
			table220.addCell(m31);
			
			//Discount
			PdfPCell  m111  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
			PdfPCell  m211  =new PdfPCell(new Paragraph("Discount",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
			PdfPCell  m311  =new PdfPCell(new Paragraph(""+df.format(discAmnt),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
			m311.disableBorderSide(Rectangle.BOX);
			m211.disableBorderSide(Rectangle.BOX);
			m111.disableBorderSide(Rectangle.BOX);
			table220.addCell(m111);
			table220.addCell(m211);
			table220.addCell(m311);
			
			//Total Bill Value
			PdfPCell  m1111  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
			PdfPCell  m2111  =new PdfPCell(new Paragraph("Tot Bill Value",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
			PdfPCell  m3111  =new PdfPCell(new Paragraph(""+df.format(Math.round(grandTotal-discAmnt)),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
			m3111.disableBorderSide(Rectangle.BOX);
			m2111.disableBorderSide(Rectangle.BOX);
			m1111.disableBorderSide(Rectangle.BOX);
			table220.addCell(m1111);
			table220.addCell(m2111);
			table220.addCell(m3111);
			
			document.add(table220);
			document.add(new Paragraph("_________________________________________________________________________"));
			document.add(new Paragraph("\n"));
			
			PdfPCell  f1  = new PdfPCell(new Paragraph("",FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
			PdfPCell  f2  = new PdfPCell(new Paragraph("Net Amount",FontFactory.getFont("Calibri",9,Font.BOLD,Color.BLACK)));
			PdfPCell  f3  = new PdfPCell(new Paragraph(""+df.format(grandTotal-grandIgstFinal-grandCgstFinal-grandSgstFinal-discAmnt),FontFactory.getFont("Calibri",9,Font.BOLD,Color.BLACK)));
			f3.disableBorderSide(Rectangle.BOX);
			f2.disableBorderSide(Rectangle.BOX);
			f1.disableBorderSide(Rectangle.BOX);
			table2.addCell(f1);
			table2.addCell(f2);
			table2.addCell(f3);
			if(authId!=null && !authId.equals("")){
			PdfPCell p1  =new PdfPCell(new Paragraph("",FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
			PdfPCell p2  =new PdfPCell(new Paragraph("Receipt",FontFactory.getFont("Calibri",9,Font.BOLD,Color.BLACK)));
			
			PdfPCell p3 =	new PdfPCell();
			if(authId!=null && !authId.equals("") ){
				if(authId!=null && !authId.equals("")){
					p3	=new PdfPCell(new Paragraph(""+df.format(patPaidnetAmtVal),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
				}
			}else{
				p3	=new PdfPCell(new Paragraph(""+df.format(Double.parseDouble(netAmtVal)),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
			}
			p3.disableBorderSide(Rectangle.BOX);
			p2.disableBorderSide(Rectangle.BOX);
			p1.disableBorderSide(Rectangle.BOX);
			table2.addCell(p1);
			table2.addCell(p2);
			table2.addCell(p3);


			PdfPCell  q1 =new PdfPCell(new Paragraph("",FontFactory.getFont("Calibri",9,Font.BOLD,Color.BLACK)));
			PdfPCell  q2 =new PdfPCell(new Paragraph("Bill Outstanding",FontFactory.getFont("Calibri",9,Font.BOLD,Color.BLACK)));
			//PdfPCell  q3 =new PdfPCell(new Paragraph(""+df.format(Math.round(grandTotal-discAmnt-(Double.parseDouble(netAmtVal)))),FontFactory.getFont("Calibri",9,Font.BOLD,Color.BLACK)));
			PdfPCell q3 =	new PdfPCell();
			if(authId!=null && !authId.equals("")){
				if(authId!=null && !authId.equals("")){
					q3	=new PdfPCell(new Paragraph(""+df.format(Math.round(grandTotal-discAmnt-(patPaidnetAmtVal))),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
				}
			}else{
				q3	=new PdfPCell(new Paragraph(""+df.format(Math.round(grandTotal-discAmnt-(Double.parseDouble(netAmtVal)))),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
			}
			q3.disableBorderSide(Rectangle.BOX);
			q2.disableBorderSide(Rectangle.BOX);
			q1.disableBorderSide(Rectangle.BOX);
			table2.addCell(q1);
			table2.addCell(q2);
			table2.addCell(q3);
			}
			//sgsttot
			PdfPCell  f10  = new PdfPCell(new Paragraph("",FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
			PdfPCell  f20  = new PdfPCell(new Paragraph("CGST Amount",FontFactory.getFont("Calibri",9,Font.BOLD,Color.BLACK)));
			PdfPCell  f30  = new PdfPCell(new Paragraph(""+df.format(grandCgstFinal),FontFactory.getFont("Calibri",9,Font.BOLD,Color.BLACK)));
			f30.disableBorderSide(Rectangle.BOX);
			f20.disableBorderSide(Rectangle.BOX);
			f10.disableBorderSide(Rectangle.BOX);
			table2.addCell(f10);
			table2.addCell(f20);
			table2.addCell(f30);
			//cgsttot
			PdfPCell  f11  = new PdfPCell(new Paragraph("",FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
			PdfPCell  f21  = new PdfPCell(new Paragraph("SGST Amount",FontFactory.getFont("Calibri",9,Font.BOLD,Color.BLACK)));
			PdfPCell  f31  = new PdfPCell(new Paragraph(""+df.format(grandSgstFinal),FontFactory.getFont("Calibri",9,Font.BOLD,Color.BLACK)));
			f31.disableBorderSide(Rectangle.BOX);
			f21.disableBorderSide(Rectangle.BOX);
			f11.disableBorderSide(Rectangle.BOX);
			table2.addCell(f11);
			table2.addCell(f21);
			table2.addCell(f31);
			//igsttot
			PdfPCell  f12  = new PdfPCell(new Paragraph("",FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
			PdfPCell  f22 = new PdfPCell(new Paragraph("IGST Amount",FontFactory.getFont("Calibri",9,Font.BOLD,Color.BLACK)));
			PdfPCell  f32  = new PdfPCell(new Paragraph(""+df.format(grandIgstFinal),FontFactory.getFont("Calibri",9,Font.BOLD,Color.BLACK)));
			f32.disableBorderSide(Rectangle.BOX);
			f22.disableBorderSide(Rectangle.BOX);
			f12.disableBorderSide(Rectangle.BOX);
			table2.addCell(f12);
			table2.addCell(f22);
			table2.addCell(f32);
			
		
			PdfPCell  r1  = new PdfPCell(new Paragraph("",FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
			PdfPCell  r2  = new PdfPCell(new Paragraph("Total Amount",FontFactory.getFont("Calibri",9,Font.BOLD,Color.BLACK)));
			PdfPCell  r3  = new PdfPCell(new Paragraph(""+df.format(Math.round(grandTotal-discAmnt)),FontFactory.getFont("Calibri",9,Font.BOLD,Color.BLACK)));
			r3.disableBorderSide(Rectangle.BOX);
			r2.disableBorderSide(Rectangle.BOX);
			r1.disableBorderSide(Rectangle.BOX);
			
			document.add(table2);
			float[] widthsDR2 = {0.55f};
			PdfPTable table22 = new PdfPTable(widthsDR2);        
			table22.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table22.setWidthPercentage(100);
			
			PdfPCell  k1  = new PdfPCell(new Paragraph("",FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
			k1.disableBorderSide(Rectangle.RIGHT);
			k1.disableBorderSide(Rectangle.LEFT);
			k1.disableBorderSide(Rectangle.BOTTOM);
			table22.addCell(k1);
			
			document.add(table22);
			float[] widthsDR3={0.15f,0.15f,0.25f,0.15f,0.15f,0.15f};
			PdfPTable table33 = new PdfPTable(widthsDR3);
			table33.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table33.setWidthPercentage(100);
			ArrayList<MultiModePaymentDetailsTbl> paymentModeAmt	= 		new ArrayList();
			paymentModeAmt	=	getPaymentModeObject(receiptId);
			if(paymentModeAmt.size()>0){
				Paragraph s01 =new  Paragraph("Mode",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK));
				Paragraph s02 =new  Paragraph("Amount",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK));
				Paragraph s03 =new  Paragraph("Holder Name",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK));
				Paragraph s04 =new  Paragraph("Card No",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK));
				Paragraph s07 =new  Paragraph("Batch No",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK));
				Paragraph s08 =new  Paragraph("Approval No",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK));
				table33.addCell(s01);
				table33.addCell(s02);
				table33.addCell(s03);
				table33.addCell(s04);
				table33.addCell(s07);
				table33.addCell(s08);
			}
			
			for(MultiModePaymentDetailsTbl bean:paymentModeAmt){
				String	mode		=	"";
				Double	amt			=	0.00;
				String holderName	=	"";
				String cardNo		=	"";
				String batchNo1  	=	"";
				String appNo		=	"";
				if(bean.getMasterPaymentModeTbl()!=null){
					mode	=	bean.getMasterPaymentModeTbl().getPaymentModeDesc();
				}
				if(bean.getAmount()>0){
					amt	=	bean.getAmount();
				}
				if(bean.getCardHolderName()!=null && !bean.getCardHolderName().equals("")){
					holderName	=	bean.getCardHolderName();
				}
				if(bean.getCardNo()!=null && !bean.getCardNo().equals("")){
					cardNo		=	bean.getCardNo();
				}
				if(bean.getMasterBankTbl()!=null){
				}
				if(bean.getCardType()!=null && !bean.getCardType().equals("")){
				}
				if(bean.getBatchNo()!=null && !bean.getBatchNo().equals("")){
					batchNo1		=	bean.getBatchNo();
				}
				if(bean.getApprovalNo()!=null && !bean.getApprovalNo().equals("")){
					appNo		=	bean.getApprovalNo();
				}
				Paragraph s11 =new  Paragraph(""+mode,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
				Paragraph s12 =new  Paragraph(""+df.format(amt),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
				Paragraph s13 =new  Paragraph(""+holderName,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
				Paragraph s14 =new  Paragraph(""+cardNo,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
				Paragraph s17 =new  Paragraph(""+batchNo1,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
				Paragraph s18 =new  Paragraph(""+appNo,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
				table33.addCell(s11);
				table33.addCell(s12);
				table33.addCell(s13);
				table33.addCell(s14);
				table33.addCell(s17);
				table33.addCell(s18);
			}
			if(authId!=null && !authId.equals("") && Double.parseDouble(netAmtVal)<=0){
				
			}else{
				document.add(table33);
			}
			float[] widthsDR333 = {0.55f};
			PdfPTable table333 = new PdfPTable(widthsDR333);        
			table333.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table333.setWidthPercentage(100);
			
			PdfPCell  m1  = new PdfPCell(new Paragraph("",FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
			m1.disableBorderSide(Rectangle.RIGHT);
			m1.disableBorderSide(Rectangle.LEFT);
			m1.disableBorderSide(Rectangle.BOTTOM);
			table333.addCell(m1);
			document.add(table333);
			Paragraph i1 =new  Paragraph("Received with Thanks From "+patientName+" an amount of Rs "+Double.parseDouble((netAmtVal))+" /-",FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK));
			if(Double.parseDouble(netAmtVal)>0){
				document.add(i1);
			}
			float[] widths3 = {100};
			PdfPTable table3 = new PdfPTable(widths3);
			table3.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table3.setWidthPercentage(100);
			PdfPCell j3 = new PdfPCell(new  Paragraph(""+EmpCode,FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
			j3.disableBorderSide(Rectangle.BOX);
			j3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			table3.addCell(j3);
			document.add(table3);
			
			//document.add(new Paragraph("\n"));
			Paragraph para1 =new  Paragraph("Price inclusive of Surcharge & Taxes. Goods once sold will not be taken back.",FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK));
			para1.setAlignment(Paragraph.ALIGN_LEFT);
			document.add(para1);
			Paragraph para2 =new  Paragraph("Please consult with Physician before use.",FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK));
			para2.setAlignment(Paragraph.ALIGN_LEFT);
			document.add(para2);
			Paragraph para3 =new  Paragraph("Thank you for choosing "+util.getHospitals()+".",FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK));
			para3.setAlignment(Paragraph.ALIGN_CENTER);
			document.add(para3);
			
			document.close();
		}catch(Exception e){
			session.getTransaction().rollback();
			util.printStackTraceMessage(e);
			log.equals(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return receiptId;
	}
	public String printForPharmacywithoutLogo(String receiptId, String genBy,String path,String authId){
		Session session  = HibernateUtil.getSessionFactory().openSession();
		ArrayList<PharmacyStockIssueItemTbl> pharmacyStockIssueList = null;
		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
		DecimalFormat df = new DecimalFormat("#0.00");
		try{
			String patientId = "",patientName = "",prescribedBy = "";
			Date date = null;
			Date age2=null;
			String age="";
			String gender="";
			String episodeId="";
			session.beginTransaction();
			if(authId!=null && !authId.equals("")){
				pharmacyStockIssueList = (ArrayList<PharmacyStockIssueItemTbl>) session.createQuery("from PharmacyStockIssueItemTbl p where p.pharStockIssueHeaderTbl.authorizeHeaderTbl.authorizeHeaderId='"+authId+"'").list();
			}else{
				pharmacyStockIssueList = (ArrayList<PharmacyStockIssueItemTbl>) session.createQuery("from PharmacyStockIssueItemTbl p where p.pharStockIssueHeaderTbl.paymentDetailsTbl.receiptId='"+receiptId+"'").list();
				if(pharmacyStockIssueList==null || pharmacyStockIssueList.size()==0){
					pharmacyStockIssueList = (ArrayList<PharmacyStockIssueItemTbl>) session.createQuery("from PharmacyStockIssueItemTbl p where p.pharStockIssueHeaderTbl.invoiceRefNo='"+receiptId+"DR'").list();
				}
			}
			session.getTransaction().commit();
			if(pharmacyStockIssueList!=null && pharmacyStockIssueList.size()>0){
				for (int i = 0; i < pharmacyStockIssueList.size(); i++) {
					PharmacyStockIssueItemTbl pharmacy = pharmacyStockIssueList.get(i);
					if(pharmacy.getPharStockIssueHeaderTbl()!=null && pharmacy.getPharStockIssueHeaderTbl().getPatientDetailsTbl()!=null){
						patientId = pharmacy.getPharStockIssueHeaderTbl().getPatientDetailsTbl().getPatientId();
						patientName = util.getPatientFullName(pharmacy.getPharStockIssueHeaderTbl().getPatientDetailsTbl());
					}
					if(pharmacy.getPharStockIssueHeaderTbl()!=null){
						episodeId=pharmacy.getPharStockIssueHeaderTbl().getEpisodeDetailsTbl().getEpisodeId();
						prescribedBy = pharmacy.getPharStockIssueHeaderTbl().getPrescribedBy();
						date = pharmacy.getPharStockIssueHeaderTbl().getGeneratedTime();
					}
					if(pharmacy.getPharStockIssueHeaderTbl()!=null && pharmacy.getPharStockIssueHeaderTbl().getPatientDetailsTbl().getDob()!=null){
						age2 = pharmacy.getPharStockIssueHeaderTbl().getPatientDetailsTbl().getDob();
						
						age=new SimpleDateFormat(util.getDateFormat()).format(age2);
						age=util.convertDatetoAge(age);
					}
					if(pharmacy.getPharStockIssueHeaderTbl()!=null && pharmacy.getPharStockIssueHeaderTbl().getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()!=null){
						gender = pharmacy.getPharStockIssueHeaderTbl().getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc();
					}
					break;
				}
			}
			String	netAmtVal	=	"";
			if(receiptId!=null && !receiptId.equals("")){
				netAmtVal 				= 	util.getPaidAmtByPatidEpidBillNo(patientId,episodeId,receiptId);
			}else{
				netAmtVal="0.00";
			}
			String AgeOrGender="";
			
			AgeOrGender=AgeOrGender+""+age+"/"+gender;
			//pdf code
			com.lowagie.text.Document document 		=	 new com.lowagie.text.Document(PageSize.A4, 50, 50, 30, 30);
			String str 				=	 path;
			str 					=	 str+"/Prints/PharmacyIssue"+receiptId+".pdf";
			PdfWriter.getInstance(document,new FileOutputStream(str));
			document.open();
			
			//for showing logo in pdf page kapil
			// logo and address by Rahiman 
			 float[] widthsH={1f};
       	        PdfPTable tableH = new PdfPTable(widthsH);
       	        tableH.getDefaultCell().setBorder(Rectangle.BOX);
       	        tableH.setWidthPercentage(105);
       	    	Image qrimgH;
       			qrimgH = Image.getInstance(path+"/images/Print_logos/logoAndAddress.png");
       			qrimgH.scaleToFit(520, 720);
       			qrimgH.setAbsolutePosition(10, 500); 
       			qrimgH.setLeft(0f);
       			qrimgH.setAlignment(Image.ALIGN_LEFT);
       			PdfPCell n11HHImg = new PdfPCell();
       	    	n11HHImg.setBorder(PdfPCell.NO_BORDER);
       	    	n11HHImg.setFixedHeight(85f);
       	    	n11HHImg.addElement(qrimgH);
       	    	tableH.addCell(n11HHImg);
			
			Paragraph pa = new Paragraph(util.getHospitalFullName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
			pa.setAlignment(Element.ALIGN_CENTER);
			
		
			Paragraph pa11 = new Paragraph(util.getStreetAddress(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			pa11.setAlignment(Element.ALIGN_CENTER);
			
			Paragraph pa12 = new Paragraph(util.getMainAddress(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			pa12.setAlignment(Element.ALIGN_CENTER);
			
			Paragraph pa13 = new Paragraph(util.getPhoneNo(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			pa12.setAlignment(Element.ALIGN_CENTER);
			
			PdfPCell n1M1 	= 	new PdfPCell();
			n1M1.setBorder(PdfPCell.NO_BORDER);
			n1M1.addElement(pa);	
			n1M1.addElement(pa11);	
			n1M1.addElement(pa12);
			n1M1.addElement(pa13);
			//tableH.addCell(n1M1);
			PdfPCell n11HHImg1 = new PdfPCell();
	    	n11HHImg1.setBorder(PdfPCell.NO_BORDER);
			tableH.addCell(n11HHImg1);
			
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			String reportName1	=	"Tax Invoice";
			Paragraph pForm1			=	new Paragraph(reportName1 ,FontFactory.getFont("Calibri",12,Font.BOLD,Color.BLACK));
			pForm1.setAlignment(Paragraph.ALIGN_CENTER);
			String reportName	=	"PHARMACY BILL";
			Paragraph pForm3			=	new Paragraph(reportName ,FontFactory.getFont("Calibri",9,Font.BOLD,Color.BLACK));
			pForm3.setAlignment(Paragraph.ALIGN_CENTER);
			document.add(pForm1);
			document.add(pForm3);
			document.add(new Paragraph("\n"));
			
			float[] widths={0.28f,0.35f,0.25f,0.35f};
			PdfPTable table = new PdfPTable(widths);
			table.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table.setWidthPercentage(100);
			PdfPCell a1 =	new PdfPCell(new Paragraph("Patient ID :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
			PdfPCell a2 =	new PdfPCell(new Paragraph(""+patientId,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
			PdfPCell a3 =	new PdfPCell(new Paragraph("Bill No :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
			PdfPCell a4 =	new PdfPCell();
			if(authId!=null && !authId.equals("") && Double.parseDouble(netAmtVal)<0){
				a4	=new PdfPCell(new Paragraph(""+authId,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
			}else{
				a4	=new PdfPCell(new Paragraph(""+receiptId,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));	
			}
			table.addCell(a1);
			table.addCell(a2);
			table.addCell(a3);
			table.addCell(a4);
			
			PdfPCell b1 =	new PdfPCell(new  Paragraph("Patient Name :",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
			PdfPCell b2 =	new PdfPCell(new  Paragraph(""+patientName,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
			PdfPCell kk1 =	new PdfPCell(new  Paragraph("Age/Gender :",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
			PdfPCell kk2 =	new PdfPCell(new  Paragraph(""+AgeOrGender,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
			table.addCell(b1);
			table.addCell(b2);
			table.addCell(kk1);
			table.addCell(kk2);
			
			PdfPCell v1 =	new PdfPCell(new  Paragraph("Doctor Name :",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
			PdfPCell v2 =	new PdfPCell(new  Paragraph(""+prescribedBy,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
			PdfPCell c1 =	new PdfPCell(new  Paragraph("Date&Time ",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
			PdfPCell c2 =	new PdfPCell(new  Paragraph(""+sdf.format(date),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
			table.addCell(v1);
			table.addCell(v2);
			table.addCell(c1);
			table.addCell(c2);
			
			PdfPCell  c11 =	new PdfPCell(new  Paragraph("DL No ",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
			PdfPCell  c21 =	new PdfPCell(new  Paragraph("WB/NPG/783-S, WB/NPG/783-SB",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
			//PdfPCell  c31 =	new PdfPCell(new  Paragraph("Tin No",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
			//PdfPCell  c41 =	new PdfPCell(new  Paragraph("36899324650",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
			PdfPCell  c31 =	new PdfPCell(new  Paragraph("GSTIN :",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
			PdfPCell  c41 =	new PdfPCell(new  Paragraph("36AAJCV1075C1ZG",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
			table.addCell(c11);
			table.addCell(c21);
			table.addCell(c31);
			table.addCell(c41);
			document.add(table);
			document.add(new Paragraph("\n"));
			
			float[] widths1={0.03f,0.08f,0.04f,0.04f,0.06f,0.06f,0.03f,0.04f,0.06f,0.05f,0.06f,0.04f,0.05f,0.05f,0.06f};
			PdfPTable table1 = new PdfPTable(widths1);
			table1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table1.setWidthPercentage(100);
			
			float[] emptyWidths={0.03f,0.08f,0.04f,0.04f,0.06f,0.06f,0.03f,0.04f,0.11f,0.10f,0.10f,0.06f};
			PdfPTable tableEmpty = new PdfPTable(emptyWidths);
			tableEmpty.setWidthPercentage(100);
			
			PdfPCell  e0 = new PdfPCell(new Paragraph("S.No" ,FontFactory.getFont("Calibri",7,Font.BOLD,Color.BLACK)));
			PdfPCell  e1 = new PdfPCell(new Paragraph("DESCRIPTION" ,FontFactory.getFont("Calibri",7,Font.BOLD,Color.BLACK)));
			PdfPCell  e8 = new PdfPCell(new Paragraph("HSN Code" ,FontFactory.getFont("Calibri",7,Font.BOLD,Color.BLACK)));
			PdfPCell  e2 = new PdfPCell(new Paragraph("SCH" ,FontFactory.getFont("Calibri",7,Font.BOLD,Color.BLACK)));
			PdfPCell  e3 = new PdfPCell(new Paragraph("Batch No" ,FontFactory.getFont("Calibri",7,Font.BOLD,Color.BLACK)));
			PdfPCell  e4 = new PdfPCell(new Paragraph("Exp. Date" ,FontFactory.getFont("Calibri",7,Font.BOLD,Color.BLACK)));
			PdfPCell  e5 = new PdfPCell(new Paragraph("Qty" ,FontFactory.getFont("Calibri",7,Font.BOLD,Color.BLACK)));
			PdfPCell  e6 = new PdfPCell(new Paragraph("Unit Price" ,FontFactory.getFont("Calibri",7,Font.BOLD,Color.BLACK)));
			PdfPCell  e7 = new PdfPCell(new Paragraph("Total" ,FontFactory.getFont("Calibri",7,Font.BOLD,Color.BLACK)));
			//GST
			
			PdfPCell  e9 = new PdfPCell(new Paragraph("(%)" ,FontFactory.getFont("Calibri",7,Font.BOLD,Color.BLACK)));
			PdfPCell  e18 = new PdfPCell(new Paragraph("Amt" ,FontFactory.getFont("Calibri",7,Font.BOLD,Color.BLACK)));
			PdfPCell  e19 = new PdfPCell(new Paragraph("(%)" ,FontFactory.getFont("Calibri",7,Font.BOLD,Color.BLACK)));
			PdfPCell  e20 = new PdfPCell(new Paragraph("Amt" ,FontFactory.getFont("Calibri",7,Font.BOLD,Color.BLACK)));
			PdfPCell  e21 = new PdfPCell(new Paragraph("(%)" ,FontFactory.getFont("Calibri",7,Font.BOLD,Color.BLACK)));
			PdfPCell  e22 = new PdfPCell(new Paragraph("Amt" ,FontFactory.getFont("Calibri",7,Font.BOLD,Color.BLACK)));
			
			e0.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e1.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e8.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e2.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e3.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e4.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e5.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e6.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e7.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			//gst
			
			e9.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e18.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e19.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e20.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e21.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e22.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			
			e0.disableBorderSide(Rectangle.TOP);
			e1.disableBorderSide(Rectangle.TOP);
			e2.disableBorderSide(Rectangle.TOP);
			e3.disableBorderSide(Rectangle.TOP);
			e4.disableBorderSide(Rectangle.TOP);
			e5.disableBorderSide(Rectangle.TOP);
			e6.disableBorderSide(Rectangle.TOP);
			e7.disableBorderSide(Rectangle.TOP);
			e8.disableBorderSide(Rectangle.TOP);
			table1.addCell(e0);
			table1.addCell(e1);
			table1.addCell(e8);
			table1.addCell(e2);
			table1.addCell(e3);
			table1.addCell(e4);
			table1.addCell(e5);
			table1.addCell(e6);
			
			
			//gst
			
			table1.addCell(e9);
			table1.addCell(e18);
			table1.addCell(e19);
			table1.addCell(e20);
			table1.addCell(e21);
			table1.addCell(e22);
			table1.addCell(e7);
			int sNo=0,qty=0;
			double mrp = 0.0,total=0.0,discAmnt=0.00,grandTotal = 0.0,rateTot=0.0,grandRateTot=0.0,grandSgstFinal=0.0,grandCgstFinal=0.0,grandIgstFinal=0.0;
			Date expDate = null;
			String matDesc = "",batchNo = "",hsnCode="";
			if(pharmacyStockIssueList!=null && pharmacyStockIssueList.size()>0){
				for (PharmacyStockIssueItemTbl pharmacy : pharmacyStockIssueList) {
					double cgstPer=0.0,cgstAmount=0.0,sgstPer=0.0,sgstAmount=0.0,igstPer=0.0,igstAmount=0.0,rate=0.0;
					sNo = sNo+1;
					PdfPCell  e10 = new PdfPCell(new Paragraph(""+sNo ,FontFactory.getFont("Calibri",7,Font.NORMAL,Color.BLACK)));
					matDesc = "";
					if(pharmacy.getMsMatServiceHeaderSpTbl()!=null){
						matDesc = pharmacy.getMsMatServiceHeaderSpTbl().getMaterialDesc();
					}
					PdfPCell  e11 = new PdfPCell(new Paragraph(matDesc ,FontFactory.getFont("Calibri",7,Font.NORMAL,Color.BLACK)));
					//HSN Code
					if(pharmacy.getMsMatServiceHeaderSpTbl()!=null && pharmacy.getMsMatServiceHeaderSpTbl().getHsnCode()!=null && !pharmacy.getMsMatServiceHeaderSpTbl().getHsnCode().equals("")){
						hsnCode = pharmacy.getMsMatServiceHeaderSpTbl().getHsnCode();
					}
					PdfPCell  e29 = new PdfPCell(new Paragraph(""+hsnCode ,FontFactory.getFont("Calibri",7,Font.NORMAL,Color.BLACK)));
					//SCH
					PdfPCell  e12 = new PdfPCell(new Paragraph("" ,FontFactory.getFont("Calibri",7,Font.NORMAL,Color.BLACK)));
					batchNo = "";
					if(pharmacy.getBatchNo()!=null){
						batchNo =  pharmacy.getBatchNo();
					}
					PdfPCell  e13 = new PdfPCell(new Paragraph(batchNo ,FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK)));
					if(pharmacy.getExpDate()!=null){
						expDate =  pharmacy.getExpDate();
					}
					PdfPCell  e14 = new PdfPCell(new Paragraph(sdf.format(expDate) ,FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK)));
					qty = 0;
					mrp = 0;
					if(pharmacy.getConfirmQuantity()!=null){
						qty = pharmacy.getConfirmQuantity();
					}
					PdfPCell  e15 = new PdfPCell(new Paragraph(""+qty ,FontFactory.getFont("Calibri",7,Font.NORMAL,Color.BLACK)));
					if(pharmacy.getMrp()!=null){
						mrp	= pharmacy.getMrp();
					}
					PdfPCell  e16 = new PdfPCell(new Paragraph(""+mrp ,FontFactory.getFont("Calibri",7,Font.NORMAL,Color.BLACK)));
					
					total 		= 	qty*mrp;
					grandTotal	=	grandTotal + total;
					//rate
					if(pharmacy.getRateWiseAmt()!=null){
						rate = pharmacy.getRateWiseAmt();
					}
					rateTot = qty* rate;
					grandRateTot = grandRateTot+rateTot;
					PdfPCell  e17 = new PdfPCell(new Paragraph(""+df.format(total) ,FontFactory.getFont("Calibri",7,Font.NORMAL,Color.BLACK)));
					
					// CGST PERCENTAGE
					if(pharmacy.getCgstTaxId()!=null){
						cgstPer = pharmacy.getCgstTaxId().getTaxRate();
					}
					PdfPCell  e23 = new PdfPCell(new Paragraph(""+cgstPer ,FontFactory.getFont("Calibri",7,Font.NORMAL,Color.BLACK)));
					// SGST PERCENTAGE
					if(pharmacy.getSgstTaxId()!=null){
						sgstPer = pharmacy.getSgstTaxId().getTaxRate();
					}
					PdfPCell  e25 = new PdfPCell(new Paragraph(""+sgstPer ,FontFactory.getFont("Calibri",7,Font.NORMAL,Color.BLACK)));
					// IGST PERCENTAGE
					if(pharmacy.getIgstTaxId()!=null){
						igstPer = pharmacy.getIgstTaxId().getTaxRate();
					}
					PdfPCell  e27 = new PdfPCell(new Paragraph(""+igstPer ,FontFactory.getFont("Calibri",7,Font.NORMAL,Color.BLACK)));
					// CGST AMOUNT
					if(pharmacy.getCgstItemAmt()!=null){
						cgstAmount = pharmacy.getCgstItemAmt();
					}
					
					// SGST AMOUNT
					if(pharmacy.getSgstItemAmt()!=null){
						sgstAmount = pharmacy.getSgstItemAmt();
					}
					//igst amt
					if(pharmacy.getIgstItemAmt()!=null){
						igstAmount = pharmacy.getIgstItemAmt();
					}
					
					grandSgstFinal = grandSgstFinal+sgstAmount;
					grandCgstFinal = grandCgstFinal+cgstAmount;
					grandIgstFinal = grandIgstFinal+igstAmount;
					
					PdfPCell  e24 = new PdfPCell(new Paragraph(""+cgstAmount ,FontFactory.getFont("Calibri",7,Font.NORMAL,Color.BLACK)));
					PdfPCell  e26 = new PdfPCell(new Paragraph(""+sgstAmount ,FontFactory.getFont("Calibri",7,Font.NORMAL,Color.BLACK)));
					// IGST AMOUNT
					PdfPCell  e28 = new PdfPCell(new Paragraph(""+igstAmount ,FontFactory.getFont("Calibri",7,Font.NORMAL,Color.BLACK)));
					if(pharmacy.getDiscAmt()!=null){
						discAmnt	=	discAmnt + pharmacy.getDiscAmt();
					}
					e10.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					e11.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					e29.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					e12.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					e13.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					e14.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					e15.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					e16.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					e17.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					
					e23.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					e24.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					e25.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					e26.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					e27.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					e28.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					
					table1.addCell(e10);
					table1.addCell(e11);
					table1.addCell(e29);
					table1.addCell(e12);
					table1.addCell(e13);
					table1.addCell(e14);
					table1.addCell(e15);
					table1.addCell(e16);
					table1.addCell(e23);
					table1.addCell(e24);
					table1.addCell(e25);
					table1.addCell(e26);
					table1.addCell(e27);
					table1.addCell(e28);
					table1.addCell(e17);
					
				}
				PdfPCell  d1 = new PdfPCell(new Paragraph(" ",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
				PdfPCell  cg = new PdfPCell(new Paragraph("CGST",FontFactory.getFont("Calibri",7,Font.BOLD,Color.BLACK)));
				PdfPCell  sg = new PdfPCell(new Paragraph("SGST",FontFactory.getFont("Calibri",7,Font.BOLD,Color.BLACK)));
				PdfPCell  ig = new PdfPCell(new Paragraph("IGST",FontFactory.getFont("Calibri",7,Font.BOLD,Color.BLACK)));
				d1.disableBorderSide(Rectangle.BOTTOM);
				cg.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				sg.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				ig.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				tableEmpty.addCell(d1);
				tableEmpty.addCell(d1);
				tableEmpty.addCell(d1);
				tableEmpty.addCell(d1);
				tableEmpty.addCell(d1);
				tableEmpty.addCell(d1);
				tableEmpty.addCell(d1);
				tableEmpty.addCell(d1);
				tableEmpty.addCell(cg);
				tableEmpty.addCell(sg);
				tableEmpty.addCell(ig);
				tableEmpty.addCell(d1);
				document.add(tableEmpty);
			}
			document.add(table1);
			float[] widths2 = {0.55f,0.30f,0.15f};
			PdfPTable table2 = new PdfPTable(widths2);        
			table2.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table2.setWidthPercentage(100);
			PdfPTable table20 = new PdfPTable(widths2);        
			table20.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table20.setWidthPercentage(100);
			
			//subtotal
			PdfPCell  m11  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
			PdfPCell  m21  =new PdfPCell(new Paragraph("Sub Total",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
			PdfPCell  m31  =new PdfPCell(new Paragraph(""+df.format(grandTotal),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
			m31.disableBorderSide(Rectangle.BOX);
			m21.disableBorderSide(Rectangle.BOX);
			m11.disableBorderSide(Rectangle.BOX);
			table20.addCell(m11);
			table20.addCell(m21);
			table20.addCell(m31);
			
			//Discount
			PdfPCell  m111  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
			PdfPCell  m211  =new PdfPCell(new Paragraph("Discount",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
			PdfPCell  m311  =new PdfPCell(new Paragraph(""+df.format(discAmnt),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
			m311.disableBorderSide(Rectangle.BOX);
			m211.disableBorderSide(Rectangle.BOX);
			m111.disableBorderSide(Rectangle.BOX);
			table20.addCell(m111);
			table20.addCell(m211);
			table20.addCell(m311);
			
			//Total Bill Value
			PdfPCell  m1111  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
			PdfPCell  m2111  =new PdfPCell(new Paragraph("Tot Bill Value",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
			PdfPCell  m3111  =new PdfPCell(new Paragraph(""+df.format(Math.round(grandTotal-discAmnt)),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
			m3111.disableBorderSide(Rectangle.BOX);
			m2111.disableBorderSide(Rectangle.BOX);
			m1111.disableBorderSide(Rectangle.BOX);
			table20.addCell(m1111);
			table20.addCell(m2111);
			table20.addCell(m3111);
			
			document.add(table20);
			document.add(new Paragraph("_________________________________________________________________________"));
			document.add(new Paragraph("\n"));
			
			PdfPCell  f1  = new PdfPCell(new Paragraph("",FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
			PdfPCell  f2  = new PdfPCell(new Paragraph("Net Amount",FontFactory.getFont("Calibri",9,Font.BOLD,Color.BLACK)));
			PdfPCell  f3  = new PdfPCell(new Paragraph(""+df.format(grandTotal-grandIgstFinal-grandCgstFinal-grandSgstFinal-discAmnt),FontFactory.getFont("Calibri",9,Font.BOLD,Color.BLACK)));
			f3.disableBorderSide(Rectangle.BOX);
			f2.disableBorderSide(Rectangle.BOX);
			f1.disableBorderSide(Rectangle.BOX);
			table2.addCell(f1);
			table2.addCell(f2);
			table2.addCell(f3);
			if(authId!=null && !authId.equals("")){
			PdfPCell p1  =new PdfPCell(new Paragraph("",FontFactory.getFont("Calibri",9,Font.BOLD,Color.BLACK)));
			PdfPCell p2  =new PdfPCell(new Paragraph("Receipt",FontFactory.getFont("Calibri",9,Font.BOLD,Color.BLACK)));
			PdfPCell p3  =new PdfPCell(new Paragraph(""+df.format(Double.parseDouble(netAmtVal)),FontFactory.getFont("Calibri",9,Font.BOLD,Color.BLACK)));
			p3.disableBorderSide(Rectangle.BOX);
			p2.disableBorderSide(Rectangle.BOX);
			p1.disableBorderSide(Rectangle.BOX);
			table2.addCell(p1);
			table2.addCell(p2);
			table2.addCell(p3);

			
			PdfPCell  q1 =new PdfPCell(new Paragraph("",FontFactory.getFont("Calibri",9,Font.BOLD,Color.BLACK)));
			PdfPCell  q2 =new PdfPCell(new Paragraph("Bill Outstanding",FontFactory.getFont("Calibri",9,Font.BOLD,Color.BLACK)));
			PdfPCell  q3 =new PdfPCell(new Paragraph(""+df.format(Math.round(grandTotal-discAmnt-(Double.parseDouble(netAmtVal)))),FontFactory.getFont("Calibri",9,Font.BOLD,Color.BLACK)));
			q3.disableBorderSide(Rectangle.BOX);
			q2.disableBorderSide(Rectangle.BOX);
			q1.disableBorderSide(Rectangle.BOX);
			table2.addCell(q1);
			table2.addCell(q2);
			table2.addCell(q3);
			}
			//sgsttot
			PdfPCell  f10  = new PdfPCell(new Paragraph("",FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
			PdfPCell  f20  = new PdfPCell(new Paragraph("CGST Amount",FontFactory.getFont("Calibri",9,Font.BOLD,Color.BLACK)));
			PdfPCell  f30  = new PdfPCell(new Paragraph(""+df.format(grandCgstFinal),FontFactory.getFont("Calibri",9,Font.BOLD,Color.BLACK)));
			f30.disableBorderSide(Rectangle.BOX);
			f20.disableBorderSide(Rectangle.BOX);
			f10.disableBorderSide(Rectangle.BOX);
			table2.addCell(f10);
			table2.addCell(f20);
			table2.addCell(f30);
			//cgsttot
			PdfPCell  f11  = new PdfPCell(new Paragraph("",FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
			PdfPCell  f21  = new PdfPCell(new Paragraph("SGST Amount",FontFactory.getFont("Calibri",9,Font.BOLD,Color.BLACK)));
			PdfPCell  f31  = new PdfPCell(new Paragraph(""+df.format(grandSgstFinal),FontFactory.getFont("Calibri",9,Font.BOLD,Color.BLACK)));
			f31.disableBorderSide(Rectangle.BOX);
			f21.disableBorderSide(Rectangle.BOX);
			f11.disableBorderSide(Rectangle.BOX);
			table2.addCell(f11);
			table2.addCell(f21);
			table2.addCell(f31);
			//igsttot
			PdfPCell  f12  = new PdfPCell(new Paragraph("",FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
			PdfPCell  f22 = new PdfPCell(new Paragraph("IGST Amount",FontFactory.getFont("Calibri",9,Font.BOLD,Color.BLACK)));
			PdfPCell  f32  = new PdfPCell(new Paragraph(""+df.format(grandIgstFinal),FontFactory.getFont("Calibri",9,Font.BOLD,Color.BLACK)));
			f32.disableBorderSide(Rectangle.BOX);
			f22.disableBorderSide(Rectangle.BOX);
			f12.disableBorderSide(Rectangle.BOX);
			table2.addCell(f12);
			table2.addCell(f22);
			table2.addCell(f32);
			
			PdfPCell  h1  = new PdfPCell(new Paragraph("",FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
			PdfPCell  h2  = new PdfPCell(new Paragraph("Net Amount",FontFactory.getFont("Calibri",9,Font.BOLD,Color.BLACK)));
			PdfPCell  h3  = new PdfPCell(new Paragraph(""+df.format(Math.round(grandTotal-discAmnt)),FontFactory.getFont("Calibri",9,Font.BOLD,Color.BLACK)));
			h3.disableBorderSide(Rectangle.BOX);
			h2.disableBorderSide(Rectangle.BOX);
			h1.disableBorderSide(Rectangle.BOX);
			table2.addCell(h1);
			table2.addCell(h2);
			table2.addCell(h3);
			document.add(table2);
			float[] widthsDR2 = {0.55f};
			PdfPTable table22 = new PdfPTable(widthsDR2);        
			table22.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table22.setWidthPercentage(100);
			
			PdfPCell  k1  = new PdfPCell(new Paragraph("",FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
			k1.disableBorderSide(Rectangle.RIGHT);
			k1.disableBorderSide(Rectangle.LEFT);
			k1.disableBorderSide(Rectangle.BOTTOM);
			table22.addCell(k1);
			
			document.add(table22);
			//newly added
			float[] widthsDR3={0.15f,0.15f,0.25f,0.15f,0.15f,0.15f};
			PdfPTable table33 = new PdfPTable(widthsDR3);
			table33.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table33.setWidthPercentage(100);
			ArrayList<MultiModePaymentDetailsTbl> paymentModeAmt	= 		new ArrayList();
			paymentModeAmt	=	getPaymentModeObject(receiptId);
			if(paymentModeAmt.size()>0){
				Paragraph s01 =new  Paragraph("Mode",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK));
				Paragraph s02 =new  Paragraph("Amount",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK));
				Paragraph s03 =new  Paragraph("Holder Name",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK));
				Paragraph s04 =new  Paragraph("Card No",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK));
				Paragraph s07 =new  Paragraph("Batch No",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK));
				Paragraph s08 =new  Paragraph("Approval No",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK));
				table33.addCell(s01);
				table33.addCell(s02);
				table33.addCell(s03);
				table33.addCell(s04);
				table33.addCell(s07);
				table33.addCell(s08);
			}
			
			for(MultiModePaymentDetailsTbl bean:paymentModeAmt){
				String	mode		=	"";
				Double	amt			=	0.00;
				String holderName	=	"";
				String cardNo		=	"";
				String batchNo1  	=	"";
				String appNo		=	"";
				if(bean.getMasterPaymentModeTbl()!=null){
					mode	=	bean.getMasterPaymentModeTbl().getPaymentModeDesc();
				}
				if(bean.getAmount()>0){
					amt	=	bean.getAmount();
				}
				if(bean.getCardHolderName()!=null && !bean.getCardHolderName().equals("")){
					holderName	=	bean.getCardHolderName();
				}
				if(bean.getCardNo()!=null && !bean.getCardNo().equals("")){
					cardNo		=	bean.getCardNo();
				}
				if(bean.getMasterBankTbl()!=null){
				}
				if(bean.getCardType()!=null && !bean.getCardType().equals("")){
				}
				if(bean.getBatchNo()!=null && !bean.getBatchNo().equals("")){
					batchNo1		=	bean.getBatchNo();
				}
				if(bean.getApprovalNo()!=null && !bean.getApprovalNo().equals("")){
					appNo		=	bean.getApprovalNo();
				}
				Paragraph s11 =new  Paragraph(""+mode,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
				Paragraph s12 =new  Paragraph(""+df.format(amt),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
				Paragraph s13 =new  Paragraph(""+holderName,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
				Paragraph s14 =new  Paragraph(""+cardNo,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
				Paragraph s17 =new  Paragraph(""+batchNo1,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
				Paragraph s18 =new  Paragraph(""+appNo,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
				table33.addCell(s11);
				table33.addCell(s12);
				table33.addCell(s13);
				table33.addCell(s14);
				table33.addCell(s17);
				table33.addCell(s18);
			}
			if(authId!=null && !authId.equals("") && Double.parseDouble(netAmtVal)<=0){
				
			}else{
				document.add(table33);
			}
			
			float[] widthsDR333 = {0.55f};
			PdfPTable table333 = new PdfPTable(widthsDR333);        
			table333.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table333.setWidthPercentage(100);
			
			PdfPCell  m1  = new PdfPCell(new Paragraph("",FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
			m1.disableBorderSide(Rectangle.RIGHT);
			m1.disableBorderSide(Rectangle.LEFT);
			m1.disableBorderSide(Rectangle.BOTTOM);
			table333.addCell(m1);
			document.add(table333);
			Paragraph i1 =new  Paragraph("Received with Thanks From "+patientName+" an amount of Rs "+Double.parseDouble(netAmtVal)+" /-",FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK));
			if(Double.parseDouble(netAmtVal)>0){
				document.add(i1);
			}
			//document.add(new Paragraph("\n"));
			float[] widths3 = {100};
			PdfPTable table3 = new PdfPTable(widths3);
			table3.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table3.setWidthPercentage(100);
			PdfPCell j3 = new PdfPCell(new  Paragraph(""+genBy,FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
			j3.disableBorderSide(Rectangle.BOX);
			j3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			table3.addCell(j3);
			document.add(table3);
			
			Paragraph para1 =new  Paragraph("Price inclusive of Surcharge & Taxes. Goods once sold will not be taken back",FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK));
			para1.setAlignment(Paragraph.ALIGN_LEFT);
			document.add(para1);
			Paragraph para2 =new  Paragraph("Please consult with Physician before use.",FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK));
			para2.setAlignment(Paragraph.ALIGN_LEFT);
			document.add(para2);
			Paragraph para3 =new  Paragraph("Thank you for choosing "+util.getHospitals()+".",FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK));
			para3.setAlignment(Paragraph.ALIGN_CENTER);
			document.add(para3);
			
			document.close();
		}catch(Exception e){
			session.getTransaction().rollback();
			util.printStackTraceMessage(e);
			log.equals(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return receiptId;
	}
	public String printForPharmacyUnReturned(String receiptId, String genBy,String path,HttpServletRequest request,String EmpCode){
		Session session  = HibernateUtil.getSessionFactory().openSession();
		ArrayList<PharmacyStockIssueItemTbl> pharmacyReturnList = null;
		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
		DecimalFormat df = new DecimalFormat("#0.00");
		try{
			String patientId = "",patientName = "";
			String consultantName="";
			String age="";
			String gender="";
			String AgeOrGender="";
			Date date = null;
			Date age5=null;
			String episodeId = "";
			int deptId2					= 0;
			byte[] barcode1;
	        String barCodeConvert =null;
			session.beginTransaction();
			try{
				if(receiptId!=null && !receiptId.equals("")){
					if(receiptId.startsWith("AUPH")){
						pharmacyReturnList = (ArrayList<PharmacyStockIssueItemTbl>) session.createQuery("from PharmacyStockIssueItemTbl p where p.pharStockIssueHeaderTbl.authorizeHeaderTbl.authorizeHeaderId='"+receiptId+"' and p.confirmQuantity >= p.returnQuantity").list();
					}else{
						pharmacyReturnList = (ArrayList<PharmacyStockIssueItemTbl>) session.createQuery("from PharmacyStockIssueItemTbl p where p.pharStockIssueHeaderTbl.paymentDetailsTbl.receiptId='"+receiptId+"' and p.confirmQuantity >= p.returnQuantity").list();
					}
					if(pharmacyReturnList==null || pharmacyReturnList.size()<=0){
						receiptId=receiptId+"SR";
						pharmacyReturnList = (ArrayList<PharmacyStockIssueItemTbl>) session.createQuery("from PharmacyStockIssueItemTbl p where p.pharStockIssueHeaderTbl.stockReductionRefNo='"+receiptId+"' and p.confirmQuantity >= p.returnQuantity").list();
					}
				}
			if(pharmacyReturnList!=null && pharmacyReturnList.size()>0){
				for (int i = 0; i < pharmacyReturnList.size(); i++) {
					PharmacyStockIssueItemTbl pharmacy = pharmacyReturnList.get(i);
					if(pharmacy.getPharStockIssueHeaderTbl()!=null && pharmacy.getPharStockIssueHeaderTbl().getPatientDetailsTbl()!=null){
						patientId = pharmacy.getPharStockIssueHeaderTbl().getPatientDetailsTbl().getPatientId();
						patientName = util.getPatientFullName(pharmacy.getPharStockIssueHeaderTbl().getPatientDetailsTbl());
					}
					if(pharmacy.getPharStockIssueHeaderTbl()!=null){
						episodeId=pharmacy.getPharStockIssueHeaderTbl().getEpisodeDetailsTbl().getEpisodeId();
						date = pharmacy.getPharStockIssueHeaderTbl().getGeneratedTime();
					}
					if(pharmacy.getPharStockIssueHeaderTbl()!=null){
						if(pharmacy.getPharStockIssueHeaderTbl().getEpisodeDetailsTbl().getEpisodeId().contains("RTED")){
							consultantName = pharmacy.getPharStockIssueHeaderTbl().getPrescribedBy();
						}
						else if(pharmacy.getPharStockIssueHeaderTbl().getEpisodeDetailsTbl().getEpisodeId().contains("OP")){
						if(pharmacy.getPharStockIssueHeaderTbl().getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName()!=null){
						consultantName = consultantName+" "+pharmacy.getPharStockIssueHeaderTbl().getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName();
						}
						if(pharmacy.getPatientPrescribeDrugsTbl().getEmpDetailsTblOnBehalfOrderBy().getLastName()!=null){
							consultantName = consultantName+" "+pharmacy.getPharStockIssueHeaderTbl().getEpisodeDetailsTbl().getEmpDetailsTbl().getLastName();
							}
						}
							if(pharmacy.getPharStockIssueHeaderTbl()!=null && pharmacy.getPharStockIssueHeaderTbl().getPatientDetailsTbl().getDob()!=null){
							age5 = pharmacy.getPharStockIssueHeaderTbl().getPatientDetailsTbl().getDob();
							SimpleDateFormat sdf6=new SimpleDateFormat(util.getDateFormat());
							age=sdf6.format(age5);
							age=util.convertDatetoAge(age);
						}
						if(pharmacy.getPharStockIssueHeaderTbl()!=null && pharmacy.getPharStockIssueHeaderTbl().getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()!=null){
							gender=pharmacy.getPharStockIssueHeaderTbl().getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc();
							}
					}
					break;
				}
			}
			session.getTransaction().commit();
			}catch(Exception e){
				session.getTransaction().rollback();
				util.printStackTraceMessage(e);
				log.equals(e);
				
			}
			if(age.equals(""))
			{
				AgeOrGender=AgeOrGender+""+gender;
			}else{
			AgeOrGender=AgeOrGender+""+age+"/"+gender;
			}
			
			//pdf code
			com.lowagie.text.Document document 		=	 new com.lowagie.text.Document(PageSize.A4, 50, 50, 30, 30);
			String str 				=	 path;
			str 					=	 str+"/Prints/PharmacyUnReturnedBill"+receiptId+".pdf";
			PdfWriter.getInstance(document,new FileOutputStream(str));
			document.open();
			
			// logo and address by Rahiman 
			 float[] widthsH={1f};
       	        PdfPTable tableH = new PdfPTable(widthsH);
       	        tableH.getDefaultCell().setBorder(Rectangle.BOX);
       	        tableH.setWidthPercentage(105);
	        EpisodeDetailsTbl episodeDetailsTbl =(EpisodeDetailsTbl)util.getObjectWithTwoConditions("EpisodeDetailsTbl", "episodeId", episodeId, "patientDetailsTbl.patientId", patientId);
			if(episodeDetailsTbl!=null){
				if(deptId2!=0){
      				deptId2=episodeDetailsTbl.getMasterDepartmentTbl().getDeptId();
      				}
			}
	      //Added for barcode by srikar
			 //barcode start here 
           float[] widthBar={1f};
                   PdfPTable tableBar = new PdfPTable(widthBar);
                   tableBar.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
                   tableBar.setWidthPercentage(100);
                   if(episodeDetailsTbl.getPatientDetailsTbl()!=null && episodeDetailsTbl.getPatientDetailsTbl().getBarcode()!=null && !episodeDetailsTbl.getPatientDetailsTbl().getBarcode().equals("")){			
       				 barcode1=Base64.encodeBase64(episodeDetailsTbl.getPatientDetailsTbl().getBarcode());
                        barCodeConvert = new String(barcode1); 
       			
                    byte[] imgCodeDecode = Base64.decodeBase64(barCodeConvert.getBytes()); 
                   Image barCodeImage =Image.getInstance(imgCodeDecode);
                   barCodeImage.scaleToFit(150, 100);
                   PdfPCell  tableBar1  =new PdfPCell(barCodeImage);
                   tableBar1.setFixedHeight(25);
   				tableBar1.setPaddingTop(2);
   				tableBar1.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
   				tableBar1.disableBorderSide(Rectangle.BOX);
   				tableBar.addCell(tableBar1);
                   PdfPCell  tableBar2  =new PdfPCell(new Paragraph(patientId,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
                  tableBar2.disableBorderSide(Rectangle.BOX);
   				tableBar2.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
   				tableBar2.setPaddingTop(0);
   				tableBar2.setPaddingRight(60);
   				tableBar.addCell(tableBar2);
   				 }
	          
	    	Image qrimgH;
	    	int dept=1525;
		 	if(deptId2 == dept ) {    
		 		qrimgH = Image.getInstance(request.getRealPath("/")+"/images/Print_logos/logoAndAddress.png");
            }else{
            	qrimgH = Image.getInstance(request.getRealPath("/")+ "/images/Print_logos/logoAndAddress.png");
	 	    }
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
			
			Paragraph pa1 = new Paragraph(util.getStreetAddress(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			pa1.setAlignment(Element.ALIGN_CENTER);
			
			Paragraph pa11 = new Paragraph(util.getMainAddress(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			pa11.setAlignment(Element.ALIGN_CENTER);
			
			Paragraph pa12 = new Paragraph(util.getPhoneNo(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			pa12.setAlignment(Element.ALIGN_CENTER);
			
			PdfPCell n1M1 	= 	new PdfPCell();
			n1M1.setBorder(PdfPCell.NO_BORDER);
			n1M1.addElement(pa);	
			n1M1.addElement(pa1);	
			n1M1.addElement(pa11);
			n1M1.addElement(pa12);
			//tableH.addCell(n1M1);
			PdfPCell n11HHImg1 = new PdfPCell();
	    	n11HHImg1.setBorder(PdfPCell.NO_BORDER);
			tableH.addCell(n11HHImg1);
		    document.add(tableH);
			
			document.add(new Paragraph("\n"));
			
			document.add(new Paragraph("\n"));

			String reportName	=	"REFUND VOUCHER";
			Paragraph pForm3			=	new Paragraph(reportName ,FontFactory.getFont("Calibri",11,Font.BOLD,Color.BLACK));
			pForm3.setAlignment(Paragraph.ALIGN_CENTER);
			
			String reportName1	=	"PHARMACY UN RETURN BILL";
			Paragraph pForm1			=	new Paragraph(reportName1 ,FontFactory.getFont("Calibri",8,Font.BOLD,Color.BLACK));
			pForm1.setAlignment(Paragraph.ALIGN_CENTER);
			
			document.add(pForm3);
			document.add(pForm1);
			document.add(tableBar);
			document.add(new Paragraph("\n"));
			
			float[] widths={0.50f,0.50f};
			PdfPTable table = new PdfPTable(widths);
			table.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table.setWidthPercentage(100);
			
			PdfPCell a1 =	new PdfPCell(new Paragraph("UH ID	: "+patientId ,FontFactory.getFont("Calibri",12,Font.NORMAL,Color.BLACK)));
			PdfPCell a2 =	new PdfPCell(new Paragraph("Bill No		: "+receiptId ,FontFactory.getFont("Calibri",12,Font.NORMAL,Color.BLACK)));
			table.addCell(a1);
			table.addCell(a2);
			
			PdfPCell b1 =	new PdfPCell(new Paragraph("Patient Name: "+patientName ,FontFactory.getFont("Calibri",12,Font.NORMAL,Color.BLACK)));
			PdfPCell b2 =	new PdfPCell(new Paragraph("Date : "+sdf.format(date) ,FontFactory.getFont("Calibri",12,Font.NORMAL,Color.BLACK)));
			table.addCell(b1);
			table.addCell(b2);
			
			PdfPCell c1 =	new PdfPCell(new Paragraph("Doctor Name :  "+consultantName ,FontFactory.getFont("Calibri",12,Font.NORMAL,Color.BLACK)));
			PdfPCell  c2 =	new PdfPCell(new  Paragraph("Age/Gender :  "+AgeOrGender ,FontFactory.getFont("Calibri",12,Font.NORMAL,Color.BLACK)));
			table.addCell(c1);
			table.addCell(c2);
			
			document.add(table);
			document.add(new Paragraph("\n"));
			float[] widths1={0.10f,0.45f,0.20f,0.20f,0.25f,0.30f,0.15f,0.20f,0.20f,0.20f,0.20f,0.20f,0.20f,0.20f,0.20f};
			float[] emptyWidths={0.10f,0.45f,0.20f,0.20f,0.25f,0.30f,0.15f,0.20f,0.40f,0.40f,0.40f,0.20f};
			PdfPTable table1 = new PdfPTable(widths1);
			table1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table1.setWidthPercentage(100);
			PdfPTable tableEmpty = new PdfPTable(emptyWidths);
			tableEmpty.setWidthPercentage(100);
			PdfPCell  e0 = new PdfPCell(new Paragraph("S.No" ,FontFactory.getFont("Calibri",8,Font.BOLD,Color.BLACK)));
			PdfPCell  e1 = new PdfPCell(new Paragraph("DESCRIPTION" ,FontFactory.getFont("Calibri",8,Font.BOLD,Color.BLACK)));
			PdfPCell  e2 = new PdfPCell(new Paragraph("SCH" ,FontFactory.getFont("Calibri",8,Font.BOLD,Color.BLACK)));
			PdfPCell  e3 = new PdfPCell(new Paragraph("Batch No" ,FontFactory.getFont("Calibri",8,Font.BOLD,Color.BLACK)));
			PdfPCell  e4 = new PdfPCell(new Paragraph("Exp. Date" ,FontFactory.getFont("Calibri",8,Font.BOLD,Color.BLACK)));
			PdfPCell  e5 = new PdfPCell(new Paragraph("Qty" ,FontFactory.getFont("Calibri",8,Font.BOLD,Color.BLACK)));
			PdfPCell  e6 = new PdfPCell(new Paragraph("Unit Price" ,FontFactory.getFont("Calibri",8,Font.BOLD,Color.BLACK)));
			PdfPCell  e7 = new PdfPCell(new Paragraph("Total" ,FontFactory.getFont("Calibri",8,Font.BOLD,Color.BLACK)));
			
			PdfPCell  f8 = new PdfPCell(new Paragraph("(%)" ,FontFactory.getFont("Calibri",8,Font.BOLD,Color.BLACK)));
			PdfPCell  f9 = new PdfPCell(new Paragraph("Amt" ,FontFactory.getFont("Calibri",8,Font.BOLD,Color.BLACK)));
			PdfPCell  f14 = new PdfPCell(new Paragraph("HSN Code" ,FontFactory.getFont("Calibri",8,Font.BOLD,Color.BLACK)));
			e0.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e1.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e2.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e3.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e4.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e5.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e6.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e7.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			f8.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			f9.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			//f10.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			//f11.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			//f12.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			//f13.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			f14.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e0.disableBorderSide(Rectangle.TOP);
			e1.disableBorderSide(Rectangle.TOP);
			e2.disableBorderSide(Rectangle.TOP);
			e3.disableBorderSide(Rectangle.TOP);
			e4.disableBorderSide(Rectangle.TOP);
			e5.disableBorderSide(Rectangle.TOP);
			e6.disableBorderSide(Rectangle.TOP);
			e7.disableBorderSide(Rectangle.TOP);
			f14.disableBorderSide(Rectangle.TOP);
			 
			table1.addCell(e0);
			table1.addCell(e1);
			table1.addCell(f14);
			table1.addCell(e2);
			table1.addCell(e3);
			table1.addCell(e4);
			table1.addCell(e5);
			table1.addCell(e6);
			
			table1.addCell(f8);
			table1.addCell(f9);
			table1.addCell(f8);
			table1.addCell(f9);
			table1.addCell(f8);
			table1.addCell(f9);
			
			table1.addCell(e7);
			//document.add(table1);
			int sNo=0,qty=0;
			double mrp = 0.0,total=0.0,discAmnt=0.00,grandTotal = 0.0, rate=0.0,rateTot=0.0,grandRateTot=0.0,grandSgstFinal=0.0,grandCgstFinal=0.0,grandIgstFinal=0.0;
			Date expDate = null;
			String matDesc = "",batchNo = "";
			if(pharmacyReturnList!=null && pharmacyReturnList.size()>0){
				for (PharmacyStockIssueItemTbl pharmacy : pharmacyReturnList) {
					sNo = sNo+1;
					PdfPCell  e10 = new PdfPCell(new Paragraph(""+sNo ,FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK)));
					matDesc = "";
					if(pharmacy.getMsMatServiceHeaderSpTbl()!=null){
						matDesc = pharmacy.getMsMatServiceHeaderSpTbl().getMaterialDesc();
					}
					PdfPCell  e11 = new PdfPCell(new Paragraph(matDesc ,FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK)));
					//SCH
					PdfPCell  e12 = new PdfPCell(new Paragraph("" ,FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK)));
					batchNo = "";
					if(pharmacy.getBatchNo()!=null){
						batchNo =  pharmacy.getBatchNo();
					}
					PdfPCell  e13 = new PdfPCell(new Paragraph(batchNo ,FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK)));
					if(pharmacy.getExpDate()!=null){
						expDate =  pharmacy.getExpDate();
					}
					PdfPCell  e14 = new PdfPCell(new Paragraph(sdf.format(expDate) ,FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK)));
					qty = 0;
					mrp = 0;
					if(pharmacy.getConfirmQuantity()!=null && pharmacy.getReturnQuantity()!=null){
						qty = pharmacy.getConfirmQuantity()-pharmacy.getReturnQuantity();
					}else{
						qty = pharmacy.getConfirmQuantity();
					}
					PdfPCell  e15 = new PdfPCell(new Paragraph(""+qty ,FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK)));
					if(pharmacy.getMrp()!=null){
						mrp	= pharmacy.getMrp();
					}
					PdfPCell  e16 = new PdfPCell(new Paragraph(""+mrp ,FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK)));
					
					total 		= 	qty*mrp;
					grandTotal	=	grandTotal + total;
					
					//cgst per
					Double cgstPer=0.0,sgstPer=0.0,igstPer=0.0; 
					if(pharmacy.getCgstTaxId()!=null){
						cgstPer = pharmacy.getCgstTaxId().getTaxRate();
					}
					//sgstPer
					if(pharmacy.getSgstTaxId()!=null){
						sgstPer = pharmacy.getSgstTaxId().getTaxRate();
					}
					//igstPEr
					if(pharmacy.getIgstTaxId()!=null){
						igstPer = pharmacy.getIgstTaxId().getTaxRate();
					}
					double cgstAmt=0.0,sgstAmt=0.0,igstAmt=0.0,val=0.0;
					if(pharmacy.getReturnQuantity()!=null){
						if(pharmacy.getDiscPer()!=null){
							discAmnt	=	discAmnt + (Math.round(total*(pharmacy.getDiscPer()/100) * 100.0)/100.0);
							//after discount gstrev calculation
							
							
						}
					}else{
						if(pharmacy.getDiscAmt()!=null){
							discAmnt	=	discAmnt + pharmacy.getDiscAmt();
						}
					}
					val =	(((qty*mrp)-discAmnt)/(100+sgstPer+cgstPer+igstPer)*100);
					cgstAmt 	=  ((val)*cgstPer)/100;
					sgstAmt 	=  ((val)*sgstPer)/100;
					igstAmt 	=  ((val)*igstPer)/100;
					String hsnCode="";
					if(pharmacy.getMsMatServiceHeaderSpTbl()!=null && pharmacy.getMsMatServiceHeaderSpTbl().getHsnCode()!=null && !pharmacy.getMsMatServiceHeaderSpTbl().getHsnCode().equals("")){
						hsnCode = pharmacy.getMsMatServiceHeaderSpTbl().getHsnCode();
					}
					if(pharmacy.getRateWiseAmt()!=null){
						rate = pharmacy.getRateWiseAmt();
					}
					rateTot = qty* rate;
					grandRateTot = grandRateTot+rateTot;
					if(grandTotal>0){
						grandSgstFinal = grandSgstFinal+sgstAmt;
						grandCgstFinal = grandCgstFinal+cgstAmt;
						grandIgstFinal = grandIgstFinal+igstAmt;
					}
					
					PdfPCell  e17 = new PdfPCell(new Paragraph(""+cgstPer ,FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK)));
					PdfPCell  f18 = new PdfPCell(new Paragraph(""+sgstPer ,FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK)));
					PdfPCell  f19 = new PdfPCell(new Paragraph(""+igstPer ,FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK)));
					PdfPCell  f20 = new PdfPCell(new Paragraph(""+df.format(cgstAmt) ,FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK)));
					PdfPCell  f21 = new PdfPCell(new Paragraph(""+df.format(sgstAmt) ,FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK)));
					PdfPCell  f22 = new PdfPCell(new Paragraph(""+df.format(igstAmt) ,FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK)));
					PdfPCell  f23 = new PdfPCell(new Paragraph(""+hsnCode ,FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK)));
					//tot
					PdfPCell  f24 = new PdfPCell(new Paragraph(""+df.format(total) ,FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK)));
					
					
					e10.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					e11.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					e12.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					e13.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					e14.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					e15.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					e16.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					e17.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					f18.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					f19.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					f20.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					f21.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					f22.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					f23.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					f24.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					table1.addCell(e10);
					table1.addCell(e11);
					table1.addCell(f23);
					table1.addCell(e12);
					table1.addCell(e13);
					table1.addCell(e14);
					table1.addCell(e15);
					table1.addCell(e16);
					table1.addCell(e17);
					table1.addCell(f20);
					table1.addCell(f18);
					table1.addCell(f21);
					table1.addCell(f19);
					table1.addCell(f22);
					table1.addCell(f24);
				}
				PdfPCell  d1 = new PdfPCell(new Paragraph(" ",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
				PdfPCell  cg = new PdfPCell(new Paragraph("CGST",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
				PdfPCell  sg = new PdfPCell(new Paragraph("SGST",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
				PdfPCell  ig = new PdfPCell(new Paragraph("IGST",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
				d1.disableBorderSide(Rectangle.BOTTOM);
				cg.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				sg.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				ig.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				tableEmpty.addCell(d1);
				tableEmpty.addCell(d1);
				tableEmpty.addCell(d1);
				tableEmpty.addCell(d1);
				tableEmpty.addCell(d1);
				tableEmpty.addCell(d1);
				tableEmpty.addCell(d1);
				tableEmpty.addCell(d1);
				tableEmpty.addCell(cg);
				tableEmpty.addCell(sg);
				tableEmpty.addCell(ig);
				tableEmpty.addCell(d1);
				
				document.add(tableEmpty);
			}
			document.add(table1);
			
			
			float[] widths2 = {0.55f,0.30f,0.15f};
			PdfPTable table2 = new PdfPTable(widths2);        
			table2.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table2.setWidthPercentage(100);
			
			PdfPTable table525 = new PdfPTable(widths2);        
			table2.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table2.setWidthPercentage(100);
			
			if(grandTotal>0){
				
				//subtotal
				PdfPCell  m11  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
				PdfPCell  m21  =new PdfPCell(new Paragraph("Sub Total",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
				PdfPCell  m31  =new PdfPCell(new Paragraph(""+df.format(grandTotal),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
				m31.disableBorderSide(Rectangle.BOX);
				m21.disableBorderSide(Rectangle.BOX);
				m11.disableBorderSide(Rectangle.BOX);
				table525.addCell(m11);
				table525.addCell(m21);
				table525.addCell(m31);
				
				//Discount
				PdfPCell  m111  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
				PdfPCell  m211  =new PdfPCell(new Paragraph("Discount",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
				PdfPCell  m311  =new PdfPCell(new Paragraph(""+df.format(discAmnt),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
				m311.disableBorderSide(Rectangle.BOX);
				m211.disableBorderSide(Rectangle.BOX);
				m111.disableBorderSide(Rectangle.BOX);
				table525.addCell(m111);
				table525.addCell(m211);
				table525.addCell(m311);
				
				//Total Bill Value
				PdfPCell  m1111  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
				PdfPCell  m2111  =new PdfPCell(new Paragraph("Tot Bill Value",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
				PdfPCell  m3111  =new PdfPCell(new Paragraph(""+df.format(Math.round(grandTotal-discAmnt)),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
				m3111.disableBorderSide(Rectangle.BOX);
				m2111.disableBorderSide(Rectangle.BOX);
				m1111.disableBorderSide(Rectangle.BOX);
				table525.addCell(m1111);
				table525.addCell(m2111);
				table525.addCell(m3111);
				
				document.add(table525);
				document.add(new Paragraph("_________________________________________________________________________"));
				document.add(new Paragraph("\n"));
				
				PdfPCell  f1  = new PdfPCell(new Paragraph("",FontFactory.getFont("Calibri",10,Font.NORMAL,Color.BLACK)));
				PdfPCell  f2  = new PdfPCell(new Paragraph("Net Amount",FontFactory.getFont("Calibri",10,Font.BOLD,Color.BLACK)));
				PdfPCell  f3  = new PdfPCell(new Paragraph(""+df.format(grandTotal-grandIgstFinal-grandCgstFinal-grandSgstFinal-discAmnt),FontFactory.getFont("Calibri",10,Font.BOLD,Color.BLACK)));
				f3.disableBorderSide(Rectangle.BOX);
				f2.disableBorderSide(Rectangle.BOX);
				f1.disableBorderSide(Rectangle.BOX);
				table2.addCell(f1);
				table2.addCell(f2);
				table2.addCell(f3);
			}else{
				PdfPCell  f1  = new PdfPCell(new Paragraph("",FontFactory.getFont("Calibri",10,Font.NORMAL,Color.BLACK)));
				PdfPCell  f2  = new PdfPCell(new Paragraph("Net Amount",FontFactory.getFont("Calibri",10,Font.BOLD,Color.BLACK)));
				PdfPCell  f3  = new PdfPCell(new Paragraph(""+df.format(grandTotal),FontFactory.getFont("Calibri",10,Font.BOLD,Color.BLACK)));
				f3.disableBorderSide(Rectangle.BOX);
				f2.disableBorderSide(Rectangle.BOX);
				f1.disableBorderSide(Rectangle.BOX);
				table2.addCell(f1);
				table2.addCell(f2);
				table2.addCell(f3);
			}
			
			//cgsttot
			PdfPCell  f101  = new PdfPCell(new Paragraph("",FontFactory.getFont("Calibri",10,Font.NORMAL,Color.BLACK)));
			PdfPCell  f20  = new PdfPCell(new Paragraph("CGST Amount",FontFactory.getFont("Calibri",10,Font.BOLD,Color.BLACK)));
			PdfPCell  f30  = new PdfPCell(new Paragraph(""+df.format(grandCgstFinal),FontFactory.getFont("Calibri",10,Font.BOLD,Color.BLACK)));
			f30.disableBorderSide(Rectangle.BOX);
			f20.disableBorderSide(Rectangle.BOX);
			f101.disableBorderSide(Rectangle.BOX);
			table2.addCell(f101);
			table2.addCell(f20);
			table2.addCell(f30);
			//sgsttot
			PdfPCell  f111  = new PdfPCell(new Paragraph("",FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
			PdfPCell  f21  = new PdfPCell(new Paragraph("SGST Amount",FontFactory.getFont("Calibri",10,Font.BOLD,Color.BLACK)));
			PdfPCell  f31  = new PdfPCell(new Paragraph(""+df.format(grandSgstFinal),FontFactory.getFont("Calibri",10,Font.BOLD,Color.BLACK)));
			f31.disableBorderSide(Rectangle.BOX);
			f21.disableBorderSide(Rectangle.BOX);
			f111.disableBorderSide(Rectangle.BOX);
			table2.addCell(f111);
			table2.addCell(f21);
			table2.addCell(f31);
			//igsttot
			PdfPCell  f121  = new PdfPCell(new Paragraph("",FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
			PdfPCell  f22 = new PdfPCell(new Paragraph("IGST Amount",FontFactory.getFont("Calibri",10,Font.BOLD,Color.BLACK)));
			PdfPCell  f32  = new PdfPCell(new Paragraph(""+df.format(grandIgstFinal),FontFactory.getFont("Calibri",10,Font.BOLD,Color.BLACK)));
			f32.disableBorderSide(Rectangle.BOX);
			f22.disableBorderSide(Rectangle.BOX);
			f121.disableBorderSide(Rectangle.BOX);
			table2.addCell(f121);
			table2.addCell(f22);
			table2.addCell(f32);
			
			PdfPCell  h1  = new PdfPCell(new Paragraph("",FontFactory.getFont("Calibri",10,Font.NORMAL,Color.BLACK)));
			PdfPCell  h2  = new PdfPCell(new Paragraph("Total Amount",FontFactory.getFont("Calibri",10,Font.BOLD,Color.BLACK)));
			PdfPCell  h3  = new PdfPCell(new Paragraph(""+df.format(Math.round(grandTotal-discAmnt)),FontFactory.getFont("Calibri",10,Font.BOLD,Color.BLACK)));
			h3.disableBorderSide(Rectangle.BOX);
			h2.disableBorderSide(Rectangle.BOX);
			h1.disableBorderSide(Rectangle.BOX);
			table2.addCell(h1);
			table2.addCell(h2);
			table2.addCell(h3);
			document.add(table2);
			
			document.add(new Paragraph("\n"));
			Paragraph i1 =new  Paragraph("Received with Thanks From "+patientName+" an amount of Rs "+df.format(Math.round(grandTotal-discAmnt))+" /-",FontFactory.getFont("Calibri",12,Font.NORMAL,Color.BLACK));
			document.add(i1);
			
			float[] widths3 = {100};
			PdfPTable table3 = new PdfPTable(widths3);
			table3.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table3.setWidthPercentage(100);
			PdfPCell j3 = new PdfPCell(new  Paragraph(""+EmpCode,FontFactory.getFont("Calibri",12,Font.NORMAL,Color.BLACK)));
			j3.disableBorderSide(Rectangle.BOX);
			j3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			table3.addCell(j3);
			document.add(table3);
			
			document.add(new Paragraph("\n"));
			Paragraph para1 =new  Paragraph("Price inclusive of Surcharge & Taxes. Goods once sold will not be taken back.",FontFactory.getFont("Calibri",10,Font.NORMAL,Color.BLACK));
			para1.setAlignment(Paragraph.ALIGN_LEFT);
			document.add(para1);
			Paragraph para2 =new  Paragraph("Please consult with Physician before use.",FontFactory.getFont("Calibri",10,Font.NORMAL,Color.BLACK));
			para2.setAlignment(Paragraph.ALIGN_LEFT);
			document.add(para2);
			document.add(new Paragraph("\n"));
			Paragraph para3 =new  Paragraph("Thank you for choosing "+util.getHospitals()+".",FontFactory.getFont("Calibri",10,Font.NORMAL,Color.BLACK));
			para3.setAlignment(Paragraph.ALIGN_CENTER);
			document.add(para3);
			
			document.close();	
			
		}catch(Exception e){
			util.printStackTraceMessage(e);
			session.getTransaction().rollback();
			log.equals(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return receiptId;
		}
	public String printForPharmacyUnReturnedwithoutLogo(String receiptId, String genBy,String path,String EmpCode){
		Session session  = HibernateUtil.getSessionFactory().openSession();
		ArrayList<PharmacyStockIssueItemTbl> pharmacyReturnList = null;
		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
		DecimalFormat df = new DecimalFormat("#0.00");
		try{
			String patientId = "",patientName = "";
			String episodeId = "";
			String consultantName="";
			String age="";
			String gender="";
			String AgeOrGender="";
			Date date = null;
			Date age5=null;
			byte[] barcode1;
	        String barCodeConvert =null;
			session.beginTransaction();
			try{
				if(receiptId!=null && !receiptId.equals("")){
					if(receiptId.startsWith("AUPH")){
						pharmacyReturnList = (ArrayList<PharmacyStockIssueItemTbl>) session.createQuery("from PharmacyStockIssueItemTbl p where p.pharStockIssueHeaderTbl.authorizeHeaderTbl.authorizeHeaderId='"+receiptId+"' and p.confirmQuantity >= p.returnQuantity").list();
					}else{
						pharmacyReturnList = (ArrayList<PharmacyStockIssueItemTbl>) session.createQuery("from PharmacyStockIssueItemTbl p where p.pharStockIssueHeaderTbl.paymentDetailsTbl.receiptId='"+receiptId+"' and p.confirmQuantity >= p.returnQuantity").list();
					}
					if(pharmacyReturnList==null || pharmacyReturnList.size()<=0){
						receiptId=receiptId+"SR";
						pharmacyReturnList = (ArrayList<PharmacyStockIssueItemTbl>) session.createQuery("from PharmacyStockIssueItemTbl p where p.pharStockIssueHeaderTbl.stockReductionRefNo='"+receiptId+"' and p.confirmQuantity >= p.returnQuantity").list();
					}
				}
			if(pharmacyReturnList!=null && pharmacyReturnList.size()>0){
				for (int i = 0; i < pharmacyReturnList.size(); i++) {
					PharmacyStockIssueItemTbl pharmacy = pharmacyReturnList.get(i);
					if(pharmacy.getPharStockIssueHeaderTbl()!=null && pharmacy.getPharStockIssueHeaderTbl().getPatientDetailsTbl()!=null){
						patientId = pharmacy.getPharStockIssueHeaderTbl().getPatientDetailsTbl().getPatientId();
						patientName = util.getPatientFullName(pharmacy.getPharStockIssueHeaderTbl().getPatientDetailsTbl());
					}
					if(pharmacy.getPharStockIssueHeaderTbl()!=null){
						date = pharmacy.getPharStockIssueHeaderTbl().getGeneratedTime();
					}
					if(pharmacy.getPharStockIssueHeaderTbl()!=null){
						if(pharmacy.getPharStockIssueHeaderTbl().getEpisodeDetailsTbl().getEpisodeId().contains("RTED")){
							consultantName = pharmacy.getPharStockIssueHeaderTbl().getPrescribedBy();
						}
						else if(pharmacy.getPharStockIssueHeaderTbl().getEpisodeDetailsTbl().getEpisodeId().contains("OP")){
						if(pharmacy.getPharStockIssueHeaderTbl().getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName()!=null){
						consultantName = consultantName+" "+pharmacy.getPharStockIssueHeaderTbl().getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName();
						}
						if(pharmacy.getPatientPrescribeDrugsTbl().getEmpDetailsTblOnBehalfOrderBy().getLastName()!=null){
							consultantName = consultantName+" "+pharmacy.getPharStockIssueHeaderTbl().getEpisodeDetailsTbl().getEmpDetailsTbl().getLastName();
							}
						}
							if(pharmacy.getPharStockIssueHeaderTbl()!=null && pharmacy.getPharStockIssueHeaderTbl().getPatientDetailsTbl().getDob()!=null){
							age5 = pharmacy.getPharStockIssueHeaderTbl().getPatientDetailsTbl().getDob();
							SimpleDateFormat sdf6=new SimpleDateFormat(util.getDateFormat());
							age=sdf6.format(age5);
							age=util.convertDatetoAge(age);
						}
						if(pharmacy.getPharStockIssueHeaderTbl()!=null && pharmacy.getPharStockIssueHeaderTbl().getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()!=null){
							gender=pharmacy.getPharStockIssueHeaderTbl().getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc();
							}
					}
					break;
				}
			}
			session.getTransaction().commit();
			}catch(Exception e){
				session.getTransaction().rollback();
				util.printStackTraceMessage(e);
				log.equals(e);
				
			}
			
			if(age.equals(""))
			{
				AgeOrGender=AgeOrGender+""+gender;
			}else{
			AgeOrGender=AgeOrGender+""+age+"/"+gender;
			}
			
			//pdf code
			com.lowagie.text.Document document 		=	 new com.lowagie.text.Document(PageSize.A4, 50, 50, 30, 30);
			String str 				=	 path;
			str 					=	 str+"/Prints/PharmacyUnReturnedBillwithoutLogo"+receiptId+".pdf";
			PdfWriter.getInstance(document,new FileOutputStream(str));
			document.open();
			
			//Added for barcode by srikar
			 //barcode start here 
           float[] widthBar={1f};
                   PdfPTable tableBar = new PdfPTable(widthBar);
                   tableBar.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
                   tableBar.setWidthPercentage(100);
                   EpisodeDetailsTbl episodeDetailsTbl =(EpisodeDetailsTbl)util.getObjectWithTwoConditions("EpisodeDetailsTbl", "episodeId", episodeId, "patientDetailsTbl.patientId", patientId);
                   if(episodeDetailsTbl.getPatientDetailsTbl().getBarcode()!=null && !episodeDetailsTbl.getPatientDetailsTbl().getBarcode().equals("")){			
       				 barcode1=Base64.encodeBase64(episodeDetailsTbl.getPatientDetailsTbl().getBarcode());
                        barCodeConvert = new String(barcode1); 
       			
                    byte[] imgCodeDecode = Base64.decodeBase64(barCodeConvert.getBytes()); 
                   Image barCodeImage =Image.getInstance(imgCodeDecode);
                   barCodeImage.scaleToFit(150, 100);
                   PdfPCell  tableBar1  =new PdfPCell(barCodeImage);
                   tableBar1.setFixedHeight(25);
   				tableBar1.setPaddingTop(2);
   				tableBar1.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
   				tableBar1.disableBorderSide(Rectangle.BOX);
   				tableBar.addCell(tableBar1);
                   PdfPCell  tableBar2  =new PdfPCell(new Paragraph(patientId,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
                  tableBar2.disableBorderSide(Rectangle.BOX);
   				tableBar2.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
   				tableBar2.setPaddingTop(0);
   				tableBar2.setPaddingRight(60);
   				tableBar.addCell(tableBar2);
   				 }
               //barcode end here
			// logo and address by Rahiman 
			 float[] widthsH={1f};
       	        PdfPTable tableH = new PdfPTable(widthsH);
       	        tableH.getDefaultCell().setBorder(Rectangle.BOX);
       	        tableH.setWidthPercentage(105);
       	    	Image qrimgH;
       			qrimgH = Image.getInstance(path+"/images/Print_logos/logoAndAddress.png");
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
			
			Paragraph pa1 = new Paragraph(util.getStreetAddress(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			pa1.setAlignment(Element.ALIGN_CENTER);
			
			Paragraph pa11 = new Paragraph(util.getMainAddress(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			pa11.setAlignment(Element.ALIGN_CENTER);
			
			Paragraph pa12 = new Paragraph(util.getPhoneNo(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			pa12.setAlignment(Element.ALIGN_CENTER);
			
			PdfPCell n1M1 	= 	new PdfPCell();
			n1M1.setBorder(PdfPCell.NO_BORDER);
			n1M1.addElement(pa);	
			n1M1.addElement(pa1);	
			n1M1.addElement(pa11);
			n1M1.addElement(pa12);
			//tableH.addCell(n1M1);
			PdfPCell n11HHImg1 = new PdfPCell();
	    	n11HHImg1.setBorder(PdfPCell.NO_BORDER);
			tableH.addCell(n11HHImg1);
		   
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			
			String reportName	=	"REFUND VOUCHER";
			Paragraph pForm3			=	new Paragraph(reportName ,FontFactory.getFont("Calibri",11,Font.BOLD,Color.BLACK));
			pForm3.setAlignment(Paragraph.ALIGN_CENTER);
			
			String reportName1	=	"PHARMACY UN RETURN BILL";
			Paragraph pForm1			=	new Paragraph(reportName1 ,FontFactory.getFont("Calibri",8,Font.BOLD,Color.BLACK));
			pForm1.setAlignment(Paragraph.ALIGN_CENTER);
			
			
			document.add(pForm3);
			document.add(pForm1);
			document.add(tableBar);
			document.add(new Paragraph("\n"));
			
			float[] widths={0.50f,0.50f};
			PdfPTable table = new PdfPTable(widths);
			table.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table.setWidthPercentage(100);
			
			PdfPCell a1 =	new PdfPCell(new Paragraph("UH ID	: "+patientId ,FontFactory.getFont("Calibri",12,Font.NORMAL,Color.BLACK)));
			PdfPCell a2 =	new PdfPCell(new Paragraph("Bill No		: "+receiptId ,FontFactory.getFont("Calibri",12,Font.NORMAL,Color.BLACK)));
			table.addCell(a1);
			table.addCell(a2);
			
			PdfPCell b1 =	new PdfPCell(new Paragraph("Patient Name: "+patientName ,FontFactory.getFont("Calibri",12,Font.NORMAL,Color.BLACK)));
			PdfPCell b2 =	new PdfPCell(new Paragraph("Date : "+sdf.format(date) ,FontFactory.getFont("Calibri",12,Font.NORMAL,Color.BLACK)));
			table.addCell(b1);
			table.addCell(b2);
			
			PdfPCell c1 =	new PdfPCell(new Paragraph("Doctor Name :  "+consultantName ,FontFactory.getFont("Calibri",12,Font.NORMAL,Color.BLACK)));
			PdfPCell c2 =	new PdfPCell(new Paragraph("Age/Gender :  "+AgeOrGender ,FontFactory.getFont("Calibri",12,Font.NORMAL,Color.BLACK)));
			table.addCell(c1);
			table.addCell(c2);
			
			document.add(table);
			document.add(new Paragraph("\n"));
			
			float[] widths1={0.10f,0.45f,0.20f,0.20f,0.25f,0.30f,0.15f,0.20f,0.20f,0.20f,0.20f,0.20f,0.20f,0.20f,0.20f};
			float[] emptyWidths={0.10f,0.45f,0.20f,0.20f,0.25f,0.30f,0.15f,0.20f,0.40f,0.40f,0.40f,0.20f};
			PdfPTable table1 = new PdfPTable(widths1);
			table1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table1.setWidthPercentage(100);
			PdfPTable tableEmpty = new PdfPTable(emptyWidths);
			tableEmpty.setWidthPercentage(100);
			PdfPCell  e0 = new PdfPCell(new Paragraph("S.No" ,FontFactory.getFont("Calibri",8,Font.BOLD,Color.BLACK)));
			PdfPCell  e1 = new PdfPCell(new Paragraph("DESCRIPTION" ,FontFactory.getFont("Calibri",8,Font.BOLD,Color.BLACK)));
			PdfPCell  e2 = new PdfPCell(new Paragraph("SCH" ,FontFactory.getFont("Calibri",8,Font.BOLD,Color.BLACK)));
			PdfPCell  e3 = new PdfPCell(new Paragraph("Batch No" ,FontFactory.getFont("Calibri",8,Font.BOLD,Color.BLACK)));
			PdfPCell  e4 = new PdfPCell(new Paragraph("Exp. Date" ,FontFactory.getFont("Calibri",8,Font.BOLD,Color.BLACK)));
			PdfPCell  e5 = new PdfPCell(new Paragraph("Qty" ,FontFactory.getFont("Calibri",8,Font.BOLD,Color.BLACK)));
			PdfPCell  e6 = new PdfPCell(new Paragraph("Unit Price" ,FontFactory.getFont("Calibri",8,Font.BOLD,Color.BLACK)));
			PdfPCell  e7 = new PdfPCell(new Paragraph("Total" ,FontFactory.getFont("Calibri",8,Font.BOLD,Color.BLACK)));
			
			PdfPCell  f8 = new PdfPCell(new Paragraph("(%)" ,FontFactory.getFont("Calibri",8,Font.BOLD,Color.BLACK)));
			PdfPCell  f9 = new PdfPCell(new Paragraph("Amt" ,FontFactory.getFont("Calibri",8,Font.BOLD,Color.BLACK)));
			PdfPCell  f14 = new PdfPCell(new Paragraph("HSN Code" ,FontFactory.getFont("Calibri",8,Font.BOLD,Color.BLACK)));
			e0.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e1.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e2.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e3.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e4.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e5.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e6.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e7.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			f8.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			f9.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			f14.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e0.disableBorderSide(Rectangle.TOP);
			e1.disableBorderSide(Rectangle.TOP);
			e2.disableBorderSide(Rectangle.TOP);
			e3.disableBorderSide(Rectangle.TOP);
			e4.disableBorderSide(Rectangle.TOP);
			e5.disableBorderSide(Rectangle.TOP);
			e6.disableBorderSide(Rectangle.TOP);
			e7.disableBorderSide(Rectangle.TOP);
			f14.disableBorderSide(Rectangle.TOP);
			
			table1.addCell(e0);
			table1.addCell(e1);
			table1.addCell(f14);
			table1.addCell(e2);
			table1.addCell(e3);
			table1.addCell(e4);
			table1.addCell(e5);
			table1.addCell(e6);
			
			table1.addCell(f8);
			table1.addCell(f9);
			table1.addCell(f8);
			table1.addCell(f9);
			table1.addCell(f8);
			table1.addCell(f9);
			table1.addCell(e7);
			
			int sNo=0,qty=0;
			double mrp = 0.0,total=0.0,discAmnt=0.00,grandTotal = 0.0,rate=0.0,rateTot=0.0,grandRateTot=0.0,grandSgstFinal=0.0,grandCgstFinal=0.0,grandIgstFinal=0.0;
			Date expDate = null;
			String matDesc = "",batchNo = "";
			if(pharmacyReturnList!=null && pharmacyReturnList.size()>0){
				for (PharmacyStockIssueItemTbl pharmacy : pharmacyReturnList) {
					sNo = sNo+1;
					PdfPCell  e10 = new PdfPCell(new Paragraph(""+sNo ,FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK)));
					matDesc = "";
					if(pharmacy.getMsMatServiceHeaderSpTbl()!=null){
						matDesc = pharmacy.getMsMatServiceHeaderSpTbl().getMaterialDesc();
					}
					PdfPCell  e11 = new PdfPCell(new Paragraph(matDesc ,FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK)));
					//SCH
					PdfPCell  e12 = new PdfPCell(new Paragraph("" ,FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK)));
					batchNo = "";
					if(pharmacy.getBatchNo()!=null){
						batchNo =  pharmacy.getBatchNo();
					}
					PdfPCell  e13 = new PdfPCell(new Paragraph(batchNo ,FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK)));
					if(pharmacy.getExpDate()!=null){
						expDate =  pharmacy.getExpDate();
					}
					PdfPCell  e14 = new PdfPCell(new Paragraph(sdf.format(expDate) ,FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK)));
					qty = 0;
					mrp = 0;
					if(pharmacy.getConfirmQuantity()!=null && pharmacy.getReturnQuantity()!=null){
						qty = pharmacy.getConfirmQuantity()-pharmacy.getReturnQuantity();
					}else{
						qty = pharmacy.getConfirmQuantity();
					}
					PdfPCell  e15 = new PdfPCell(new Paragraph(""+qty ,FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK)));
					if(pharmacy.getMrp()!=null){
						mrp	= pharmacy.getMrp();
					}
					PdfPCell  e16 = new PdfPCell(new Paragraph(""+mrp ,FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK)));
					
					total 		= 	qty*mrp;
					grandTotal	=	grandTotal + total;
					
					//cgst per
					Double cgstPer=0.0,sgstPer=0.0,igstPer=0.0; 
					if(pharmacy.getCgstTaxId()!=null){
						cgstPer = pharmacy.getCgstTaxId().getTaxRate();
					}
					//sgstPer
					if(pharmacy.getSgstTaxId()!=null){
						sgstPer = pharmacy.getSgstTaxId().getTaxRate();
					}
					//igstPEr
					if(pharmacy.getIgstTaxId()!=null){
						igstPer = pharmacy.getIgstTaxId().getTaxRate();
					}
					//cgst amt
					double cgstAmt=0.0,sgstAmt=0.0,igstAmt=0.0,val=0.0;
					if(pharmacy.getReturnQuantity()!=null){
						if(pharmacy.getDiscPer()!=null){
							discAmnt	=	discAmnt + (Math.round(total*(pharmacy.getDiscPer()/100) * 100.0)/100.0);
						}
					}else{
						if(pharmacy.getDiscAmt()!=null){
							discAmnt	=	discAmnt + pharmacy.getDiscAmt();
						}
					}
					val =	(((qty*mrp)-discAmnt)/(100+sgstPer+cgstPer+igstPer)*100);
					cgstAmt 	=  ((val)*cgstPer)/100;
					sgstAmt 	=  ((val)*sgstPer)/100;
					igstAmt 	=  ((val)*igstPer)/100;
					String hsnCode="";
					if(pharmacy.getMsMatServiceHeaderSpTbl()!=null && pharmacy.getMsMatServiceHeaderSpTbl().getHsnCode()!=null && !pharmacy.getMsMatServiceHeaderSpTbl().getHsnCode().equals("")){
						hsnCode = pharmacy.getMsMatServiceHeaderSpTbl().getHsnCode();
					}
					if(pharmacy.getRateWiseAmt()!=null){
						rate = pharmacy.getRateWiseAmt();
					}
					rateTot = qty* rate;
					if(grandTotal>0){
					grandRateTot = grandRateTot+rateTot;
					grandSgstFinal = grandSgstFinal+sgstAmt;
					grandCgstFinal = grandCgstFinal+cgstAmt;
					grandIgstFinal = grandIgstFinal+igstAmt;
					}
					
					PdfPCell  e17 = new PdfPCell(new Paragraph(""+cgstPer ,FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK)));
					PdfPCell  f18 = new PdfPCell(new Paragraph(""+sgstPer ,FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK)));
					PdfPCell  f19 = new PdfPCell(new Paragraph(""+igstPer ,FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK)));
					PdfPCell  f20 = new PdfPCell(new Paragraph(""+df.format(cgstAmt) ,FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK)));
					PdfPCell  f21 = new PdfPCell(new Paragraph(""+df.format(sgstAmt),FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK)));
					PdfPCell  f22 = new PdfPCell(new Paragraph(""+df.format(igstAmt) ,FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK)));
					PdfPCell  f23 = new PdfPCell(new Paragraph(""+hsnCode ,FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK)));
					PdfPCell  f24 = new PdfPCell(new Paragraph(""+df.format(total) ,FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK)));
					
					e10.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					e11.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					e12.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					e13.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					e14.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					e15.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					e16.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					e17.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					
					table1.addCell(e10);
					table1.addCell(e11);
					table1.addCell(f23);
					table1.addCell(e12);
					table1.addCell(e13);
					table1.addCell(e14);
					table1.addCell(e15);
					table1.addCell(e16);
					table1.addCell(e17);
					table1.addCell(f20);
					table1.addCell(f18);
					table1.addCell(f21);
					table1.addCell(f19);
					table1.addCell(f22);
					table1.addCell(f24);
					
				}
				PdfPCell  d1 = new PdfPCell(new Paragraph(" ",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
				PdfPCell  cg = new PdfPCell(new Paragraph("CGST",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
				PdfPCell  sg = new PdfPCell(new Paragraph("SGST",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
				PdfPCell  ig = new PdfPCell(new Paragraph("IGST",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
				d1.disableBorderSide(Rectangle.BOTTOM);
				cg.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				sg.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				ig.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				tableEmpty.addCell(d1);
				tableEmpty.addCell(d1);
				tableEmpty.addCell(d1);
				tableEmpty.addCell(d1);
				tableEmpty.addCell(d1);
				tableEmpty.addCell(d1);
				tableEmpty.addCell(d1);
				tableEmpty.addCell(d1);
				tableEmpty.addCell(cg);
				tableEmpty.addCell(sg);
				tableEmpty.addCell(ig);
				tableEmpty.addCell(d1);
				
				document.add(tableEmpty);
			}
			document.add(table1);
			
			
			float[] widths2 = {0.55f,0.30f,0.15f};
			PdfPTable table2 = new PdfPTable(widths2);        
			table2.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table2.setWidthPercentage(100);
			
			PdfPTable table525 = new PdfPTable(widths2);        
			table2.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table2.setWidthPercentage(100);
			if(grandTotal>0){
				
				//subtotal
				PdfPCell  m11  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
				PdfPCell  m21  =new PdfPCell(new Paragraph("Sub Total",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
				PdfPCell  m31  =new PdfPCell(new Paragraph(""+df.format(grandTotal),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
				m31.disableBorderSide(Rectangle.BOX);
				m21.disableBorderSide(Rectangle.BOX);
				m11.disableBorderSide(Rectangle.BOX);
				table525.addCell(m11);
				table525.addCell(m21);
				table525.addCell(m31);
				
				//Discount
				PdfPCell  m111  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
				PdfPCell  m211  =new PdfPCell(new Paragraph("Discount",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
				PdfPCell  m311  =new PdfPCell(new Paragraph(""+df.format(discAmnt),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
				m311.disableBorderSide(Rectangle.BOX);
				m211.disableBorderSide(Rectangle.BOX);
				m111.disableBorderSide(Rectangle.BOX);
				table525.addCell(m111);
				table525.addCell(m211);
				table525.addCell(m311);
				
				//Total Bill Value
				PdfPCell  m1111  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
				PdfPCell  m2111  =new PdfPCell(new Paragraph("Tot Bill Value",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
				PdfPCell  m3111  =new PdfPCell(new Paragraph(""+df.format(Math.round(grandTotal-discAmnt)),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
				m3111.disableBorderSide(Rectangle.BOX);
				m2111.disableBorderSide(Rectangle.BOX);
				m1111.disableBorderSide(Rectangle.BOX);
				table525.addCell(m1111);
				table525.addCell(m2111);
				table525.addCell(m3111);
				
				document.add(table525);
				document.add(new Paragraph("_________________________________________________________________________"));
				document.add(new Paragraph("\n"));
					
				
				
			PdfPCell  f1  = new PdfPCell(new Paragraph("",FontFactory.getFont("Calibri",10,Font.NORMAL,Color.BLACK)));
			PdfPCell  f2  = new PdfPCell(new Paragraph("Net Amount",FontFactory.getFont("Calibri",10,Font.BOLD,Color.BLACK)));
			PdfPCell  f3  = new PdfPCell(new Paragraph(""+df.format(grandTotal-grandIgstFinal-grandCgstFinal-grandSgstFinal-discAmnt),FontFactory.getFont("Calibri",10,Font.BOLD,Color.BLACK)));
			f3.disableBorderSide(Rectangle.BOX);
			f2.disableBorderSide(Rectangle.BOX);
			f1.disableBorderSide(Rectangle.BOX);
			table2.addCell(f1);
			table2.addCell(f2);
			table2.addCell(f3);
			}else{
				PdfPCell  f1  = new PdfPCell(new Paragraph("",FontFactory.getFont("Calibri",10,Font.NORMAL,Color.BLACK)));
				PdfPCell  f2  = new PdfPCell(new Paragraph("Net Amount",FontFactory.getFont("Calibri",10,Font.BOLD,Color.BLACK)));
				PdfPCell  f3  = new PdfPCell(new Paragraph(""+df.format(grandTotal),FontFactory.getFont("Calibri",10,Font.BOLD,Color.BLACK)));
				f3.disableBorderSide(Rectangle.BOX);
				f2.disableBorderSide(Rectangle.BOX);
				f1.disableBorderSide(Rectangle.BOX);
				table2.addCell(f1);
				table2.addCell(f2);
				table2.addCell(f3);
			}
			
			//cgsttot
			PdfPCell  f101  = new PdfPCell(new Paragraph("",FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
			PdfPCell  f20  = new PdfPCell(new Paragraph("CGST Amount",FontFactory.getFont("Calibri",10,Font.BOLD,Color.BLACK)));
			PdfPCell  f30  = new PdfPCell(new Paragraph(""+df.format(grandCgstFinal),FontFactory.getFont("Calibri",10,Font.BOLD,Color.BLACK)));
			f30.disableBorderSide(Rectangle.BOX);
			f20.disableBorderSide(Rectangle.BOX);
			f101.disableBorderSide(Rectangle.BOX);
			table2.addCell(f101);
			table2.addCell(f20);
			table2.addCell(f30);
			//sgsttot
			PdfPCell  f111  = new PdfPCell(new Paragraph("",FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
			PdfPCell  f21  = new PdfPCell(new Paragraph("SGST Amount",FontFactory.getFont("Calibri",10,Font.BOLD,Color.BLACK)));
			PdfPCell  f31  = new PdfPCell(new Paragraph(""+df.format(grandSgstFinal),FontFactory.getFont("Calibri",10,Font.BOLD,Color.BLACK)));
			f31.disableBorderSide(Rectangle.BOX);
			f21.disableBorderSide(Rectangle.BOX);
			f111.disableBorderSide(Rectangle.BOX);
			table2.addCell(f111);
			table2.addCell(f21);
			table2.addCell(f31);
			//igsttot
			PdfPCell  f121  = new PdfPCell(new Paragraph("",FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
			PdfPCell  f22 = new PdfPCell(new Paragraph("IGST Amount",FontFactory.getFont("Calibri",10,Font.BOLD,Color.BLACK)));
			PdfPCell  f32  = new PdfPCell(new Paragraph(""+df.format(grandIgstFinal),FontFactory.getFont("Calibri",10,Font.BOLD,Color.BLACK)));
			f32.disableBorderSide(Rectangle.BOX);
			f22.disableBorderSide(Rectangle.BOX);
			f121.disableBorderSide(Rectangle.BOX);
			table2.addCell(f121);
			table2.addCell(f22);
			table2.addCell(f32);
			
			PdfPCell  h1  = new PdfPCell(new Paragraph("",FontFactory.getFont("Calibri",10,Font.NORMAL,Color.BLACK)));
			PdfPCell  h2  = new PdfPCell(new Paragraph("Total Amount",FontFactory.getFont("Calibri",10,Font.BOLD,Color.BLACK)));
			PdfPCell  h3  = new PdfPCell(new Paragraph(""+df.format(Math.round(grandTotal-discAmnt)),FontFactory.getFont("Calibri",12,Font.BOLD,Color.BLACK)));
			h3.disableBorderSide(Rectangle.BOX);
			h2.disableBorderSide(Rectangle.BOX);
			h1.disableBorderSide(Rectangle.BOX);
			table2.addCell(h1);
			table2.addCell(h2);
			table2.addCell(h3);
			document.add(table2);
			
			document.add(new Paragraph("\n"));
			Paragraph i1 =new  Paragraph("Received with Thanks From "+patientName+" an amount of Rs "+df.format(Math.round(grandTotal-discAmnt))+" /-",FontFactory.getFont("Calibri",10,Font.NORMAL,Color.BLACK));
			document.add(i1);
			
			float[] widths3 = {100};
			PdfPTable table3 = new PdfPTable(widths3);
			table3.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table3.setWidthPercentage(100);
			PdfPCell j3 = new PdfPCell(new  Paragraph(""+EmpCode,FontFactory.getFont("Calibri",12,Font.NORMAL,Color.BLACK)));
			j3.disableBorderSide(Rectangle.BOX);
			j3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			table3.addCell(j3);
			document.add(table3);
			
			document.add(new Paragraph("\n"));
			Paragraph para1 =new  Paragraph("Price inclusive of Surcharge & Taxes. Goods once sold will not be taken back.",FontFactory.getFont("Calibri",10,Font.NORMAL,Color.BLACK));
			para1.setAlignment(Paragraph.ALIGN_LEFT);
			document.add(para1);
			Paragraph para2 =new  Paragraph("Please consult with Physician before use.",FontFactory.getFont("Calibri",10,Font.NORMAL,Color.BLACK));
			para2.setAlignment(Paragraph.ALIGN_LEFT);
			document.add(para2);
			document.add(new Paragraph("\n"));
			Paragraph para3 =new  Paragraph("Thank you for choosing "+util.getHospitals()+".",FontFactory.getFont("Calibri",10,Font.NORMAL,Color.BLACK));
			para3.setAlignment(Paragraph.ALIGN_CENTER);
			document.add(para3);
			
			document.close();
		}catch(Exception e){
			session.getTransaction().rollback();
			util.printStackTraceMessage(e);
			log.equals(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return receiptId;
		}
	
	public EntityWithPageCount searchBillReprint(Date fromDate,Date toDate,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String authorizeGrid) {
		
		SimpleDateFormat sdf							=	new SimpleDateFormat(util.getDateFormat());		
		long serverTime 								=	System.currentTimeMillis(); // Get current server time.
		java.util.Date resultdate 						=	new java.util.Date(serverTime);
		List<Object[]> screeningList 	= 	null;
		int listSize									=	0;
		Date   tDate 									= 	null;
		
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}
		
		Session session  	=	HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();			
			StringBuffer queryBuf			=	null;
			if(authorizeGrid!=null && !authorizeGrid.equals("") && authorizeGrid.equals("authorized")){
					queryBuf	=	new StringBuffer("select e.authorizeHeaderTbl.authorizeHeaderId,e.patientDetailsTbl.patientId," +
						"concat(e.patientDetailsTbl.firstName,concat(' ',e.patientDetailsTbl.lastName))," +
						"e.netAmt,e.generatedDate,e.stockIssueId,e.customerType from PharStockIssueHeaderTbl e where ( (e.customerType in ('retail','opd') and e.paymentDetailsTbl.receiptId is null and e.authorizeHeaderTbl.authorizeHeaderId is not null) ) ");
			}else if(authorizeGrid!=null && !authorizeGrid.equals("") && authorizeGrid.equals("pharAuthoBillGrid")){
					queryBuf	=	new StringBuffer("select e.receiptId,"
							+ "e.patientDetailsTbl.patientId,"
							+ "concat(' ',concat(e.patientDetailsTbl.firstName,concat(' ',e.patientDetailsTbl.lastName))),"
							+ "e.totalAmount,"
							+ "e.generatedDate,"
							+ "e.patientPaymentHeaderTbl.billNo,"
							+ "(select psihtbl.customerType from PharStockIssueHeaderTbl psihtbl  where psihtbl.paymentDetailsTbl.receiptId=e.receiptId)"
							+ " from  PaymentDetailsTbl e"
							+ " where  SUBSTR (e.receiptId,1,4) IN ('IPAR','IPRC','OPCR','OPCS') and SUBSTR (e.patientPaymentHeaderTbl.billNo,1,2) IN ('PH') ");
			}else{
				queryBuf	=	new StringBuffer("select e.paymentDetailsTbl.receiptId,e.patientDetailsTbl.patientId," +
						"concat(e.patientDetailsTbl.firstName,concat(' ',e.patientDetailsTbl.lastName))," +
						"e.netAmt,e.generatedDate,e.stockIssueId,e.customerType from PharStockIssueHeaderTbl e where ( (e.customerType in ('retail','opd') and e.paymentDetailsTbl.receiptId is not null) or e.customerType in ('retail','opd','ipd','emg') ) ");
			}
			
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and e.generatedDate >= '"+sdf.format(fromDate)+"' and e.generatedDate < '"+sdf.format(tDate)+"'");
			}else{
				queryBuf.append(" and ("+util.getDateFunction()+"(e.generatedDate) >= '"+sdf.format(resultdate)+"') ");
			}
			if(authorizeGrid!=null && !authorizeGrid.equals("") && authorizeGrid.equals("authorized")){
				if(searchString!=null && !searchString.equals("")){
					double netAmt = 0.00;
					
					try{
						netAmt = Double.parseDouble(searchString);
						
					}catch(Exception exception){
						System.out.println(exception.getMessage());
					}
					if(netAmt>0.00){
						queryBuf.append(" and ( (e.netAmt='"+netAmt+"') or (UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.authorizeHeaderTbl.authorizeHeaderId) like '%"+searchString+"%') or (UPPER(e.stockIssueId) like '%"+searchString+"%') or (e.netAmt='"+searchString+"'))");
						
					}else{
						if(searchString!=null && !searchString.equals("") && ("0.00".equalsIgnoreCase(searchString) || "0".equalsIgnoreCase(searchString))){
							queryBuf.append(" and ( (e.netAmt='0.00') or (UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.authorizeHeaderTbl.authorizeHeaderId) like '%"+searchString+"%') or (UPPER(e.stockIssueId) like '%"+searchString+"%') or (e.netAmt='"+searchString+"'))");
							
						}else{
						queryBuf.append(" and ( (e.netAmt='') or (UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.authorizeHeaderTbl.authorizeHeaderId) like '%"+searchString+"%') or (UPPER(e.stockIssueId) like '%"+searchString+"%') or (e.netAmt='"+searchString+"'))");
						}
					}
				}
			}else if(authorizeGrid!=null && !authorizeGrid.equals("") && authorizeGrid.equals("pharAuthoBillGrid")){
				if(searchString!=null && !searchString.equals("")){
					String paymentRefNo = "";
					String  billNo = "";
					if(searchString.startsWith("PHSI")){
						Session session1 			= 	HibernateUtil.getSessionFactory().openSession();
						try {
							session1.beginTransaction();
							paymentRefNo 	=	(String)session1.createQuery(" select p.paymentRefNo from  PharStockIssueHeaderTbl p where p.stockIssueId='"+searchString+"' ").uniqueResult();
							int dzIndexOf = paymentRefNo.indexOf("DZ");
							if(dzIndexOf > -1){
								billNo = paymentRefNo.substring(0,dzIndexOf);							}
							
							session1.getTransaction().commit();
						}  catch (Exception e) {
							log.error(e);
							session1.getTransaction().rollback();
						}finally{
							if(session1.isOpen()){
								session1.clear();session1.close();
							}
						}
					}else{
						billNo=searchString;
					}
					double totalAmt = 0.00;
					
					try{
						totalAmt = Double.parseDouble(searchString);
					
					}catch(Exception exception){
						System.out.println(exception.getMessage());
					}
					if(totalAmt>0.00){
						if(searchString!=null && !searchString.equals("")){
							queryBuf.append(" and ( (e.totalAmount='"+totalAmt+"') or (UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.receiptId) like '%"+searchString+"%') or (UPPER(e.patientPaymentHeaderTbl.billNo) like '%"+billNo+"%'))");
						}
					}else{
						if(searchString!=null && !searchString.equals("") && ("0.00".equalsIgnoreCase(searchString) || "0".equalsIgnoreCase(searchString))){
							queryBuf.append(" and ( (e.totalAmount='0.00') or (UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.receiptId) like '%"+searchString+"%') or (UPPER(e.patientPaymentHeaderTbl.billNo) like '%"+billNo+"%'))");
						}else{
							queryBuf.append(" and ( (e.totalAmount='') or (UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.receiptId) like '%"+searchString+"%') or (UPPER(e.patientPaymentHeaderTbl.billNo) like '%"+billNo+"%'))");
						}
					}
				}
			}else{
				if(searchString!=null && !searchString.equals("")){
				double netAmt = 0.00;
				try{
					netAmt = Double.parseDouble(searchString);
					
				}catch(Exception exception){
					System.out.println(exception.getMessage());
				}
				if(netAmt>0.00){
					if(searchString!=null && !searchString.equals("")){
						queryBuf.append(" and ( (e.netAmt='"+netAmt+"') or (UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.paymentDetailsTbl.receiptId) like '%"+searchString+"%') or (UPPER(e.stockIssueId) like '%"+searchString+"%'))");
					}
				}else{
					if(searchString!=null && !searchString.equals("") && ("0.00".equalsIgnoreCase(searchString) || "0".equalsIgnoreCase(searchString))){
						queryBuf.append(" and ( (e.netAmt='0.00') or (UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.paymentDetailsTbl.receiptId) like '%"+searchString+"%') or (UPPER(e.stockIssueId) like '%"+searchString+"%'))");
					}else{
						queryBuf.append(" and ( (e.netAmt='') or (UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.paymentDetailsTbl.receiptId) like '%"+searchString+"%') or (UPPER(e.stockIssueId) like '%"+searchString+"%'))");
					}
				}
				}
			}
			
			switch(sortColumn) {
				case 0:
					String sortD=sortDirection.equals("asc") ? "desc" : "asc";
					if(authorizeGrid!=null && !authorizeGrid.equals("") && authorizeGrid.equals("authorized")){
						queryBuf.append(" order by e.authorizeHeaderTbl.authorizeHeaderId "+sortD+"");
					}else if(authorizeGrid!=null && !authorizeGrid.equals("") && authorizeGrid.equals("pharAuthoBillGrid")){
						queryBuf.append(" order by e.receiptId "+sortD+"");
					}else{
						queryBuf.append(" order by e.paymentDetailsTbl.receiptId "+sortD+"");
					}
					break;
				case 1:
					queryBuf.append(" order by e.patientDetailsTbl.patientId "+sortDirection+"");
					break;	
				case 2:
					queryBuf.append(" order by e.patientDetailsTbl.firstName "+sortDirection+"");
					break;
				case 3:
					String sortD2=sortDirection.equals("asc") ? "desc" : "asc";
					if(authorizeGrid!=null && !authorizeGrid.equals("") && authorizeGrid.equals("authorized")){
						queryBuf.append(" order by e.netAmt "+sortD2+"");
					}else if(authorizeGrid!=null && !authorizeGrid.equals("") && authorizeGrid.equals("pharAuthoBillGrid")){
						queryBuf.append(" order by e.totalAmount "+sortD2+"");
					}else{
						queryBuf.append(" order by e.netAmt "+sortD2+"");
					}
					break;
				case 7:
					String sortD1=sortDirection.equals("asc") ? "desc" : "asc";
					if(authorizeGrid!=null && !authorizeGrid.equals("") && authorizeGrid.equals("authorized")){
						queryBuf.append(" order by e.stockIssueId "+sortD1+"");
					}else if(authorizeGrid!=null && !authorizeGrid.equals("") && authorizeGrid.equals("pharAuthoBillGrid")){
						queryBuf.append(" order by e.patientPaymentHeaderTbl.billNo "+sortD1+"");
					}else{
						queryBuf.append(" order by e.stockIssueId "+sortD1+"");
					}
					break;
			}
			
			StringBuffer queryBuf1  		= 	null;
			if(authorizeGrid!=null && !authorizeGrid.equals("") && authorizeGrid.equals("authorized")){
				queryBuf1=new StringBuffer("select count(e.stockIssueId) from PharStockIssueHeaderTbl e where ( (e.customerType in ('retail','opd') and e.paymentDetailsTbl.receiptId is null and e.authorizeHeaderTbl.authorizeHeaderId is not null) )");
			}else if(authorizeGrid!=null && !authorizeGrid.equals("") && authorizeGrid.equals("pharAuthoBillGrid")){
				queryBuf1=new StringBuffer("select count(e.receiptId) from  PaymentDetailsTbl e"
						+ " where  SUBSTR (e.receiptId,1,4) IN ('IPAR','IPRC','OPCR','OPCS') and SUBSTR (e.patientPaymentHeaderTbl.billNo,1,2) IN ('PH') ");
			}else{
				queryBuf1=new StringBuffer("select count(e.stockIssueId) from PharStockIssueHeaderTbl e where ((e.customerType in ('retail','opd') and e.paymentDetailsTbl.receiptId is not null) or e.customerType in ('ipd') )");
			}
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf1.append(" and e.generatedDate >= '"+sdf.format(fromDate)+"' and e.generatedDate < '"+sdf.format(tDate)+"'");
			}else{
				queryBuf1.append(" and ("+util.getDateFunction()+"(e.generatedDate) = '"+sdf.format(resultdate)+"') ");
			}
			if(authorizeGrid!=null && !authorizeGrid.equals("") && authorizeGrid.equals("authorized")){
				if(searchString!=null && !searchString.equals("")){
				double netAmt = 0.00;
				try{
					netAmt = Double.parseDouble(searchString);
					
				}catch(Exception exception){
					System.out.println(exception.getMessage());
				}
				if(netAmt>0.00){
					if(searchString!=null && !searchString.equals("")){
						queryBuf1.append(" and ( (e.netAmt='"+netAmt+"') or (UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.authorizeHeaderTbl.authorizeHeaderId) like '%"+searchString+"%') or (UPPER(e.stockIssueId) like '%"+searchString+"%') or (e.netAmt='"+searchString+"'))");
					}
				}else{
					if(searchString!=null && !searchString.equals("") && ("0.00".equalsIgnoreCase(searchString) || "0".equalsIgnoreCase(searchString))){
						queryBuf1.append(" and ( (e.netAmt='0.00') or (UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.authorizeHeaderTbl.authorizeHeaderId) like '%"+searchString+"%') or (UPPER(e.stockIssueId) like '%"+searchString+"%') or (e.netAmt='"+searchString+"'))");
					}else{
						queryBuf1.append(" and ( (e.netAmt='') or (UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.authorizeHeaderTbl.authorizeHeaderId) like '%"+searchString+"%') or (UPPER(e.stockIssueId) like '%"+searchString+"%') or (e.netAmt='"+searchString+"'))");
					}
				}
				}
			}else if(authorizeGrid!=null && !authorizeGrid.equals("") && authorizeGrid.equals("pharAuthoBillGrid")){
				if(searchString!=null && !searchString.equals("")){
				double totalAmt = 0.00;
				try{
					totalAmt = Double.parseDouble(searchString);					
					
				}catch(Exception exception){
					System.out.println(exception.getMessage());
				}
				String paymentRefNo = "";
				String  billNo = "";
				if(searchString.startsWith("PHSI")){
					Session session2 			= 	HibernateUtil.getSessionFactory().openSession();
					try {
						session2.beginTransaction();
						paymentRefNo 	=	(String)session2.createQuery(" select p.paymentRefNo from  PharStockIssueHeaderTbl p where p.stockIssueId='"+searchString+"' ").uniqueResult();
						int dzIndexOf = paymentRefNo.indexOf("DZ");
						if(dzIndexOf > -1){
							billNo = paymentRefNo.substring(0,dzIndexOf);	
						}
					     
						session2.getTransaction().commit();
					}  catch (Exception e) {
						log.error(e);
						session2.getTransaction().rollback();
					}finally{
						if(session2.isOpen()){
							session2.clear();session2.close();
						}
					}
				}else{
					billNo=searchString;
				}
				if(totalAmt>0.00){
					if(searchString!=null && !searchString.equals("")){
						queryBuf1.append(" and ( (e.totalAmount='"+totalAmt+"') or (UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.receiptId) like '%"+searchString+"%') or (UPPER(e.patientPaymentHeaderTbl.billNo) like '%"+billNo+"%'))");
					}
				}else{
					if(searchString!=null && !searchString.equals("") && ("0.00".equalsIgnoreCase(searchString) || "0".equalsIgnoreCase(searchString))){
						queryBuf1.append(" and ( (e.totalAmount='0.00') or (UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.receiptId) like '%"+searchString+"%') or (UPPER(e.patientPaymentHeaderTbl.billNo) like '%"+billNo+"%'))");
					}else{
						queryBuf1.append(" and ( (e.totalAmount='') or (UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.receiptId) like '%"+searchString+"%') or (UPPER(e.patientPaymentHeaderTbl.billNo) like '%"+billNo+"%'))");
					}
				}
				}	
			}else{
				if(searchString!=null && !searchString.equals("")){
				double netAmt = 0.00;
				try{
					netAmt = Double.parseDouble(searchString);
					
				}catch(Exception exception){
					System.out.println(exception.getMessage());
				}
				if(netAmt>0.0){
					if(searchString!=null && !searchString.equals("")){
						queryBuf1.append(" and ((e.netAmt='"+netAmt+"') or (UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.paymentDetailsTbl.receiptId) like '%"+searchString+"%') or (UPPER(e.stockIssueId) like '%"+searchString+"%'))");
					}
				}else{
					if(searchString!=null && !searchString.equals("") && ("0.00".equalsIgnoreCase(searchString) || "0".equalsIgnoreCase(searchString))){
						queryBuf1.append(" and ((e.netAmt='0.00') or (UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.paymentDetailsTbl.receiptId) like '%"+searchString+"%') or (UPPER(e.stockIssueId) like '%"+searchString+"%'))");
					}else{
						queryBuf1.append(" and ((e.netAmt='') or (UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.paymentDetailsTbl.receiptId) like '%"+searchString+"%') or (UPPER(e.stockIssueId) like '%"+searchString+"%'))");
					}
				}
				}
			}
			Long size				=   (Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(size!=null){
				listSize			=	size.intValue();
			}
			Query qry = session.createQuery(queryBuf.toString()).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			//screeningList = (List<PharStockIssueHeaderTbl>) qry.list();
			screeningList = (List<Object[]>) qry.list();
			session.getTransaction().commit();
		} catch(Exception e) { 
			session.getTransaction().rollback();
			util.printStackTraceMessage(e);
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return new EntityWithPageCount(screeningList, listSize);
	}
	
	public ArrayList getPharmacyHeaderDetails(String stockIssueId){
		ArrayList list		=	new ArrayList();
		Session session		=	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			list=(ArrayList)session.createQuery("select ps.patientDetailsTbl.patientId,ps.episodeDetailsTbl.episodeId,ps.generatedTime,ps.generatedBy,ps.printCount,ps.authorizeHeaderTbl.authorizeHeaderId,ps.paymentDetailsTbl.receiptId,ps.paymentDetailsTbl.generatedBy from PharStockIssueHeaderTbl ps left join ps.paymentDetailsTbl left join ps.authorizeHeaderTbl where ps.stockIssueId='"+stockIssueId+"' ").list();
			
			session.getTransaction().commit();
		} catch (Exception e) {	
			session.getTransaction().rollback();
			util.printStackTraceMessage(e);
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return list;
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
	//Added by Sandeep 
	public String saveDrugsReduction(ArrayList list){
		Session session = HibernateUtil.getSessionFactory().openSession();
		String stockReductionNo    = "";
		String expDatefinal        = "";
		String expdate             = "";
		try {
			session.beginTransaction();	
			SimpleDateFormat  sdf1  = new SimpleDateFormat("yyyy-MM-dd"); 
			SimpleDateFormat  sdf2  = new SimpleDateFormat("dd/MM/yyyy");
			if(list!=null && list.size()>0){
				 DrugsVo bean =	null;
		        for(int i=0;i<list.size();i++){
		        	bean = (DrugsVo)list.get(i);
		        	
		        	if(bean.getExpDate()!=null && !bean.getExpDate().equals("")){
						expdate                 =  bean.getExpDate();
						
						Date expDate            =  sdf2.parse(expdate);
						
						expDatefinal            =  sdf1.format(expDate);									         										          
					}
		        	InventoryBatchTbl inv = (InventoryBatchTbl)session.createQuery("from InventoryBatchTbl inv  where inv.msMatServiceHeaderSpTbl.materialServiceSpId='"+bean.getMaterialNo()+"' and  inv.batchNo='"+bean.getBatchNo()+"' and inv.masterStoreTbl.storeId='"+bean.getStorageLoc()+"' and inv.masterLocationTbl.locationId='"+bean.getPlant()+"' and inv.expDate='"+expDatefinal+"'").setMaxResults(1).uniqueResult();
		        	if(inv!=null){
		        		stockReductionNo = inv.getMaterialDocumentId();
		        		inv.setQuantity(inv.getQuantity()-bean.getQuantityOrdered());
		        		inv.setIsSale((byte)1);
		        		util.update(inv);
		        	}
		        }
			}
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
            session.getTransaction().rollback();			
		}
		finally{
			if(session.isOpen()){session.close();}
		}
		return stockReductionNo;
	}
	public String updateStockAndPrice(ArrayList list){
		Session session = HibernateUtil.getSessionFactory().openSession();
		String stockUpdatingNo = "";
		String expDatefinal        = "";
		String expdate             = "";
		try {
			session.beginTransaction();	
			SimpleDateFormat  sdf1  = new SimpleDateFormat("yyyy-MM-dd"); 
			SimpleDateFormat  sdf2  = new SimpleDateFormat("dd/MM/yyyy");
			if(list!=null && list.size()>0){
				DrugsReturnVO bean =	null;
		        for(int i=0;i<list.size();i++){
		        	bean = (DrugsReturnVO)list.get(i);
		        	if(bean.getExpDate()!=null && !bean.getExpDate().equals("")){
						expdate                 =  bean.getExpDate();
						Date expDate            =  sdf2.parse(expdate);
						expDatefinal            =  sdf1.format(expDate);									         										          
					}
		        	InventoryBatchTbl inv = (InventoryBatchTbl)session.createQuery("from InventoryBatchTbl inv  where inv.msMatServiceHeaderSpTbl.materialServiceSpId='"+bean.getMaterialNo()+"' and  inv.batchNo='"+bean.getBatchNo()+"' and inv.masterStoreTbl.storeId='"+bean.getStorageLoc()+"' and inv.masterLocationTbl.locationId='"+bean.getPlant()+"' and inv.expDate='"+expDatefinal+"'").setMaxResults(1).uniqueResult();
		        	if(inv!=null){
		        		stockUpdatingNo = inv.getMaterialDocumentId()+"@"+bean.getReturningQuantity();
		        		inv.setQuantity(inv.getQuantity()+bean.getReturningQuantity());
		        		util.update(inv);
		        	}
		        }
			}
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
            session.getTransaction().rollback();			
		}
		finally{
			if(session.isOpen()){session.close();}
		}
		return stockUpdatingNo;
	}
	//Added by rajababu for pharmacy bill return
	public String printForPharmacyReturned(String receiptId,String returnedId,String EmpCode,String path){
		Session session  = HibernateUtil.getSessionFactory().openSession();
		ArrayList<RetServiceDrugsItemTbl> pharmacyReturnList = null;
		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
		SimpleDateFormat sdf1 = new SimpleDateFormat("dd/MM/yyyy HH:mm");
		SimpleDateFormat sdfd =	new SimpleDateFormat(util.getDateFormat());
		DecimalFormat df = new DecimalFormat("#0.00");
		try{long serverTime 					    =	System.currentTimeMillis(); 
		java.util.Date resultdate 			    =	new java.util.Date(serverTime);
		String patientId = "",patientName = "";
		String episodeId = "";
		String consultantName="";
		String gender="";
		String age="";
		String AgeOrGender="";
		String gstFlag = null;
		byte[] barcode1;
        String barCodeConvert =null;
        String generatedBy ="";
        int deptId2					= 0;
		session.beginTransaction();
		try{
		
		pharmacyReturnList = (ArrayList<RetServiceDrugsItemTbl>) session.createQuery("from RetServiceDrugsItemTbl r where r.returnedServiceDrugsHeaderTbl.returnedId='"+returnedId+"'").list();
		
		if(pharmacyReturnList!=null && pharmacyReturnList.size()>0){
			for (int i = 0; i < pharmacyReturnList.size(); i++) {
				RetServiceDrugsItemTbl pharmacy = pharmacyReturnList.get(i);
				if(pharmacy.getReturnedServiceDrugsHeaderTbl().getPharStockIssueHeaderTbl()!=null && pharmacy.getReturnedServiceDrugsHeaderTbl().getPharStockIssueHeaderTbl().getPatientDetailsTbl()!=null){
					patientId = pharmacy.getReturnedServiceDrugsHeaderTbl().getPharStockIssueHeaderTbl().getPatientDetailsTbl().getPatientId();
					episodeId= pharmacy.getReturnedServiceDrugsHeaderTbl().getPharStockIssueHeaderTbl().getEpisodeDetailsTbl().getEpisodeId();
					patientName = util.getPatientFullName(pharmacy.getReturnedServiceDrugsHeaderTbl().getPharStockIssueHeaderTbl().getPatientDetailsTbl());
				}
				if(pharmacy.getReturnedServiceDrugsHeaderTbl().getPharStockIssueHeaderTbl()!=null){
				}
				if(pharmacy.getReturnedServiceDrugsHeaderTbl().getPharStockIssueHeaderTbl()!=null){
					if(pharmacy.getReturnedServiceDrugsHeaderTbl().getPharStockIssueHeaderTbl().getEpisodeDetailsTbl().getEpisodeId().contains("RTED"))
					{
						consultantName = pharmacy.getReturnedServiceDrugsHeaderTbl().getPharStockIssueHeaderTbl().getPrescribedBy();
					}
					else if(pharmacy.getReturnedServiceDrugsHeaderTbl().getPharStockIssueHeaderTbl().getEpisodeDetailsTbl().getEpisodeId().contains("OP")){
						if(pharmacy.getReturnedServiceDrugsHeaderTbl().getPharStockIssueHeaderTbl().getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName()!=null){
							consultantName = consultantName+" "+pharmacy.getReturnedServiceDrugsHeaderTbl().getPharStockIssueHeaderTbl().getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName();
						}
						if(pharmacy.getReturnedServiceDrugsHeaderTbl().getPharStockIssueHeaderTbl().getEpisodeDetailsTbl().getEmpDetailsTbl().getLastName()!=null){
						consultantName = consultantName+" "+pharmacy.getReturnedServiceDrugsHeaderTbl().getPharStockIssueHeaderTbl().getEpisodeDetailsTbl().getEmpDetailsTbl().getLastName();
						}
					}
					if(consultantName!=null && !consultantName.equals("")){
						consultantName	=	pharmacy.getReturnedServiceDrugsHeaderTbl().getPharStockIssueHeaderTbl().getPrescribedBy();
					}
					if(pharmacy.getReturnedServiceDrugsHeaderTbl().getPharStockIssueHeaderTbl()!=null && pharmacy.getReturnedServiceDrugsHeaderTbl().getPharStockIssueHeaderTbl().getPatientDetailsTbl().getDob()!=null){
						age			=	util.convertDatetoAge(sdfd.format(pharmacy.getReturnedServiceDrugsHeaderTbl().getPharStockIssueHeaderTbl().getPatientDetailsTbl().getDob()));
					}
					if(pharmacy.getReturnedServiceDrugsHeaderTbl().getPharStockIssueHeaderTbl()!=null && pharmacy.getReturnedServiceDrugsHeaderTbl().getPharStockIssueHeaderTbl().getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()!=null){
						gender=pharmacy.getReturnedServiceDrugsHeaderTbl().getPharStockIssueHeaderTbl().getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc();
						
					}
					if(pharmacy.getReturnedServiceDrugsHeaderTbl()!=null && pharmacy.getReturnedServiceDrugsHeaderTbl().getTotalGstAmount()!=null){
					}
					if(pharmacy.getReturnedServiceDrugsHeaderTbl()!=null && pharmacy.getReturnedServiceDrugsHeaderTbl().getGstFlag()!=null && !pharmacy.getReturnedServiceDrugsHeaderTbl().getGstFlag().equals("")){
						gstFlag = pharmacy.getReturnedServiceDrugsHeaderTbl().getGstFlag();
					}
					if(pharmacy.getReturnedServiceDrugsHeaderTbl()!=null && pharmacy.getReturnedServiceDrugsHeaderTbl().getGeneratedBy()!=null){
						generatedBy =  pharmacy.getReturnedServiceDrugsHeaderTbl().getGeneratedBy();
					}
				}
				break;
			}
		}
		session.getTransaction().commit();
		}
		catch(Exception e){
			session.getTransaction().rollback();
			util.printStackTraceMessage(e);
			log.equals(e);
		}
		
		if(age.equals(""))
		{
			AgeOrGender=AgeOrGender+""+gender;
		}else{
		AgeOrGender=AgeOrGender+""+age+"/"+gender;
		}
		//pdf code
		com.lowagie.text.Document document 		=	 new com.lowagie.text.Document(PageSize.A4, 50, 50, 30, 30);
		String str 				=	 path;
		str 					=	 str+"/Prints/PharmacyReturnedBill"+receiptId+".pdf";
		PdfWriter.getInstance(document,new FileOutputStream(str));
		document.open();
		//barcode code
		EpisodeDetailsTbl episodeDetailsTbl =(EpisodeDetailsTbl)util.getObjectWithTwoConditions("EpisodeDetailsTbl", "episodeId", episodeId, "patientDetailsTbl.patientId", patientId);
		if(episodeDetailsTbl!=null){
			if(deptId2!=0){
  				deptId2=episodeDetailsTbl.getMasterDepartmentTbl().getDeptId();
  				}
		}
		//Added for barcode by srikar
		 //barcode start here 
               float[] widthBar={1f};
               PdfPTable tableBar = new PdfPTable(widthBar);
               tableBar.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
               tableBar.setWidthPercentage(105);
               if(episodeDetailsTbl.getPatientDetailsTbl().getBarcode()!=null && !episodeDetailsTbl.getPatientDetailsTbl().getBarcode().equals("")){			
   				 barcode1=Base64.encodeBase64(episodeDetailsTbl.getPatientDetailsTbl().getBarcode());
                    barCodeConvert = new String(barcode1); 
                byte[] imgCodeDecode = Base64.decodeBase64(barCodeConvert.getBytes()); 
               Image barCodeImage =Image.getInstance(imgCodeDecode);
               barCodeImage.scaleToFit(150, 100);
               PdfPCell  tableBar1  =new PdfPCell(barCodeImage);
               tableBar1.setFixedHeight(25);
				tableBar1.setPaddingTop(2);
				tableBar1.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				tableBar1.disableBorderSide(Rectangle.BOX);
				tableBar.addCell(tableBar1);
            PdfPCell  tableBar2  =new PdfPCell(new Paragraph(patientId,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
            tableBar2.disableBorderSide(Rectangle.BOX);
				tableBar2.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				tableBar2.setPaddingTop(0);
				tableBar2.setPaddingRight(60);
				tableBar.addCell(tableBar2);
            }
           //barcode end here
		
		//for showing logo in pdf page
		float[] widthsH={1f};
        PdfPTable tableH = new PdfPTable(widthsH);
        tableH.getDefaultCell().setBorder(Rectangle.BOX);
        tableH.setWidthPercentage(105);
    	Image qrimgH;
    	int dept=1525;
	 	if(deptId2 == dept ) {    
	 		qrimgH = Image.getInstance(path+"/images/Print_logos/logoAndAddress.png");
        }else{
        	qrimgH = Image.getInstance(path+"/images/Print_logos/logoAndAddress.png");
	    }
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
		
		Paragraph pa1 = new Paragraph(util.getStreetAddress(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
		pa1.setAlignment(Element.ALIGN_CENTER);
		
		Paragraph pa11 = new Paragraph(util.getMainAddress(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
		pa11.setAlignment(Element.ALIGN_CENTER);
		
		Paragraph pa12 = new Paragraph(util.getPhoneNo(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
		pa12.setAlignment(Element.ALIGN_CENTER);
		
		PdfPCell n1M1 	= 	new PdfPCell();
		n1M1.setBorder(PdfPCell.NO_BORDER);
		n1M1.addElement(pa);	
		n1M1.addElement(pa1);	
		n1M1.addElement(pa11);	
		//n1M1.addElement(pa12);
		n1M1.addElement(pa12);
		//tableH.addCell(n1M1);
		PdfPCell n11HHImg1 = new PdfPCell();
    	n11HHImg1.setBorder(PdfPCell.NO_BORDER);
		tableH.addCell(n11HHImg1);
	    document.add(tableH);
		
		String reportName	=	"REFUND VOUCHER";
		Paragraph pForm3			=	new Paragraph(reportName ,FontFactory.getFont("Calibri",10,Font.BOLD,Color.BLACK));
		pForm3.setAlignment(Paragraph.ALIGN_CENTER);
		
		String reportName1	=	"PHARMACY RETURN BILL";
		Paragraph pForm1			=	new Paragraph(reportName1 ,FontFactory.getFont("Calibri",8,Font.BOLD,Color.BLACK));
		pForm1.setAlignment(Paragraph.ALIGN_CENTER);
		
		document.add(pForm3);
		document.add(pForm1);
		document.add(tableBar);
		document.add(new Paragraph("\n"));
		
		float[] widths={0.20f,0.35f,0.20f,0.40f};
		PdfPTable table = new PdfPTable(widths);
		table.getDefaultCell().setBorder(Rectangle.NO_BORDER);
		table.setWidthPercentage(100);
		PdfPCell a1 =	new PdfPCell(new Paragraph("UH ID " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
		PdfPCell a2 =	new PdfPCell(new  Paragraph(""+patientId,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
		PdfPCell a3 =	new PdfPCell(new Paragraph("Bill No " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
		PdfPCell a4 =	new PdfPCell(new  Paragraph(""+receiptId,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
		table.addCell(a1);
		table.addCell(a2);
		table.addCell(a3);
		table.addCell(a4);
		
		PdfPCell  b11 =	new PdfPCell(new  Paragraph("Patient Name ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
		PdfPCell  b21 =	new PdfPCell(new  Paragraph(""+patientName,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
		PdfPCell  b31 =	new PdfPCell(new  Paragraph("Date ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
		PdfPCell  b41 =	new PdfPCell(new  Paragraph(""+sdf1.format(resultdate),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
		table.addCell(b11);
		table.addCell(b21);
		table.addCell(b31);
		table.addCell(b41);
		
		PdfPCell  b1 =	new PdfPCell(new  Paragraph("Doctor Name ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
		PdfPCell  b2 =	new PdfPCell(new  Paragraph(""+consultantName,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
		PdfPCell  b3 =	new PdfPCell(new  Paragraph("Age/Gender ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
		PdfPCell  b4 =	new PdfPCell(new  Paragraph(""+AgeOrGender,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
	
		table.addCell(b1);
		table.addCell(b2);
		table.addCell(b3);
		table.addCell(b4);
		
		
		PdfPCell  c1 =	new PdfPCell(new  Paragraph("DL No ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
		PdfPCell  c2 =	new PdfPCell(new  Paragraph("TS/HYD/2023-100214",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
		PdfPCell  c3 =	new PdfPCell(new  Paragraph("GSTIN",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
		PdfPCell  c4 =	new PdfPCell(new  Paragraph("36AAJCV1075C1ZG",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
	
		table.addCell(c1);
		table.addCell(c2);
		table.addCell(c3);
		table.addCell(c4);
		
		
		document.add(table);
		document.add(new Paragraph("\n"));
		
		PdfPTable table1;
		PdfPTable tableEmpty = null;
		if(gstFlag.equals("1")){
			float[] widths1={0.10f,0.45f,0.20f,0.20f,0.25f,0.30f,0.15f,0.20f,0.20f,0.20f,0.20f,0.20f,0.20f,0.20f,0.20f};
			table1 = new PdfPTable(widths1);
			float[] emptyWidths={0.10f,0.45f,0.20f,0.20f,0.25f,0.30f,0.15f,0.20f,0.40f,0.40f,0.40f,0.20f};
			tableEmpty = new PdfPTable(emptyWidths);
			tableEmpty.setWidthPercentage(100);
		}else{
			float[] widths1={0.10f,0.45f,0.10f,0.25f,0.25f,0.08f,0.20f,0.25f};
			 table1 = new PdfPTable(widths1);
		}
		
		table1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
		table1.setWidthPercentage(100);
		PdfPCell  e0 = new PdfPCell(new Paragraph("S.No" ,FontFactory.getFont("Calibri",8,Font.BOLD,Color.BLACK)));
		PdfPCell  e1 = new PdfPCell(new Paragraph("DESCRIPTION" ,FontFactory.getFont("Calibri",8,Font.BOLD,Color.BLACK)));
		PdfPCell  e2 = new PdfPCell(new Paragraph("SCH" ,FontFactory.getFont("Calibri",8,Font.BOLD,Color.BLACK)));
		PdfPCell  e3 = new PdfPCell(new Paragraph("Batch No" ,FontFactory.getFont("Calibri",8,Font.BOLD,Color.BLACK)));
		PdfPCell  e4 = new PdfPCell(new Paragraph("Exp. Date" ,FontFactory.getFont("Calibri",8,Font.BOLD,Color.BLACK)));
		PdfPCell  e5 = new PdfPCell(new Paragraph("Qty" ,FontFactory.getFont("Calibri",8,Font.BOLD,Color.BLACK)));
		PdfPCell  e6 = new PdfPCell(new Paragraph("Unit Price" ,FontFactory.getFont("Calibri",8,Font.BOLD,Color.BLACK)));
		PdfPCell  e7 = new PdfPCell(new Paragraph("Total" ,FontFactory.getFont("Calibri",8,Font.BOLD,Color.BLACK)));
		e0.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
		e1.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
		e2.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
		e3.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
		e4.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
		e5.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
		e6.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
		e7.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
		
		PdfPCell f8 =null;
		PdfPCell f9 =null;
		PdfPCell f10 =null;
		PdfPCell f11 =null;
		PdfPCell f12 =null;
		PdfPCell f13 =null;
		PdfPCell f14 =null;
		if(gstFlag.equals("1")){
		  f8 = new PdfPCell(new Paragraph("(%)" ,FontFactory.getFont("Calibri",8,Font.BOLD,Color.BLACK)));
		  f9 = new PdfPCell(new Paragraph("Amt" ,FontFactory.getFont("Calibri",8,Font.BOLD,Color.BLACK)));
		  f10 = new PdfPCell(new Paragraph("(%)" ,FontFactory.getFont("Calibri",8,Font.BOLD,Color.BLACK)));
		  f11 = new PdfPCell(new Paragraph("Amt" ,FontFactory.getFont("Calibri",8,Font.BOLD,Color.BLACK)));
		  f12 = new PdfPCell(new Paragraph("(%)" ,FontFactory.getFont("Calibri",8,Font.BOLD,Color.BLACK)));
		  f13 = new PdfPCell(new Paragraph("Amt" ,FontFactory.getFont("Calibri",8,Font.BOLD,Color.BLACK)));
		  f14 = new PdfPCell(new Paragraph("HSN Code" ,FontFactory.getFont("Calibri",8,Font.BOLD,Color.BLACK)));
		
		  f8.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
		  f9.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
		  f10.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
		  f11.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
		  f12.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
		  f13.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
		  f14.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			
		  e0.disableBorderSide(Rectangle.TOP);
		  e1.disableBorderSide(Rectangle.TOP);
		  e2.disableBorderSide(Rectangle.TOP);
		  e3.disableBorderSide(Rectangle.TOP);
		  e4.disableBorderSide(Rectangle.TOP);
		  e5.disableBorderSide(Rectangle.TOP);
		  e6.disableBorderSide(Rectangle.TOP);
		  e7.disableBorderSide(Rectangle.TOP);
		  f14.disableBorderSide(Rectangle.TOP);
		
		}
		table1.addCell(e0);
		table1.addCell(e1);
		if(gstFlag.equals("1")){
		table1.addCell(f14);
		}
		table1.addCell(e2);
		table1.addCell(e3);
		table1.addCell(e4);
		table1.addCell(e5);
		table1.addCell(e6);
		if(gstFlag.equals("1")){
		table1.addCell(f8);
		table1.addCell(f9);
		table1.addCell(f10);
		table1.addCell(f11);
		table1.addCell(f12);
		table1.addCell(f13);
		}
		table1.addCell(e7);
		if(gstFlag.equals("1")){
			PdfPCell  d1 = new PdfPCell(new Paragraph(" ",FontFactory.getFont("Calibri",8,Font.BOLD,Color.BLACK)));
			PdfPCell  cg = new PdfPCell(new Paragraph("CGST",FontFactory.getFont("Calibri",8,Font.BOLD,Color.BLACK)));
			PdfPCell  sg = new PdfPCell(new Paragraph("SGST",FontFactory.getFont("Calibri",8,Font.BOLD,Color.BLACK)));
			PdfPCell  ig = new PdfPCell(new Paragraph("IGST",FontFactory.getFont("Calibri",8,Font.BOLD,Color.BLACK)));
			d1.disableBorderSide(Rectangle.BOTTOM);
			cg.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			sg.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			ig.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			tableEmpty.addCell(d1);
			tableEmpty.addCell(d1);
			tableEmpty.addCell(d1);
			tableEmpty.addCell(d1);
			tableEmpty.addCell(d1);
			tableEmpty.addCell(d1);
			tableEmpty.addCell(d1);
			tableEmpty.addCell(d1);
			tableEmpty.addCell(cg);
			tableEmpty.addCell(sg);
			tableEmpty.addCell(ig);
			tableEmpty.addCell(d1);
			document.add(tableEmpty);
		}
		
		int sNo=0,qty=0;
		double mrp = 0.0,total=0.0,discAmnt=0.00,grandTotal = 0.0,grandSgstFinal=0.0,grandCgstFinal=0.0,grandIgstFinal=0.0;
		Date expDate = null;
		String matDesc = "",batchNo = "";
		if(pharmacyReturnList!=null && pharmacyReturnList.size()>0){
			for (RetServiceDrugsItemTbl pharmacy : pharmacyReturnList) {
				if(pharmacy.getReturnedQuantity()!=null && pharmacy.getReturnedQuantity()>0){ 
					sNo = sNo+1;
					PdfPCell  e10 = new PdfPCell(new Paragraph(""+sNo ,FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK)));
					matDesc = "";
					if(pharmacy.getMsMatServiceHeaderSpTbl()!=null){
						matDesc = pharmacy.getMsMatServiceHeaderSpTbl().getMaterialDesc();
					}
					PdfPCell  e11 = new PdfPCell(new Paragraph(matDesc ,FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK)));
					//SCH
					PdfPCell  e12 = new PdfPCell(new Paragraph("" ,FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK)));
					batchNo = "";
					if(pharmacy.getBatchNo()!=null){
						batchNo =  pharmacy.getBatchNo();
					}
					PdfPCell  e13 = new PdfPCell(new Paragraph(batchNo ,FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK)));
					if(pharmacy.getExpDate()!=null){
						expDate =  pharmacy.getExpDate();
					}
					PdfPCell  e14 = new PdfPCell(new Paragraph(sdf.format(expDate) ,FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK)));
					qty = 0;
					mrp = 0;
					if(pharmacy.getReturnedQuantity()!=null){ 						
					   qty = pharmacy.getReturnedQuantity(); 	
					}
					PdfPCell  e15 = new PdfPCell(new Paragraph(""+qty ,FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK)));
					if(pharmacy.getUnitPrice()!=null){
						mrp	= pharmacy.getUnitPrice();
					}
					PdfPCell  e16 = new PdfPCell(new Paragraph(""+df.format(mrp) ,FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK)));
					
					total 		= 	qty*mrp;
					grandTotal	=	grandTotal + total;
					
					//cgst per
					Double cgstPer=0.0,sgstPer=0.0,igstPer=0.0; 
					if(pharmacy.getCgstTaxId()!=null){
						cgstPer = pharmacy.getCgstTaxId().getTaxRate();
					}
					//sgstPer
					if(pharmacy.getSgstTaxId()!=null){
						sgstPer = pharmacy.getSgstTaxId().getTaxRate();
					}
					//igstPEr
					if(pharmacy.getIgstTaxId()!=null){
						igstPer = pharmacy.getIgstTaxId().getTaxRate();
					}
					//cgst amt
					Double cgstAmt=0.0,sgstAmt=0.0,igstAmt=0.0;
					if(pharmacy.getCgstItemAmt()!=null){
						cgstAmt = pharmacy.getCgstItemAmt();
					}
					//sgst amt
					if(pharmacy.getSgstItemAmt()!=null){
						sgstAmt = pharmacy.getSgstItemAmt();
					}
					//igst amt
					if(pharmacy.getIgstItemAmt()!=null){
						igstAmt = pharmacy.getIgstItemAmt();
					}
					String hsnCode="";
					if(pharmacy.getMsMatServiceHeaderSpTbl()!=null && pharmacy.getMsMatServiceHeaderSpTbl().getHsnCode()!=null && !pharmacy.getMsMatServiceHeaderSpTbl().getHsnCode().equals("")){
						hsnCode = pharmacy.getMsMatServiceHeaderSpTbl().getHsnCode();
					}
					grandSgstFinal = grandSgstFinal+sgstAmt;
					grandCgstFinal = grandCgstFinal+cgstAmt;
					grandIgstFinal = grandIgstFinal+igstAmt;
					PdfPCell e17 =null;
					PdfPCell f18 =null;
					PdfPCell f19 =null;
					PdfPCell f20 =null;
					PdfPCell f21 =null;
					PdfPCell f22 =null;
					PdfPCell f23 =null;
					if(gstFlag.equals("1")){
					  e17 = new PdfPCell(new Paragraph(""+cgstPer ,FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK)));
					  f18 = new PdfPCell(new Paragraph(""+sgstPer ,FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK)));
					  f19 = new PdfPCell(new Paragraph(""+igstPer ,FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK)));
					  f20 = new PdfPCell(new Paragraph(""+cgstAmt ,FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK)));
					  f21 = new PdfPCell(new Paragraph(""+sgstAmt,FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK)));
					  f22 = new PdfPCell(new Paragraph(""+igstAmt ,FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK)));
					  f23 = new PdfPCell(new Paragraph(""+hsnCode ,FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK)));
					
					}
					//tot
					PdfPCell  f24 = new PdfPCell(new Paragraph(""+df.format(total) ,FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK)));
					
					if(pharmacy.getReturnedQuantity()!=null){
						if(pharmacy.getDiscountAmount()!=null){
							discAmnt	=	discAmnt + pharmacy.getDiscountAmount();
						}
					}
					e10.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					e11.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					e12.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					e13.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					e14.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					e15.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					e16.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					if(gstFlag.equals("1")){
					e17.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					}
					table1.addCell(e10);
					table1.addCell(e11);
					if(gstFlag.equals("1")){
					table1.addCell(f23);
					}
					table1.addCell(e12);
					table1.addCell(e13);
					table1.addCell(e14);
					table1.addCell(e15);
					table1.addCell(e16);
					if(gstFlag.equals("1")){
					table1.addCell(e17);
					table1.addCell(f20);
					table1.addCell(f18);
					table1.addCell(f21);
					table1.addCell(f19);
					table1.addCell(f22);
					}
					table1.addCell(f24);
				}
			}
		}
		document.add(table1);
		
		
		float[] widths2 = {0.55f,0.30f,0.15f};
		PdfPTable table2 = new PdfPTable(widths2);        
		table2.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
		table2.setWidthPercentage(100);
		
		
		PdfPTable table22 = new PdfPTable(widths2);        
		table22.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
		table22.setWidthPercentage(100);
		
		
		if(gstFlag.equals("1")){
			//subtotal
			PdfPCell  m11  =new PdfPCell(new Paragraph("",FontFactory.getFont("Calibri",12,Font.BOLD,Color.BLACK)));
			PdfPCell  m21  =new PdfPCell(new Paragraph("Sub Total",FontFactory.getFont("Calibri",12,Font.BOLD,Color.BLACK)));
			PdfPCell  m31  =new PdfPCell(new Paragraph(""+df.format(grandTotal),FontFactory.getFont("Calibri",12,Font.BOLD,Color.BLACK)));
			m31.disableBorderSide(Rectangle.BOX);
			m21.disableBorderSide(Rectangle.BOX);
			m11.disableBorderSide(Rectangle.BOX);
			
			m31.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			m21.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			m11.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			
			table22.addCell(m11);
			table22.addCell(m21);
			table22.addCell(m31);
			
			//Discount
			PdfPCell  m111  =new PdfPCell(new Paragraph("",FontFactory.getFont("Calibri",12,Font.BOLD,Color.BLACK)));
			PdfPCell  m211  =new PdfPCell(new Paragraph("Discount",FontFactory.getFont("Calibri",12,Font.BOLD,Color.BLACK)));
			PdfPCell  m311  =new PdfPCell(new Paragraph(""+df.format(discAmnt),FontFactory.getFont("Calibri",12,Font.BOLD,Color.BLACK)));
			m311.disableBorderSide(Rectangle.BOX);
			m211.disableBorderSide(Rectangle.BOX);
			m111.disableBorderSide(Rectangle.BOX);
			
			m311.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			m211.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			m111.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			
			table22.addCell(m111);
			table22.addCell(m211);
			table22.addCell(m311);
			
			//Total Bill Value
			PdfPCell  m1111  =new PdfPCell(new Paragraph("",FontFactory.getFont("Calibri",12,Font.BOLD,Color.BLACK)));
			PdfPCell  m2111  =new PdfPCell(new Paragraph("Tot Bill Value",FontFactory.getFont("Calibri",12,Font.BOLD,Color.BLACK)));
			PdfPCell  m3111  =new PdfPCell(new Paragraph(""+df.format(Math.round(grandTotal-discAmnt)),FontFactory.getFont("Calibri",12,Font.BOLD,Color.BLACK)));
			m3111.disableBorderSide(Rectangle.BOX);
			m2111.disableBorderSide(Rectangle.BOX);
			m1111.disableBorderSide(Rectangle.BOX);
			
			m3111.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			m2111.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			m1111.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			
			table22.addCell(m1111);
			table22.addCell(m2111);
			table22.addCell(m3111);
			
			document.add(table22);
			document.add(new Paragraph("_________________________________________________________________________"));
			document.add(new Paragraph("\n"));
			
			
			
		PdfPCell  f1  = new PdfPCell(new Paragraph("",FontFactory.getFont("Calibri",12,Font.NORMAL,Color.BLACK)));
		PdfPCell  f2  = new PdfPCell(new Paragraph("Net Amount",FontFactory.getFont("Calibri",12,Font.BOLD,Color.BLACK)));
		PdfPCell  f3  = new PdfPCell(new Paragraph(""+df.format(grandTotal-grandCgstFinal-grandSgstFinal-grandIgstFinal-discAmnt),FontFactory.getFont("Calibri",12,Font.BOLD,Color.BLACK)));
		f3.disableBorderSide(Rectangle.BOX);
		f2.disableBorderSide(Rectangle.BOX);
		f1.disableBorderSide(Rectangle.BOX);
		f1.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
		f2.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
		f3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
		table2.addCell(f1);
		table2.addCell(f2);
		table2.addCell(f3);
		}else{
			PdfPCell  f1  = new PdfPCell(new Paragraph("",FontFactory.getFont("Calibri",12,Font.NORMAL,Color.BLACK)));
			PdfPCell  f2  = new PdfPCell(new Paragraph("Net Amount",FontFactory.getFont("Calibri",12,Font.BOLD,Color.BLACK)));
			PdfPCell  f3  = new PdfPCell(new Paragraph(""+df.format(grandTotal),FontFactory.getFont("Calibri",12,Font.BOLD,Color.BLACK)));
			f3.disableBorderSide(Rectangle.BOX);
			f2.disableBorderSide(Rectangle.BOX);
			f1.disableBorderSide(Rectangle.BOX);
			f1.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			f2.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			f3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			table2.addCell(f1);
			table2.addCell(f2);
			table2.addCell(f3);
		}
		
		if(gstFlag.equals("1")){
		//Cgsttot
		PdfPCell  f100  = new PdfPCell(new Paragraph("",FontFactory.getFont("Calibri",12,Font.NORMAL,Color.BLACK)));
		PdfPCell  f20  = new PdfPCell(new Paragraph("CGST Amount",FontFactory.getFont("Calibri",12,Font.BOLD,Color.BLACK)));
		PdfPCell  f30  = new PdfPCell(new Paragraph(""+df.format(grandCgstFinal),FontFactory.getFont("Calibri",12,Font.BOLD,Color.BLACK)));
		f30.disableBorderSide(Rectangle.BOX);
		f20.disableBorderSide(Rectangle.BOX);
		f100.disableBorderSide(Rectangle.BOX);
		f100.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
		f20.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
		f30.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
		table2.addCell(f100);
		table2.addCell(f20);
		table2.addCell(f30);
		//Sgsttot
		PdfPCell  f110  = new PdfPCell(new Paragraph("",FontFactory.getFont("Calibri",12,Font.NORMAL,Color.BLACK)));
		PdfPCell  f21  = new PdfPCell(new Paragraph("SGST Amount",FontFactory.getFont("Calibri",12,Font.BOLD,Color.BLACK)));
		PdfPCell  f31  = new PdfPCell(new Paragraph(""+df.format(grandSgstFinal),FontFactory.getFont("Calibri",12,Font.BOLD,Color.BLACK)));
		f31.disableBorderSide(Rectangle.BOX);
		f21.disableBorderSide(Rectangle.BOX);
		f110.disableBorderSide(Rectangle.BOX);
		f110.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
		f21.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
		f31.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
		table2.addCell(f110);
		table2.addCell(f21);
		table2.addCell(f31);
		//igsttot
		PdfPCell  f120  = new PdfPCell(new Paragraph("",FontFactory.getFont("Calibri",12,Font.NORMAL,Color.BLACK)));
		PdfPCell  f22 = new PdfPCell(new Paragraph("IGST Amount",FontFactory.getFont("Calibri",12,Font.BOLD,Color.BLACK)));
		PdfPCell  f32  = new PdfPCell(new Paragraph(""+df.format(grandIgstFinal),FontFactory.getFont("Calibri",12,Font.BOLD,Color.BLACK)));
		f32.disableBorderSide(Rectangle.BOX);
		f22.disableBorderSide(Rectangle.BOX);
		f120.disableBorderSide(Rectangle.BOX);
		f120.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
		f22.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
		f32.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
		table2.addCell(f120);
		table2.addCell(f22);
		table2.addCell(f32);
		}
		
		
		PdfPCell  h1  = new PdfPCell(new Paragraph("",FontFactory.getFont("Calibri",12,Font.NORMAL,Color.BLACK)));
		PdfPCell  h2  = new PdfPCell(new Paragraph("Total Amount",FontFactory.getFont("Calibri",12,Font.BOLD,Color.BLACK)));
		PdfPCell  h3  = new PdfPCell(new Paragraph(""+df.format(Math.round(grandTotal-discAmnt)),FontFactory.getFont("Calibri",12,Font.BOLD,Color.BLACK)));
		h3.disableBorderSide(Rectangle.BOX);
		h2.disableBorderSide(Rectangle.BOX);
		h1.disableBorderSide(Rectangle.BOX);
		h1.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
		h2.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
		h3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
		table2.addCell(h1);
		table2.addCell(h2);
		table2.addCell(h3);
		document.add(table2);
		
		document.add(new Paragraph("\n"));
		Paragraph i1 =new  Paragraph("Received with Thanks From "+patientName+" an amount of Rs "+df.format(Math.round(grandTotal-discAmnt))+" /-",FontFactory.getFont("Calibri",12,Font.NORMAL,Color.BLACK));
		
		float[] widths3 = {100};
		PdfPTable table3 = new PdfPTable(widths3);
		table3.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
		table3.setWidthPercentage(100);
		PdfPCell j3 = new PdfPCell(new  Paragraph(""+generatedBy,FontFactory.getFont("Calibri",12,Font.NORMAL,Color.BLACK)));
		j3.disableBorderSide(Rectangle.BOX);
		j3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
		table3.addCell(j3);
		document.add(table3);
		
		//document.add(new Paragraph("\n"));
		
		//Paragraph para1 =new  Paragraph("Note: 1. Goods will not be taken back after 90 days from date of purchase",FontFactory.getFont("Calibri",10,Font.NORMAL,Color.BLACK));
		Paragraph para1 =new  Paragraph("Price inclusive of Surcharge & Taxes. Goods once sold will not be taken back.",FontFactory.getFont("Calibri",10,Font.NORMAL,Color.BLACK));
		para1.setAlignment(Paragraph.ALIGN_LEFT);
		document.add(para1);
		Paragraph para2 =new  Paragraph("Please consult with Physician before use.",FontFactory.getFont("Calibri",10,Font.NORMAL,Color.BLACK));
		para2.setAlignment(Paragraph.ALIGN_LEFT);
		document.add(para2);
		document.add(new Paragraph("\n"));
		Paragraph para3 =new  Paragraph("Thank you for choosing "+util.getHospitals()+".",FontFactory.getFont("Calibri",10,Font.NORMAL,Color.BLACK));
		para3.setAlignment(Paragraph.ALIGN_CENTER);
		document.add(para3);
		
		document.close();	
		}catch(Exception e){
			session.getTransaction().rollback();
			util.printStackTraceMessage(e);
			log.equals(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return receiptId;
	}
	public String printForPharmacyReturnedwithoutLogo(String receiptId,String returnedId, String EmpCode,String path){
		Session session  = HibernateUtil.getSessionFactory().openSession();
		ArrayList<RetServiceDrugsItemTbl> pharmacyReturnList = null;
		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
		SimpleDateFormat sdf1 = new SimpleDateFormat("dd/MM/yyyy HH:mm");
		SimpleDateFormat sdfd =	new SimpleDateFormat(util.getDateFormat());
		DecimalFormat df = new DecimalFormat("#0.00");
		try{
			long serverTime 					    =	System.currentTimeMillis(); 
			java.util.Date resultdate 			    =	new java.util.Date(serverTime);
			String patientId = "",patientName = "";
			String consultantName="";
			String gender="";
			String age="";
			String AgeOrGender="";
			String gstFlag = null;
			byte[] barcode1;
	        String barCodeConvert =null;
			String episodeId = "";
			session.beginTransaction();
			try{
				pharmacyReturnList = (ArrayList<RetServiceDrugsItemTbl>) session.createQuery("from RetServiceDrugsItemTbl r where r.returnedServiceDrugsHeaderTbl.returnedId='"+returnedId+"'").list();
				
				if(pharmacyReturnList!=null && pharmacyReturnList.size()>0){
					for (int i = 0; i < pharmacyReturnList.size(); i++) {
						RetServiceDrugsItemTbl pharmacy = pharmacyReturnList.get(i);
						if(pharmacy.getReturnedServiceDrugsHeaderTbl().getPharStockIssueHeaderTbl()!=null && pharmacy.getReturnedServiceDrugsHeaderTbl().getPharStockIssueHeaderTbl().getPatientDetailsTbl()!=null){
							patientId = pharmacy.getReturnedServiceDrugsHeaderTbl().getPharStockIssueHeaderTbl().getPatientDetailsTbl().getPatientId();
							episodeId = pharmacy.getReturnedServiceDrugsHeaderTbl().getPharStockIssueHeaderTbl().getEpisodeDetailsTbl().getEpisodeId();
							patientName = util.getPatientFullName(pharmacy.getReturnedServiceDrugsHeaderTbl().getPharStockIssueHeaderTbl().getPatientDetailsTbl());
						}
						if(pharmacy.getReturnedServiceDrugsHeaderTbl().getPharStockIssueHeaderTbl()!=null){
						}
						if(pharmacy.getReturnedServiceDrugsHeaderTbl().getPharStockIssueHeaderTbl()!=null){
							if(pharmacy.getReturnedServiceDrugsHeaderTbl().getPharStockIssueHeaderTbl().getEpisodeDetailsTbl().getEpisodeId().contains("RTED"))
							{
								consultantName = pharmacy.getReturnedServiceDrugsHeaderTbl().getPharStockIssueHeaderTbl().getPrescribedBy();
							}
							else if(pharmacy.getReturnedServiceDrugsHeaderTbl().getPharStockIssueHeaderTbl().getEpisodeDetailsTbl().getEpisodeId().contains("OP")){
								if(pharmacy.getReturnedServiceDrugsHeaderTbl().getPharStockIssueHeaderTbl().getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName()!=null){
									consultantName = consultantName+" "+pharmacy.getReturnedServiceDrugsHeaderTbl().getPharStockIssueHeaderTbl().getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName();
								}
								if(pharmacy.getReturnedServiceDrugsHeaderTbl().getPharStockIssueHeaderTbl().getEpisodeDetailsTbl().getEmpDetailsTbl().getLastName()!=null){
								consultantName = consultantName+" "+pharmacy.getReturnedServiceDrugsHeaderTbl().getPharStockIssueHeaderTbl().getEpisodeDetailsTbl().getEmpDetailsTbl().getLastName();
								}
							}
							if(consultantName!=null && !consultantName.equals("")){
								consultantName	=	pharmacy.getReturnedServiceDrugsHeaderTbl().getPharStockIssueHeaderTbl().getPrescribedBy();
							}
							if(pharmacy.getReturnedServiceDrugsHeaderTbl().getPharStockIssueHeaderTbl()!=null && pharmacy.getReturnedServiceDrugsHeaderTbl().getPharStockIssueHeaderTbl().getPatientDetailsTbl().getDob()!=null){
								age			=	util.convertDatetoAge(sdfd.format(pharmacy.getReturnedServiceDrugsHeaderTbl().getPharStockIssueHeaderTbl().getPatientDetailsTbl().getDob()));
							}
							if(pharmacy.getReturnedServiceDrugsHeaderTbl().getPharStockIssueHeaderTbl()!=null && pharmacy.getReturnedServiceDrugsHeaderTbl().getPharStockIssueHeaderTbl().getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()!=null){
								gender=pharmacy.getReturnedServiceDrugsHeaderTbl().getPharStockIssueHeaderTbl().getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc();
								
							}
							if(pharmacy.getReturnedServiceDrugsHeaderTbl()!=null && pharmacy.getReturnedServiceDrugsHeaderTbl().getTotalGstAmount()!=null){
							}
							if(pharmacy.getReturnedServiceDrugsHeaderTbl()!=null && pharmacy.getReturnedServiceDrugsHeaderTbl().getGstFlag()!=null){
								gstFlag = pharmacy.getReturnedServiceDrugsHeaderTbl().getGstFlag();
							}
						
							
						}
						break;
					}
			}
			session.getTransaction().commit();
			}
			catch(Exception e){
				session.getTransaction().rollback();
				util.printStackTraceMessage(e);
				log.equals(e);
			}
			if(age.equals(""))
			{
				AgeOrGender=AgeOrGender+""+gender;
			}else{
				AgeOrGender=AgeOrGender+""+age+"/"+gender;
			}
			//pdf code
			com.lowagie.text.Document document 		=	 new com.lowagie.text.Document(PageSize.A4, 50, 50, 30, 30);
			String str 				=	 path;
			str 					=	 str+"/Prints/PharmacyReturnedBillwithout"+receiptId+".pdf";
			PdfWriter.getInstance(document,new FileOutputStream(str));
			document.open();
			//Added for barcode by srikar
			 //barcode start here 
           float[] widthBar={1f};
                   PdfPTable tableBar = new PdfPTable(widthBar);
                   tableBar.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
                   tableBar.setWidthPercentage(100);
					EpisodeDetailsTbl episodeDetailsTbl =(EpisodeDetailsTbl)util.getObjectWithTwoConditions("EpisodeDetailsTbl", "episodeId", episodeId, "patientDetailsTbl.patientId", patientId);
                   if(episodeDetailsTbl.getPatientDetailsTbl().getBarcode()!=null && !episodeDetailsTbl.getPatientDetailsTbl().getBarcode().equals("")){			
       				 barcode1=Base64.encodeBase64(episodeDetailsTbl.getPatientDetailsTbl().getBarcode());
                        barCodeConvert = new String(barcode1); 
       			
                    byte[] imgCodeDecode = Base64.decodeBase64(barCodeConvert.getBytes()); 
                   Image barCodeImage =Image.getInstance(imgCodeDecode);
                   barCodeImage.scaleToFit(150, 100);
                   PdfPCell  tableBar1  =new PdfPCell(barCodeImage);
                   tableBar1.setFixedHeight(25);
   				tableBar1.setPaddingTop(2);
   				tableBar1.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
   				tableBar1.disableBorderSide(Rectangle.BOX);
   				tableBar.addCell(tableBar1);
                   PdfPCell  tableBar2  =new PdfPCell(new Paragraph(patientId,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
                  tableBar2.disableBorderSide(Rectangle.BOX);
   				tableBar2.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
   				tableBar2.setPaddingTop(0);
   				tableBar2.setPaddingRight(60);
   				tableBar.addCell(tableBar2);
   				 }
               //barcode end here
			// logo and address by Rahiman 
			 float[] widthsH={1f};
       	        PdfPTable tableH = new PdfPTable(widthsH);
       	        tableH.getDefaultCell().setBorder(Rectangle.BOX);
       	        tableH.setWidthPercentage(105);
       	    	Image qrimgH;
       			qrimgH = Image.getInstance(path+"/images/Print_logos/logoAndAddress.png");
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
			
			Paragraph pa13 = new Paragraph(util.getPhoneNo(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			pa12.setAlignment(Element.ALIGN_CENTER);
			
			PdfPCell n1M1 	= 	new PdfPCell();
			n1M1.setBorder(PdfPCell.NO_BORDER);
			n1M1.addElement(pa);	
			n1M1.addElement(pa11);	
			n1M1.addElement(pa12);
			n1M1.addElement(pa13);
			//tableH.addCell(n1M1);
			PdfPCell n11HHImg1 = new PdfPCell();
	    	n11HHImg1.setBorder(PdfPCell.NO_BORDER);
			tableH.addCell(n11HHImg1);
		    
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			String reportName	=	"PHARMACY RETURN BILL";
			Paragraph pForm3			=	new Paragraph(reportName ,FontFactory.getFont("Calibri",10,Font.BOLD,Color.BLACK));
			pForm3.setAlignment(Paragraph.ALIGN_CENTER);
			document.add(pForm3);
			document.add(tableBar);
			document.add(new Paragraph("\n"));
			
			float[] widths={0.24f,0.35f,0.24f,0.35f};
			PdfPTable table = new PdfPTable(widths);
			table.getDefaultCell().setBorder(Rectangle.NO_BORDER);
			table.setWidthPercentage(100);
			PdfPCell a1 =	new PdfPCell(new Paragraph("UH ID " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell a2 =	new PdfPCell(new  Paragraph(""+patientId,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell a3 =	new PdfPCell(new Paragraph("Bill No " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell a4 =	new PdfPCell(new  Paragraph(""+receiptId,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
		
			table.addCell(a1);
			table.addCell(a2);
			table.addCell(a3);
			table.addCell(a4);
			
			PdfPCell  b11 =	new PdfPCell(new  Paragraph("Patient Name ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  b21 =	new PdfPCell(new  Paragraph(""+patientName,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  b31 =	new PdfPCell(new  Paragraph("Date ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  b41 =	new PdfPCell(new  Paragraph(""+sdf1.format(resultdate),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
	
			table.addCell(b11);
			table.addCell(b21);
			table.addCell(b31);
			table.addCell(b41);
			
			PdfPCell  b1 =	new PdfPCell(new  Paragraph("Doctor Name ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  b2 =	new PdfPCell(new  Paragraph(""+consultantName,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  b3 =	new PdfPCell(new  Paragraph("Age/Gender ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  b4 =	new PdfPCell(new  Paragraph(""+AgeOrGender,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
		
			table.addCell(b1);
			table.addCell(b2);
			table.addCell(b3);
			table.addCell(b4);
			
			PdfPCell  c1 =	new PdfPCell(new  Paragraph("DL No ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  c2 =	new PdfPCell(new  Paragraph("WB/NPG/783-S, WB/NPG/783-SB",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  c3 =	new PdfPCell(new  Paragraph("GSTIN ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  c4 =	new PdfPCell(new  Paragraph("36AAJCV1075C1ZG",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table.addCell(c1);
			table.addCell(c2);
			table.addCell(c3);
			table.addCell(c4);
			
			document.add(table);
			document.add(new Paragraph("\n"));
			PdfPTable table1;
			PdfPTable tableEmpty = null;
			if(gstFlag.equals("1")){
				float[] widths1={0.10f,0.45f,0.20f,0.20f,0.25f,0.30f,0.15f,0.20f,0.20f,0.20f,0.20f,0.20f,0.20f,0.20f,0.20f};
				table1 = new PdfPTable(widths1);
				float[] emptyWidths={0.10f,0.45f,0.20f,0.20f,0.25f,0.30f,0.15f,0.20f,0.40f,0.40f,0.40f,0.20f};
				tableEmpty = new PdfPTable(emptyWidths);
				tableEmpty.setWidthPercentage(100);
			}else{
				float[] widths1={0.10f,0.45f,0.10f,0.25f,0.25f,0.08f,0.20f,0.25f};
				 table1 = new PdfPTable(widths1);
			}
			table1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table1.setWidthPercentage(100);
			PdfPCell  e0 = new PdfPCell(new Paragraph("S.No" ,FontFactory.getFont("Calibri",8,Font.BOLD,Color.BLACK)));
			PdfPCell  e1 = new PdfPCell(new Paragraph("DESCRIPTION" ,FontFactory.getFont("Calibri",8,Font.BOLD,Color.BLACK)));
			PdfPCell  e2 = new PdfPCell(new Paragraph("SCH" ,FontFactory.getFont("Calibri",8,Font.BOLD,Color.BLACK)));
			PdfPCell  e3 = new PdfPCell(new Paragraph("Batch No" ,FontFactory.getFont("Calibri",8,Font.BOLD,Color.BLACK)));
			PdfPCell  e4 = new PdfPCell(new Paragraph("Exp. Date" ,FontFactory.getFont("Calibri",8,Font.BOLD,Color.BLACK)));
			PdfPCell  e5 = new PdfPCell(new Paragraph("Qty" ,FontFactory.getFont("Calibri",8,Font.BOLD,Color.BLACK)));
			PdfPCell  e6 = new PdfPCell(new Paragraph("Unit Price" ,FontFactory.getFont("Calibri",8,Font.BOLD,Color.BLACK)));
			PdfPCell  e7 = new PdfPCell(new Paragraph("Total" ,FontFactory.getFont("Calibri",8,Font.BOLD,Color.BLACK)));
			e0.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e1.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e2.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e3.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e4.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e5.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e6.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e7.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			PdfPCell f8 = null;
			PdfPCell f9 = null;
			PdfPCell f10 = null;
			PdfPCell f11 = null;
			PdfPCell f12 = null;
			PdfPCell f13 = null;
			PdfPCell f14 = null;
			if(gstFlag.equals("1")){
				  f8 = new PdfPCell(new Paragraph("(%)" ,FontFactory.getFont("Calibri",8,Font.BOLD,Color.BLACK)));
				  f9 = new PdfPCell(new Paragraph("Amt" ,FontFactory.getFont("Calibri",8,Font.BOLD,Color.BLACK)));
				  f10 = new PdfPCell(new Paragraph("(%)" ,FontFactory.getFont("Calibri",8,Font.BOLD,Color.BLACK)));
				  f11 = new PdfPCell(new Paragraph("Amt" ,FontFactory.getFont("Calibri",8,Font.BOLD,Color.BLACK)));
				  f12 = new PdfPCell(new Paragraph("(%)" ,FontFactory.getFont("Calibri",8,Font.BOLD,Color.BLACK)));
				  f13 = new PdfPCell(new Paragraph("Amt" ,FontFactory.getFont("Calibri",8,Font.BOLD,Color.BLACK)));
				  f14 = new PdfPCell(new Paragraph("HSN Code" ,FontFactory.getFont("Calibri",8,Font.BOLD,Color.BLACK)));
				
				  f8.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				  f9.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				  f10.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				  f11.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				  f12.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				  f13.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				  f14.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				  
				  e0.disableBorderSide(Rectangle.TOP);
				  e1.disableBorderSide(Rectangle.TOP);
				  e2.disableBorderSide(Rectangle.TOP);
				  e3.disableBorderSide(Rectangle.TOP);
				  e4.disableBorderSide(Rectangle.TOP);
				  e5.disableBorderSide(Rectangle.TOP);
				  e6.disableBorderSide(Rectangle.TOP);
				  e7.disableBorderSide(Rectangle.TOP);
				  f14.disableBorderSide(Rectangle.TOP);
				}
			table1.addCell(e0);
			table1.addCell(e1);
			if(gstFlag.equals("1")){
			table1.addCell(f14);
			}
			table1.addCell(e2);
			table1.addCell(e3);
			table1.addCell(e4);
			table1.addCell(e5);
			table1.addCell(e6);
			if(gstFlag.equals("1")){
			table1.addCell(f8);
			table1.addCell(f9);
			table1.addCell(f10);
			table1.addCell(f11);
			table1.addCell(f12);
			table1.addCell(f13);
			}
			table1.addCell(e7);
			if(gstFlag.equals("1")){
				PdfPCell  d1 = new PdfPCell(new Paragraph(" ",FontFactory.getFont("Calibri",8,Font.BOLD,Color.BLACK)));
				PdfPCell  cg = new PdfPCell(new Paragraph("CGST",FontFactory.getFont("Calibri",8,Font.BOLD,Color.BLACK)));
				PdfPCell  sg = new PdfPCell(new Paragraph("SGST",FontFactory.getFont("Calibri",8,Font.BOLD,Color.BLACK)));
				PdfPCell  ig = new PdfPCell(new Paragraph("IGST",FontFactory.getFont("Calibri",8,Font.BOLD,Color.BLACK)));
				d1.disableBorderSide(Rectangle.BOTTOM);
				cg.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				sg.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				ig.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				tableEmpty.addCell(d1);
				tableEmpty.addCell(d1);
				tableEmpty.addCell(d1);
				tableEmpty.addCell(d1);
				tableEmpty.addCell(d1);
				tableEmpty.addCell(d1);
				tableEmpty.addCell(d1);
				tableEmpty.addCell(d1);
				tableEmpty.addCell(cg);
				tableEmpty.addCell(sg);
				tableEmpty.addCell(ig);
				tableEmpty.addCell(d1);
				document.add(tableEmpty);
			}
			int sNo=0,qty=0;
			double mrp = 0.0,total=0.0,discAmnt=0.00,grandTotal = 0.0,grandSgstFinal=0.0,grandCgstFinal=0.0,grandIgstFinal=0.0;
			Date expDate = null;
			String matDesc = "",batchNo = "";
			if(pharmacyReturnList!=null && pharmacyReturnList.size()>0){
				for (RetServiceDrugsItemTbl pharmacy : pharmacyReturnList) {
					if(pharmacy.getReturnedQuantity()!=null && pharmacy.getReturnedQuantity()>0){ 
						sNo = sNo+1;
						PdfPCell  e10 = new PdfPCell(new Paragraph(""+sNo ,FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK)));
						matDesc = "";
						if(pharmacy.getMsMatServiceHeaderSpTbl()!=null){
							matDesc = pharmacy.getMsMatServiceHeaderSpTbl().getMaterialDesc();
						}
						PdfPCell  e11 = new PdfPCell(new Paragraph(matDesc ,FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK)));
						//SCH
						PdfPCell  e12 = new PdfPCell(new Paragraph("" ,FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK)));
						batchNo = "";
						if(pharmacy.getBatchNo()!=null){
							batchNo =  pharmacy.getBatchNo();
						}
						PdfPCell  e13 = new PdfPCell(new Paragraph(batchNo ,FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK)));
						if(pharmacy.getExpDate()!=null){
							expDate =  pharmacy.getExpDate();
						}
						PdfPCell  e14 = new PdfPCell(new Paragraph(sdf.format(expDate) ,FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK)));
						qty = 0;
						mrp = 0;
						if(pharmacy.getReturnedQuantity()!=null){ 						
						   qty = pharmacy.getReturnedQuantity(); 	
						}
						PdfPCell  e15 = new PdfPCell(new Paragraph(""+qty ,FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK)));
						if(pharmacy.getUnitPrice()!=null){
							mrp	= pharmacy.getUnitPrice();
						}
						PdfPCell  e16 = new PdfPCell(new Paragraph(""+df.format(mrp) ,FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK)));
						
						total 		= 	qty*mrp;
						grandTotal	=	grandTotal + total;
						//cgst per
						Double cgstPer=0.0,sgstPer=0.0,igstPer=0.0; 
						if(pharmacy.getCgstTaxId()!=null){
							cgstPer = pharmacy.getCgstTaxId().getTaxRate();
						}
						//sgstPer
						if(pharmacy.getSgstTaxId()!=null){
							sgstPer = pharmacy.getSgstTaxId().getTaxRate();
						}
						//igstPEr
						if(pharmacy.getIgstTaxId()!=null){
							igstPer = pharmacy.getIgstTaxId().getTaxRate();
						}
						//cgst amt
						Double cgstAmt=0.0,sgstAmt=0.0,igstAmt=0.0;
						if(pharmacy.getCgstItemAmt()!=null){
							cgstAmt = pharmacy.getCgstItemAmt();
						}
						//sgst amt
						if(pharmacy.getSgstItemAmt()!=null){
							sgstAmt = pharmacy.getSgstItemAmt();
						}
						//igst amt
						if(pharmacy.getIgstItemAmt()!=null){
							igstAmt = pharmacy.getIgstItemAmt();
						}
						String hsnCode="";
						if(pharmacy.getMsMatServiceHeaderSpTbl()!=null && pharmacy.getMsMatServiceHeaderSpTbl().getHsnCode()!=null && !pharmacy.getMsMatServiceHeaderSpTbl().getHsnCode().equals("")){
							hsnCode = pharmacy.getMsMatServiceHeaderSpTbl().getHsnCode();
						}
						grandSgstFinal = grandSgstFinal+sgstAmt;
						grandCgstFinal = grandCgstFinal+cgstAmt;
						grandIgstFinal = grandIgstFinal+igstAmt;
						PdfPCell e17 =null;
						PdfPCell f18 =null;
						PdfPCell f19 =null;
						PdfPCell f20 =null;
						PdfPCell f21 =null;
						PdfPCell f22 =null;
						PdfPCell f23 =null;
						if(gstFlag.equals("1")){
						  e17 = new PdfPCell(new Paragraph(""+cgstPer ,FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK)));
						  f18 = new PdfPCell(new Paragraph(""+sgstPer ,FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK)));
						  f19 = new PdfPCell(new Paragraph(""+igstPer ,FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK)));
						  f20 = new PdfPCell(new Paragraph(""+cgstAmt ,FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK)));
						  f21 = new PdfPCell(new Paragraph(""+sgstAmt,FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK)));
						  f22 = new PdfPCell(new Paragraph(""+igstAmt ,FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK)));
						  f23 = new PdfPCell(new Paragraph(""+hsnCode ,FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK)));
						
						}//tot
						PdfPCell  f24 = new PdfPCell(new Paragraph(""+df.format(total) ,FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK)));
						
						if(pharmacy.getReturnedQuantity()!=null){
							if(pharmacy.getDiscountAmount()!=null){
								discAmnt	=	discAmnt + pharmacy.getDiscountAmount();
							}
						}
						e10.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						e11.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						e12.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						e13.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						e14.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						e15.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						e16.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						if(gstFlag.equals("1")){
						e17.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						f18.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						f19.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						f20.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						f21.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						f22.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						f23.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						}
						f24.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						table1.addCell(e10);
						table1.addCell(e11);
						if(gstFlag.equals("1")){
						table1.addCell(f23);
						}
						table1.addCell(e12);
						table1.addCell(e13);
						table1.addCell(e14);
						table1.addCell(e15);
						table1.addCell(e16);
						if(gstFlag.equals("1")){
						table1.addCell(e17);
						table1.addCell(f20);
						table1.addCell(f18);
						table1.addCell(f21);
						table1.addCell(f19);
						table1.addCell(f22);
						}
						
						table1.addCell(f24);
					}
				}
			}
			document.add(table1);
			
			float[] widths2 = {0.55f,0.30f,0.15f};
			PdfPTable table2 = new PdfPTable(widths2);        
			table2.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table2.setWidthPercentage(100);
			PdfPTable table22 = new PdfPTable(widths2);        
			table22.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table22.setWidthPercentage(100);
			if(gstFlag.equals("1")){
				//subtotal
				PdfPCell  m11  =new PdfPCell(new Paragraph("",FontFactory.getFont("Calibri",12,Font.BOLD,Color.BLACK)));
				PdfPCell  m21  =new PdfPCell(new Paragraph("Sub Total",FontFactory.getFont("Calibri",12,Font.BOLD,Color.BLACK)));
				PdfPCell  m31  =new PdfPCell(new Paragraph(""+df.format(grandTotal),FontFactory.getFont("Calibri",12,Font.BOLD,Color.BLACK)));
				m31.disableBorderSide(Rectangle.BOX);
				m21.disableBorderSide(Rectangle.BOX);
				m11.disableBorderSide(Rectangle.BOX);
				
				m31.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				m21.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				m11.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				
				table22.addCell(m11);
				table22.addCell(m21);
				table22.addCell(m31);
				
				//Discount
				PdfPCell  m111  =new PdfPCell(new Paragraph("",FontFactory.getFont("Calibri",12,Font.BOLD,Color.BLACK)));
				PdfPCell  m211  =new PdfPCell(new Paragraph("Discount",FontFactory.getFont("Calibri",12,Font.BOLD,Color.BLACK)));
				PdfPCell  m311  =new PdfPCell(new Paragraph(""+df.format(discAmnt),FontFactory.getFont("Calibri",12,Font.BOLD,Color.BLACK)));
				m311.disableBorderSide(Rectangle.BOX);
				m211.disableBorderSide(Rectangle.BOX);
				m111.disableBorderSide(Rectangle.BOX);
				
				m311.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				m211.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				m111.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				
				table22.addCell(m111);
				table22.addCell(m211);
				table22.addCell(m311);
				
				//Total Bill Value
				PdfPCell  m1111  =new PdfPCell(new Paragraph("",FontFactory.getFont("Calibri",12,Font.BOLD,Color.BLACK)));
				PdfPCell  m2111  =new PdfPCell(new Paragraph("Tot Bill Value",FontFactory.getFont("Calibri",12,Font.BOLD,Color.BLACK)));
				PdfPCell  m3111  =new PdfPCell(new Paragraph(""+df.format(Math.round(grandTotal-discAmnt)),FontFactory.getFont("Calibri",12,Font.BOLD,Color.BLACK)));
				m3111.disableBorderSide(Rectangle.BOX);
				m2111.disableBorderSide(Rectangle.BOX);
				m1111.disableBorderSide(Rectangle.BOX);
				
				m3111.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				m2111.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				m1111.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				
				table22.addCell(m1111);
				table22.addCell(m2111);
				table22.addCell(m3111);
				
				document.add(table22);
				document.add(new Paragraph("_________________________________________________________________________"));
				document.add(new Paragraph("\n"));
			PdfPCell  f1  = new PdfPCell(new Paragraph("",FontFactory.getFont("Calibri",12,Font.NORMAL,Color.BLACK)));
			PdfPCell  f2  = new PdfPCell(new Paragraph("Net Amount",FontFactory.getFont("Calibri",12,Font.BOLD,Color.BLACK)));
			PdfPCell  f3  = new PdfPCell(new Paragraph(""+df.format(grandTotal-grandCgstFinal-grandSgstFinal-grandIgstFinal-discAmnt),FontFactory.getFont("Calibri",12,Font.BOLD,Color.BLACK)));
			f3.disableBorderSide(Rectangle.BOX);
			f2.disableBorderSide(Rectangle.BOX);
			f1.disableBorderSide(Rectangle.BOX);
			f1.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			f2.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			f3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			table2.addCell(f1);
			table2.addCell(f2);
			table2.addCell(f3);
			}else{
				PdfPCell  f1  = new PdfPCell(new Paragraph("",FontFactory.getFont("Calibri",12,Font.NORMAL,Color.BLACK)));
				PdfPCell  f2  = new PdfPCell(new Paragraph("Net Amount",FontFactory.getFont("Calibri",12,Font.BOLD,Color.BLACK)));
				PdfPCell  f3  = new PdfPCell(new Paragraph(""+df.format(grandTotal),FontFactory.getFont("Calibri",12,Font.BOLD,Color.BLACK)));
				f3.disableBorderSide(Rectangle.BOX);
				f2.disableBorderSide(Rectangle.BOX);
				f1.disableBorderSide(Rectangle.BOX);
				f1.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				f2.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				f3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				table2.addCell(f1);
				table2.addCell(f2);
				table2.addCell(f3);
			}
			if(gstFlag.equals("1")){
				//Cgsttot
				PdfPCell  f100  = new PdfPCell(new Paragraph("",FontFactory.getFont("Calibri",12,Font.NORMAL,Color.BLACK)));
				PdfPCell  f20  = new PdfPCell(new Paragraph("CGST Amount",FontFactory.getFont("Calibri",12,Font.BOLD,Color.BLACK)));
				PdfPCell  f30  = new PdfPCell(new Paragraph(""+df.format(grandCgstFinal),FontFactory.getFont("Calibri",12,Font.BOLD,Color.BLACK)));
				f30.disableBorderSide(Rectangle.BOX);
				f20.disableBorderSide(Rectangle.BOX);
				f100.disableBorderSide(Rectangle.BOX);
				f100.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				f20.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				f30.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				table2.addCell(f100);
				table2.addCell(f20);
				table2.addCell(f30);
				//Sgsttot
				PdfPCell  f110  = new PdfPCell(new Paragraph("",FontFactory.getFont("Calibri",12,Font.NORMAL,Color.BLACK)));
				PdfPCell  f21  = new PdfPCell(new Paragraph("SGST Amount",FontFactory.getFont("Calibri",12,Font.BOLD,Color.BLACK)));
				PdfPCell  f31  = new PdfPCell(new Paragraph(""+df.format(grandSgstFinal),FontFactory.getFont("Calibri",12,Font.BOLD,Color.BLACK)));
				f31.disableBorderSide(Rectangle.BOX);
				f21.disableBorderSide(Rectangle.BOX);
				f110.disableBorderSide(Rectangle.BOX);
				f110.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				f21.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				f31.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				table2.addCell(f110);
				table2.addCell(f21);
				table2.addCell(f31);
				//igsttot
				PdfPCell  f120  = new PdfPCell(new Paragraph("",FontFactory.getFont("Calibri",12,Font.NORMAL,Color.BLACK)));
				PdfPCell  f22 = new PdfPCell(new Paragraph("IGST Amount",FontFactory.getFont("Calibri",12,Font.BOLD,Color.BLACK)));
				PdfPCell  f32  = new PdfPCell(new Paragraph(""+df.format(grandIgstFinal),FontFactory.getFont("Calibri",12,Font.BOLD,Color.BLACK)));
				f32.disableBorderSide(Rectangle.BOX);
				f22.disableBorderSide(Rectangle.BOX);
				f120.disableBorderSide(Rectangle.BOX);
				f120.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				f22.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				f32.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				table2.addCell(f120);
				table2.addCell(f22);
				table2.addCell(f32);
				
				}
			
			PdfPCell  h1  = new PdfPCell(new Paragraph("",FontFactory.getFont("Calibri",12,Font.NORMAL,Color.BLACK)));
			PdfPCell  h2  = new PdfPCell(new Paragraph("Totalt Amount",FontFactory.getFont("Calibri",12,Font.BOLD,Color.BLACK)));
			PdfPCell  h3  = new PdfPCell(new Paragraph(""+df.format(Math.round(grandTotal-discAmnt)),FontFactory.getFont("Calibri",12,Font.BOLD,Color.BLACK)));
			h3.disableBorderSide(Rectangle.BOX);
			h2.disableBorderSide(Rectangle.BOX);
			h1.disableBorderSide(Rectangle.BOX);
			h1.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			h2.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			h3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			table2.addCell(h1);
			table2.addCell(h2);
			table2.addCell(h3);
			document.add(table2);
			
			document.add(new Paragraph("\n"));
			Paragraph i1 =new  Paragraph("Received with Thanks From "+patientName+" an amount of Rs "+df.format(Math.round(grandTotal-discAmnt))+" /-",FontFactory.getFont("Calibri",12,Font.NORMAL,Color.BLACK));
			//document.add(i1);
			
			float[] widths3 = {100};
			PdfPTable table3 = new PdfPTable(widths3);
			table3.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table3.setWidthPercentage(100);
			
			PdfPCell j3 = new PdfPCell(new  Paragraph(""+EmpCode,FontFactory.getFont("Calibri",12,Font.NORMAL,Color.BLACK)));
			j3.disableBorderSide(Rectangle.BOX);
			j3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			table3.addCell(j3);
			document.add(table3);
			
			document.add(new Paragraph("\n"));
			
			Paragraph para1 =new  Paragraph("Price inclusive of Surcharge & Taxes. Goods once sold will not be taken back.",FontFactory.getFont("Calibri",10,Font.NORMAL,Color.BLACK));
			para1.setAlignment(Paragraph.ALIGN_LEFT);
			document.add(para1);
			Paragraph para2 =new  Paragraph("Please consult with Physician before use.",FontFactory.getFont("Calibri",10,Font.NORMAL,Color.BLACK));
			para2.setAlignment(Paragraph.ALIGN_LEFT);
			document.add(para2);
			document.add(new Paragraph("\n"));
			Paragraph para3 =new  Paragraph("Thank you for choosing "+util.getHospitals()+".",FontFactory.getFont("Calibri",10,Font.NORMAL,Color.BLACK));
			para3.setAlignment(Paragraph.ALIGN_CENTER);
			document.add(para3);
			
			document.close();
		}catch(Exception e){
			session.getTransaction().rollback();
			util.printStackTraceMessage(e);
			log.equals(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return receiptId;
	}
	//end by rajababu for pharmacy bill return
	//Added byb Venkat.k for Pharmacy Retail Print
	public String printForPharmacyRetailReturned(String receiptId, String genBy,String path){
		Session session  = HibernateUtil.getSessionFactory().openSession();
		ArrayList<PharmacyStockIssueItemTbl> pharmacyReturnList = null;
		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
		SimpleDateFormat sdf1 = new SimpleDateFormat("dd/MM/yyyy HH:mm");
		DecimalFormat df = new DecimalFormat("#0.00");
		try{
			long serverTime 					    =	System.currentTimeMillis(); 
			java.util.Date resultdate 			    =	new java.util.Date(serverTime);
			String patientId = "",patientName = "",prescribedBy = "";
			String gender="";
			String age="";
			String AgeOrGender="Age/Gender :";
			Date age2=null;
			session.beginTransaction();
			try{
			pharmacyReturnList = (ArrayList<PharmacyStockIssueItemTbl>) session.createQuery("from PharmacyStockIssueItemTbl p where p.pharStockIssueHeaderTbl.paymentDetailsTbl.receiptId='"+receiptId+"' and p.confirmQuantity >= p.returnQuantity").list();
			if(pharmacyReturnList!=null && pharmacyReturnList.size()>0){
				for (int i = 0; i < pharmacyReturnList.size(); i++) {
					PharmacyStockIssueItemTbl pharmacy = pharmacyReturnList.get(i);
					if(pharmacy.getPharStockIssueHeaderTbl()!=null && pharmacy.getPharStockIssueHeaderTbl().getPatientDetailsTbl()!=null){
						patientId = pharmacy.getPharStockIssueHeaderTbl().getPatientDetailsTbl().getPatientId();
						patientName = util.getPatientFullName(pharmacy.getPharStockIssueHeaderTbl().getPatientDetailsTbl());
					}
					if(pharmacy.getPharStockIssueHeaderTbl()!=null){
						if( pharmacy.getPatientPrescribeDrugsTbl()!=null && pharmacy.getPatientPrescribeDrugsTbl().getEmpDetailsTblOnBehalfOrderBy()!=null){
							prescribedBy=	util.getDoctorFullName(pharmacy.getPatientPrescribeDrugsTbl().getEmpDetailsTblOnBehalfOrderBy());
						}
					}
					if(pharmacy.getPharStockIssueHeaderTbl()!=null && pharmacy.getPharStockIssueHeaderTbl().getPatientDetailsTbl().getDob()!=null){
						age2 = pharmacy.getPharStockIssueHeaderTbl().getPatientDetailsTbl().getDob();
						
						age=new SimpleDateFormat(util.getDateFormat()).format(age2);
						age=util.convertDatetoAge(age);
					}
					if(pharmacy.getPharStockIssueHeaderTbl()!=null && pharmacy.getPharStockIssueHeaderTbl().getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()!=null){
						gender = pharmacy.getPharStockIssueHeaderTbl().getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc();
					}
					break;
				}
			}
			session.getTransaction().commit();
			}
			catch(Exception e){
				session.getTransaction().rollback();
				util.printStackTraceMessage(e);
				log.equals(e);
			}
			gender=UtilityDAO.getInstance().getGenderOPPharmacy(patientId);
			age=UtilityDAO.getInstance().getDOBOPPharmacy(patientId);
			
			if(age.equals(""))
			{
				AgeOrGender=AgeOrGender+""+gender;
			}else{
			AgeOrGender=AgeOrGender+""+age+"/"+gender;
			}
			//pdf code
			com.lowagie.text.Document document 		=	 new com.lowagie.text.Document(PageSize.A4, 50, 50, 30, 30);
			String str 				=	 path;
			str 					=	 str+"/Prints/PharmacyReturnedBill"+receiptId+".pdf";
			PdfWriter.getInstance(document,new FileOutputStream(str));
			document.open();
			
			// logo and address by Rahiman 
			 float[] widthsH={1f};
       	        PdfPTable tableH = new PdfPTable(widthsH);
       	        tableH.getDefaultCell().setBorder(Rectangle.BOX);
       	        tableH.setWidthPercentage(105);
       	    	Image qrimgH;
       			qrimgH = Image.getInstance(path+"/images/Print_logos/logoAndAddress.png");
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
			
			Paragraph pa13 = new Paragraph(util.getPhoneNo(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			pa12.setAlignment(Element.ALIGN_CENTER);
			
			PdfPCell n1M1 	= 	new PdfPCell();
			n1M1.setBorder(PdfPCell.NO_BORDER);
			n1M1.addElement(pa);	
			n1M1.addElement(pa11);	
			n1M1.addElement(pa12);
			n1M1.addElement(pa13);
			//tableH.addCell(n1M1);
			PdfPCell n11HHImg1 = new PdfPCell();
	    	n11HHImg1.setBorder(PdfPCell.NO_BORDER);
			tableH.addCell(n11HHImg1);
		    document.add(tableH);
		    
			String reportName	=	"PHARMACY RETURN BILL";
			Paragraph pForm3			=	new Paragraph(reportName ,FontFactory.getFont("Calibri",10,Font.BOLD,Color.BLACK));
			pForm3.setAlignment(Paragraph.ALIGN_CENTER);
			document.add(pForm3);
			document.add(new Paragraph("\n"));
			
			float[] widths={0.50f,0.50f};
			PdfPTable table = new PdfPTable(widths);
			table.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table.setWidthPercentage(100);
			
			PdfPCell a1 =	new PdfPCell(new Paragraph("Patient ID               :  "+patientId ,FontFactory.getFont("Calibri",12,Font.NORMAL,Color.BLACK)));
			PdfPCell a2 =	new PdfPCell(new Paragraph("Bill No        :  "+receiptId ,FontFactory.getFont("Calibri",12,Font.NORMAL,Color.BLACK)));
			table.addCell(a1);
			table.addCell(a2);
			
			PdfPCell b1 =	new PdfPCell(new Paragraph("Patient Name  :  "+patientName ,FontFactory.getFont("Calibri",12,Font.NORMAL,Color.BLACK)));
			PdfPCell b2 =	new PdfPCell(new Paragraph("Date           :  "+sdf1.format(resultdate) ,FontFactory.getFont("Calibri",12,Font.NORMAL,Color.BLACK)));
			table.addCell(b1);
			table.addCell(b2);
			
			PdfPCell c1 =	new PdfPCell(new Paragraph("Doctor Name   :  "+prescribedBy ,FontFactory.getFont("Calibri",12,Font.NORMAL,Color.BLACK)));
			PdfPCell c2 =	new PdfPCell(new Paragraph(AgeOrGender,FontFactory.getFont("Calibri",12,Font.NORMAL,Color.BLACK)));
			table.addCell(c1);
			table.addCell(c2);
			
			document.add(table);
			document.add(new Paragraph("\n"));
			
			float[] widths1={0.10f,0.45f,0.10f,0.25f,0.25f,0.08f,0.20f,0.25f};
			PdfPTable table1 = new PdfPTable(widths1);
			table1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table1.setWidthPercentage(100);
			PdfPCell  e0 = new PdfPCell(new Paragraph("S.No" ,FontFactory.getFont("Calibri",10,Font.BOLD,Color.BLACK)));
			PdfPCell  e1 = new PdfPCell(new Paragraph("DESCRIPTION" ,FontFactory.getFont("Calibri",10,Font.BOLD,Color.BLACK)));
			PdfPCell  e2 = new PdfPCell(new Paragraph("SCH" ,FontFactory.getFont("Calibri",10,Font.BOLD,Color.BLACK)));
			PdfPCell  e3 = new PdfPCell(new Paragraph("Batch No" ,FontFactory.getFont("Calibri",10,Font.BOLD,Color.BLACK)));
			PdfPCell  e4 = new PdfPCell(new Paragraph("Exp. Date" ,FontFactory.getFont("Calibri",10,Font.BOLD,Color.BLACK)));
			PdfPCell  e5 = new PdfPCell(new Paragraph("Qty" ,FontFactory.getFont("Calibri",10,Font.BOLD,Color.BLACK)));
			PdfPCell  e6 = new PdfPCell(new Paragraph("Unit Price" ,FontFactory.getFont("Calibri",10,Font.BOLD,Color.BLACK)));
			PdfPCell  e7 = new PdfPCell(new Paragraph("Total" ,FontFactory.getFont("Calibri",10,Font.BOLD,Color.BLACK)));
			e0.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e1.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e2.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e3.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e4.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e5.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e6.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e7.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			table1.addCell(e0);
			table1.addCell(e1);
			table1.addCell(e2);
			table1.addCell(e3);
			table1.addCell(e4);
			table1.addCell(e5);
			table1.addCell(e6);
			table1.addCell(e7);
			int sNo=0,qty=0;
			double mrp = 0.0,total=0.0,discAmnt=0.00,grandTotal = 0.0;
			Date expDate = null;
			String matDesc = "",batchNo = "";
			if(pharmacyReturnList!=null && pharmacyReturnList.size()>0){
				for (PharmacyStockIssueItemTbl pharmacy : pharmacyReturnList) {
					sNo = sNo+1;
					PdfPCell  e10 = new PdfPCell(new Paragraph(""+sNo ,FontFactory.getFont("Calibri",10,Font.NORMAL,Color.BLACK)));
					matDesc = "";
					if(pharmacy.getMsMatServiceHeaderSpTbl()!=null){
						matDesc = pharmacy.getMsMatServiceHeaderSpTbl().getMaterialDesc();
					}
					PdfPCell  e11 = new PdfPCell(new Paragraph(matDesc ,FontFactory.getFont("Calibri",10,Font.NORMAL,Color.BLACK)));
					//SCH
					PdfPCell  e12 = new PdfPCell(new Paragraph("" ,FontFactory.getFont("Calibri",10,Font.NORMAL,Color.BLACK)));
					batchNo = "";
					if(pharmacy.getBatchNo()!=null){
						batchNo =  pharmacy.getBatchNo();
					}
					PdfPCell  e13 = new PdfPCell(new Paragraph(batchNo ,FontFactory.getFont("Calibri",10,Font.NORMAL,Color.BLACK)));
					if(pharmacy.getExpDate()!=null){
						expDate =  pharmacy.getExpDate();
					}
					PdfPCell  e14 = new PdfPCell(new Paragraph(sdf.format(expDate) ,FontFactory.getFont("Calibri",10,Font.NORMAL,Color.BLACK)));
					qty = 0;
					mrp = 0;
					if(pharmacy.getReturnQuantity()!=null){ 						
					   qty = pharmacy.getReturnQuantity(); 	
					}
					PdfPCell  e15 = new PdfPCell(new Paragraph(""+qty ,FontFactory.getFont("Calibri",10,Font.NORMAL,Color.BLACK)));
					if(pharmacy.getMrp()!=null){
						mrp	= pharmacy.getMrp();
					}
					PdfPCell  e16 = new PdfPCell(new Paragraph(""+mrp ,FontFactory.getFont("Calibri",10,Font.NORMAL,Color.BLACK)));
					
					total 		= 	qty*mrp;
					grandTotal	=	grandTotal + total;
					PdfPCell  e17 = new PdfPCell(new Paragraph(""+df.format(total) ,FontFactory.getFont("Calibri",10,Font.NORMAL,Color.BLACK)));
					if(pharmacy.getReturnQuantity()!=null){
						if(pharmacy.getDiscPer()!=null){
							discAmnt	=	discAmnt + (Math.round(total*(pharmacy.getDiscPer()/100) * 100.0)/100.0);
						}
					}else{
						if(pharmacy.getDiscAmt()!=null){
							discAmnt	=	discAmnt + pharmacy.getDiscAmt();
						}
					}
					e10.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					e11.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					e12.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					e13.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					e14.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					e15.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					e16.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					e17.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					table1.addCell(e10);
					table1.addCell(e11);
					table1.addCell(e12);
					table1.addCell(e13);
					table1.addCell(e14);
					table1.addCell(e15);
					table1.addCell(e16);
					table1.addCell(e17);
				}
			}
			document.add(table1);
			
			float[] widths2 = {0.55f,0.30f,0.15f};
			PdfPTable table2 = new PdfPTable(widths2);        
			table2.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table2.setWidthPercentage(100);
			
			PdfPCell  f1  = new PdfPCell(new Paragraph("",FontFactory.getFont("Calibri",12,Font.NORMAL,Color.BLACK)));
			PdfPCell  f2  = new PdfPCell(new Paragraph("Total Amount",FontFactory.getFont("Calibri",12,Font.BOLD,Color.BLACK)));
			PdfPCell  f3  = new PdfPCell(new Paragraph(""+df.format(grandTotal),FontFactory.getFont("Calibri",12,Font.BOLD,Color.BLACK)));
			f3.disableBorderSide(Rectangle.BOX);
			f2.disableBorderSide(Rectangle.BOX);
			f1.disableBorderSide(Rectangle.BOX);
			table2.addCell(f1);
			table2.addCell(f2);
			table2.addCell(f3);
			
	
			PdfPCell  g1  = new PdfPCell(new Paragraph("",FontFactory.getFont("Calibri",12,Font.NORMAL,Color.BLACK)));
			PdfPCell  g2  = new PdfPCell(new Paragraph("Discount",FontFactory.getFont("Calibri",12,Font.BOLD,Color.BLACK)));
			PdfPCell  g3  = new PdfPCell(new Paragraph(""+df.format(Math.round(grandTotal-discAmnt)),FontFactory.getFont("Calibri",12,Font.BOLD,Color.BLACK)));
			g3.disableBorderSide(Rectangle.BOX);
			g2.disableBorderSide(Rectangle.BOX);
			g1.disableBorderSide(Rectangle.BOX);
			table2.addCell(g1);
			table2.addCell(g2);
			table2.addCell(g3);
			document.add(table2);
			
			PdfPCell  h1  = new PdfPCell(new Paragraph("",FontFactory.getFont("Calibri",12,Font.NORMAL,Color.BLACK)));
			PdfPCell  h2  = new PdfPCell(new Paragraph("Net Amount",FontFactory.getFont("Calibri",12,Font.BOLD,Color.BLACK)));
			PdfPCell  h3  = new PdfPCell(new Paragraph(""+df.format(Math.round(grandTotal-discAmnt)),FontFactory.getFont("Calibri",12,Font.BOLD,Color.BLACK)));
			h3.disableBorderSide(Rectangle.BOX);
			h2.disableBorderSide(Rectangle.BOX);
			h1.disableBorderSide(Rectangle.BOX);
			table2.addCell(h1);
			table2.addCell(h2);
			table2.addCell(h3);
			document.add(table2);
			
			document.add(new Paragraph("\n"));
			Paragraph i1 =new  Paragraph("Received with Thanks From "+patientName+" an amount of Rs "+df.format(Math.round(grandTotal-discAmnt))+" /-",FontFactory.getFont("Calibri",12,Font.NORMAL,Color.BLACK));
			document.add(i1);
			
			float[] widths3 = {100};
			PdfPTable table3 = new PdfPTable(widths3);
			table3.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table3.setWidthPercentage(100);
			PdfPCell j3 = new PdfPCell(new  Paragraph(""+genBy,FontFactory.getFont("Calibri",12,Font.NORMAL,Color.BLACK)));
			j3.disableBorderSide(Rectangle.BOX);
			j3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			table3.addCell(j3);
			document.add(table3);
			
			document.add(new Paragraph("\n"));
			
			Paragraph para1 =new  Paragraph("Price inclusive of Surcharge & Taxes. Goods once sold will not be taken back.",FontFactory.getFont("Calibri",10,Font.NORMAL,Color.BLACK));
			para1.setAlignment(Paragraph.ALIGN_LEFT);
			document.add(para1);
			Paragraph para2 =new  Paragraph("Please consult with Physician before use.",FontFactory.getFont("Calibri",10,Font.NORMAL,Color.BLACK));
			para2.setAlignment(Paragraph.ALIGN_LEFT);
			document.add(para2);
			document.add(new Paragraph("\n"));
			//Paragraph para3 =new  Paragraph("Thank you for choosing Continental Hospitals.",FontFactory.getFont("Calibri",10,Font.NORMAL,Color.BLACK));
			Paragraph para3 =new  Paragraph("Thank you for choosing "+util.getHospitals()+".",FontFactory.getFont("Calibri",10,Font.NORMAL,Color.BLACK));
			para3.setAlignment(Paragraph.ALIGN_CENTER);
			document.add(para3);
			
			document.close();
		}catch(Exception e){
			session.getTransaction().rollback();
			util.printStackTraceMessage(e);
			log.equals(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return receiptId;
	}
	public ArrayList<MultiModePaymentDetailsTbl> getPaymentModeObject(String receiptId) {
		ArrayList<MultiModePaymentDetailsTbl> list		=	new ArrayList();
		Session session 	=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			String sql 						=	"from MultiModePaymentDetailsTbl m where m.paymentDetailsTbl.receiptId='"+receiptId+"'";
			list							=	(ArrayList<MultiModePaymentDetailsTbl>)session.createQuery(sql).list();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally{
			 if(session.isOpen()){session.close();}
		}
		return list;
	}
	//added by varshini  
	public String printBillForIPD(String stockIssueId, String genBy,String episodeId,String path,HttpServletRequest request){
		Session session  = HibernateUtil.getSessionFactory().openSession();
		ArrayList<PharmacyStockIssueItemTbl> pharmacyStockIssueList = null;
		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
		SimpleDateFormat sdf1 = new SimpleDateFormat("dd-MM-yyyy");
		SimpleDateFormat sdf2 = new SimpleDateFormat("dd/MM/yyyy HH:mm");
		try{
			String patientId 		=  "";
			String patientName		=	"";	
			Date date 				= 	null;
			String gender			=	"";
			String doctor			=	"";
			String prescNo			=	"";
			String indentdate		=	"";
			String ward    			= 	"";//splittedbed[0];
			String roomno 			= 	"";//splittedbed[1];
			String bedName 			= 	"";//splittedbed[2];
			String catgry			=	"";
			int deptId2					= 0;
			byte[] barcode1;
	        String barCodeConvert =null;		
			session.beginTransaction();
			pharmacyStockIssueList = (ArrayList<PharmacyStockIssueItemTbl>) session.createQuery("from PharmacyStockIssueItemTbl p where p.pharStockIssueHeaderTbl.stockIssueId='"+stockIssueId+"'").list();
			session.getTransaction().commit();
			if(pharmacyStockIssueList!=null && pharmacyStockIssueList.size()>0){
				for (int i = 0; i < pharmacyStockIssueList.size(); i++) {
					PharmacyStockIssueItemTbl pharmacy = pharmacyStockIssueList.get(i);
					if(pharmacy.getPharStockIssueHeaderTbl()!=null && pharmacy.getPharStockIssueHeaderTbl().getPatientDetailsTbl()!=null){
						patientId = pharmacy.getPharStockIssueHeaderTbl().getPatientDetailsTbl().getPatientId();
						patientName = util.getPatientFullName(pharmacy.getPharStockIssueHeaderTbl().getPatientDetailsTbl());
					}
					if(pharmacy.getPharStockIssueHeaderTbl()!=null){
						date = pharmacy.getPharStockIssueHeaderTbl().getGeneratedTime();
					}
					if(pharmacy.getPharStockIssueHeaderTbl()!=null && pharmacy.getPharStockIssueHeaderTbl().getPatientDetailsTbl().getDob()!=null){
						String[] splited = util.convertDatetoAge(sdf1.format(pharmacy.getPharStockIssueHeaderTbl().getPatientDetailsTbl().getDob())).split("\\s+");//Split the string by Spaces
						if(splited.length>=2){
						}
					}
					if(pharmacy.getPharStockIssueHeaderTbl()!=null && pharmacy.getPharStockIssueHeaderTbl().getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()!=null){
						gender = pharmacy.getPharStockIssueHeaderTbl().getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc();
						if(gender.equals("Male")){
						}else if(gender.equals("Female")){
						}
					}
				   if(pharmacy.getEpisodeServiceRenderedTbl()!= null && pharmacy.getEpisodeServiceRenderedTbl().getEpisodeDetailsTbl()!=null ){
					     if(pharmacy.getEpisodeServiceRenderedTbl().getEpisodeDetailsTbl().getEmpDetailsTbl()!=null){
					    	 doctor=util.getDoctorFullName(pharmacy.getEpisodeServiceRenderedTbl().getEpisodeDetailsTbl().getEmpDetailsTbl());
					     }
				    }
				   if(pharmacy.getPharStockIssueHeaderTbl()!=null && pharmacy.getPharStockIssueHeaderTbl().getStockIssueId()!=null){
					   prescNo = pharmacy.getPharStockIssueHeaderTbl().getStockIssueId();
				   }
				   if(pharmacy.getEpisodeServiceRenderedTbl()!=null && pharmacy.getEpisodeServiceRenderedTbl().getGeneratedTime()!=null){
					   indentdate = sdf2.format(pharmacy.getEpisodeServiceRenderedTbl().getGeneratedTime());
				   }
				   
				   
					break;
				}
			}
			
			EpisodePayerPlanTbl category    =  util.getActivePayerPlanForPatient(patientId, episodeId);
		    catgry      					=  category.getMsCustomerSpTbl().getName1();
			
			String bedDetails  				=  util.getThreeColumnsFromTblWithTwoConditions("masterBedTbl.nursingCategoryTbl.masterFloorTbl.floorDesc", "masterRateTypeTbl.rateTypeDesc", "masterBedTbl.bedName", "BookBedTbl","episodeDetailsTbl.episodeId",episodeId, "","");
			String splittedbed[] 			=  bedDetails.split(",");
		
			if(splittedbed[0]!=null && !splittedbed[0].equals("")){
				ward 	= splittedbed[0];
			}
			if(splittedbed[1]!=null && !splittedbed[1].equals("")){
				roomno 	= splittedbed[1];
			}
			if(splittedbed[2]!=null && !splittedbed[2].equals("")){
				bedName = splittedbed[2];
			} 
			
			//pdf code
			com.lowagie.text.Document document 		=	 new com.lowagie.text.Document(PageSize.A4, 50, 50, 30, 30);
			String str 				=	 path;
			str 					=	 str+"/Prints/PharmacyIssueBillsForIpd"+stockIssueId+".pdf";
			PdfWriter.getInstance(document,new FileOutputStream(str));
			document.open();
			EpisodeDetailsTbl episodeDetailsTbl =(EpisodeDetailsTbl)util.getObjectWithTwoConditions("EpisodeDetailsTbl", "episodeId", episodeId, "patientDetailsTbl.patientId", patientId);
			if(episodeDetailsTbl!=null){
				deptId2=episodeDetailsTbl.getMasterDepartmentTbl().getDeptId();
			}  
			//Added for barcode by srikar
			 //barcode start here 
           float[] widthBar={1f};
                   PdfPTable tableBar = new PdfPTable(widthBar);
                   tableBar.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
                   tableBar.setWidthPercentage(100);
                   if(episodeDetailsTbl.getPatientDetailsTbl().getBarcode()!=null && !episodeDetailsTbl.getPatientDetailsTbl().getBarcode().equals("")){			
       				 barcode1=Base64.encodeBase64(episodeDetailsTbl.getPatientDetailsTbl().getBarcode());
                        barCodeConvert = new String(barcode1); 
       			
                    byte[] imgCodeDecode = Base64.decodeBase64(barCodeConvert.getBytes()); 
                   Image barCodeImage =Image.getInstance(imgCodeDecode);
                   barCodeImage.scaleToFit(150, 100);
                   PdfPCell  tableBar1  =new PdfPCell(barCodeImage);
                   tableBar1.setFixedHeight(25);
   				tableBar1.setPaddingTop(2);
   				tableBar1.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
   				tableBar1.disableBorderSide(Rectangle.BOX);
   				tableBar.addCell(tableBar1);
                   PdfPCell  tableBar2  =new PdfPCell(new Paragraph(patientId,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
                  tableBar2.disableBorderSide(Rectangle.BOX);
   				tableBar2.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
   				tableBar2.setPaddingTop(0);
   				tableBar2.setPaddingRight(60);
   				tableBar.addCell(tableBar2);
   				 }
               //barcode end here
			// logo and address by Rahiman 
			 float[] widthsH={1f};
       	        PdfPTable tableH = new PdfPTable(widthsH);
       	        tableH.getDefaultCell().setBorder(Rectangle.BOX);
       	        tableH.setWidthPercentage(105);
	    	Image qrimgH;
	    	int dept=1525;
		 	if(deptId2 == dept ) {    
		 		qrimgH = Image.getInstance(request.getRealPath("/")+"/images/Print_logos/logoAndAddress.png");
            }else{
            	qrimgH = Image.getInstance(request.getRealPath("/")+ "/images/Print_logos/logoAndAddress.png");
	 	    }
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
			
			Paragraph pa13 = new Paragraph(util.getPhoneNo(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			pa12.setAlignment(Element.ALIGN_CENTER);
			
			PdfPCell n1M1 	= 	new PdfPCell();
			n1M1.setBorder(PdfPCell.NO_BORDER);
			n1M1.addElement(pa);	
			n1M1.addElement(pa11);	
			n1M1.addElement(pa12);
			n1M1.addElement(pa13);
			//tableH.addCell(n1M1);
			PdfPCell n11HHImg1 = new PdfPCell();
	    	n11HHImg1.setBorder(PdfPCell.NO_BORDER);
			tableH.addCell(n11HHImg1);
		    document.add(tableH);
			
			String reportName	   		=	"IP PHARMACY BILL";
			Paragraph pForm4	    	=	new Paragraph(reportName ,FontFactory.getFont("Calibri",12,Font.BOLD,Color.BLACK));
			pForm4.setAlignment(Paragraph.ALIGN_CENTER);
			 document.add(tableBar);
			document.add(pForm4);
			
			document.add(new Paragraph("\n"));
			float[] widths={0.28f,0.35f,0.25f,0.35f};
			PdfPTable table = new PdfPTable(widths);
			table.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table.setWidthPercentage(100);
			PdfPCell a1 =	new PdfPCell(new Paragraph("Presc No " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell a2 =	new PdfPCell(new Paragraph(""+prescNo,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell a3 =	new PdfPCell(new Paragraph("IndentDate" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell a4 =	new PdfPCell(new Paragraph(""+indentdate,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			a1.disableBorderSide(Rectangle.BOX);
			a2.disableBorderSide(Rectangle.BOX);
			a3.disableBorderSide(Rectangle.BOX);
			a4.disableBorderSide(Rectangle.BOX);
			table.addCell(a1);
			table.addCell(a2);
			table.addCell(a3);
			table.addCell(a4);
			
			PdfPCell b1 =	new PdfPCell(new  Paragraph("Patient Id",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell b2 =	new PdfPCell(new  Paragraph(""+patientId,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell b3 =	new PdfPCell(new  Paragraph("IP No",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell b4 =	new PdfPCell(new  Paragraph(""+episodeId,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			b1.disableBorderSide(Rectangle.BOX);
			b2.disableBorderSide(Rectangle.BOX);
			b3.disableBorderSide(Rectangle.BOX);
			b4.disableBorderSide(Rectangle.BOX);
			table.addCell(b1);
			table.addCell(b2);
			table.addCell(b3);
			table.addCell(b4);
			
			PdfPCell f1 =	new PdfPCell(new Paragraph("Patient Name",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell f2 =	new PdfPCell(new Paragraph(""+patientName,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell f3 =	new PdfPCell(new Paragraph("Issue Date",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell f4 =	new PdfPCell(new Paragraph(""+sdf2.format(date),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			f1.disableBorderSide(Rectangle.BOX);
			f2.disableBorderSide(Rectangle.BOX);
			f3.disableBorderSide(Rectangle.BOX);
			f4.disableBorderSide(Rectangle.BOX);
			table.addCell(f1);
			table.addCell(f2);
			table.addCell(f3);
			table.addCell(f4);
			
			PdfPCell c11 =	new PdfPCell(new  Paragraph("Doctor",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell c12 =	new PdfPCell(new  Paragraph(""+doctor,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell c13 =	new PdfPCell(new  Paragraph("Category",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell c14 =	new PdfPCell(new  Paragraph(""+catgry,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			c11.disableBorderSide(Rectangle.BOX);
			c12.disableBorderSide(Rectangle.BOX);
			c13.disableBorderSide(Rectangle.BOX);
			c14.disableBorderSide(Rectangle.BOX);
			table.addCell(c11);
			table.addCell(c12);
			table.addCell(c13);
			table.addCell(c14);
			
			PdfPCell d11 =	new PdfPCell(new  Paragraph("Floor/Ward/Bed",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell d12 =	new PdfPCell(new  Paragraph(""+ward+"/"+roomno+"/"+bedName,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell d13 =	new PdfPCell(new  Paragraph("DL No ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell d14 =	new PdfPCell(new  Paragraph("TS/HYD/2023-100214",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			d11.disableBorderSide(Rectangle.BOX);
			d12.disableBorderSide(Rectangle.BOX);
			d13.disableBorderSide(Rectangle.BOX);
			d14.disableBorderSide(Rectangle.BOX);
			table.addCell(d11);
			table.addCell(d12);
			table.addCell(d13);
			table.addCell(d14);
			
			document.add(table);
			document.add(new Paragraph("__________________________________________________________________________"));
			document.add(new Paragraph("\n"));
			float[] widthsDR={0.07f,0.30f,0.08f,0.08f,0.08f,0.12f,0.15f,0.20f,0.22f,0.10f,0.10f,0.10f}; 
			PdfPTable table1 = new PdfPTable(widthsDR);
			table1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table1.setWidthPercentage(100);
			
			PdfPCell  d1	=	new PdfPCell(new Paragraph("SNo",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			d1.disableBorderSide(Rectangle.BOX);
			d1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
			
			PdfPCell  d2  	=	new PdfPCell(new Paragraph("Drug Name ",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			d2.disableBorderSide(Rectangle.BOX);
			d2.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			
			PdfPCell  d22  	=	new PdfPCell(new Paragraph("SCH",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			d22.disableBorderSide(Rectangle.BOX);
			d22.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
			
			PdfPCell  d3 	=	new PdfPCell(new Paragraph("Ind Qty ",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			d3.disableBorderSide(Rectangle.BOX);
			d3.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
			
			PdfPCell  d4  	=	new PdfPCell(new Paragraph("Iss Qty ",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			d4.disableBorderSide(Rectangle.BOX);
			d4.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
			
			PdfPCell  d5  	=	new PdfPCell(new Paragraph("Rate",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			d5.disableBorderSide(Rectangle.BOX);
			d5.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
			
			PdfPCell  d6  	=	new PdfPCell(new Paragraph("Batch No",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			d6.disableBorderSide(Rectangle.BOX);
			d6.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
			
			PdfPCell  d7  	=	new PdfPCell(new Paragraph("Expiry",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			d7.disableBorderSide(Rectangle.BOX);
			d7.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
			
			
			PdfPCell  d8  	=	new PdfPCell(new Paragraph("Alternate Given",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			d8.disableBorderSide(Rectangle.BOX);
			d8.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
			
			PdfPCell  d9  	=	new PdfPCell(new Paragraph("Cgst Amt",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			d9.disableBorderSide(Rectangle.BOX);
			d9.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
			PdfPCell  d10  	=	new PdfPCell(new Paragraph("Sgst Amt",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			d10.disableBorderSide(Rectangle.BOX);
			d10.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
			
			PdfPCell  d01  	=	new PdfPCell(new Paragraph("Igst Amt",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			d01.disableBorderSide(Rectangle.BOX);
			d01.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
			
			table1.addCell(d1);
			table1.addCell(d2);
			table1.addCell(d22);
			table1.addCell(d3);
			table1.addCell(d4);
			table1.addCell(d5);
			table1.addCell(d6);
			table1.addCell(d7);
			table1.addCell(d8);
			table1.addCell(d9);
			table1.addCell(d10);
			table1.addCell(d01);
			document.add(table1);
			document.add(new Paragraph("__________________________________________________________________________"));
			document.add(new Paragraph("\n"));
			float[] widthsDR1={0.07f,0.30f,0.08f,0.08f,0.08f,0.12f,0.15f,0.20f,0.22f,0.10f,0.10f,0.10f}; 
			PdfPTable table2 = new PdfPTable(widthsDR1);
			table2.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table2.setWidthPercentage(100);
			
			int sNo=0,qty=0, orderQty=0;
			double mrp = 0.0,cgst=0.00,sgst=0.00,igst=0.00;
			Date expDate = null;
			String matDesc = "",batchNo = "",scheduled="",alternateDrug="";
			if(pharmacyStockIssueList!=null && pharmacyStockIssueList.size()>0){
				for (PharmacyStockIssueItemTbl pharmacy : pharmacyStockIssueList) {
					sNo = sNo+1;
					PdfPCell  e10 = new PdfPCell(new Paragraph(""+sNo ,FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK)));
					matDesc = "";
					if(pharmacy.getMsMatServiceHeaderSpTbl()!=null){
						if(pharmacy.getMsMatServiceHeaderSpTbl().getMaterialDesc()!= null && pharmacy.getMsMatServiceHeaderSpTbl().getHighlyRiskyDrugs()!=null && pharmacy.getMsMatServiceHeaderSpTbl().getHighlyRiskyDrugs().equalsIgnoreCase("X")){
							matDesc = "*"+pharmacy.getMsMatServiceHeaderSpTbl().getMaterialDesc();
						}else{
							matDesc = pharmacy.getMsMatServiceHeaderSpTbl().getMaterialDesc();
						}
						
					}
					PdfPCell  e11 = new PdfPCell(new Paragraph(matDesc ,FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK)));
					//SCH
					if(pharmacy.getScheduled()!=null){
						scheduled=pharmacy.getScheduled();
					}
					PdfPCell  e12 = new PdfPCell(new Paragraph(""+scheduled ,FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK)));
					//Ind qty
					orderQty=0;
					if(pharmacy.getReqQuantity()!=null){
						orderQty = pharmacy.getReqQuantity();
					}
					PdfPCell  e13 = new PdfPCell(new Paragraph(""+orderQty ,FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK)));
					//Issue qty
					qty = 0;
					if(pharmacy.getConfirmQuantity()!=null && pharmacy.getReturnQuantity()!=null){
						qty = pharmacy.getConfirmQuantity()-pharmacy.getReturnQuantity();
					}else{
						qty = pharmacy.getConfirmQuantity();
					}
					if(pharmacy.getConfirmQuantity()!=null){
						qty = pharmacy.getConfirmQuantity();
					}
					PdfPCell  e14 = new PdfPCell(new Paragraph(""+qty ,FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK)));
					//mrp--rate
					mrp = 0;
					if(pharmacy.getMrp()!=null){
						mrp	= pharmacy.getMrp();
					}
					PdfPCell  e15 = new PdfPCell(new Paragraph(""+mrp ,FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK)));
					//batch no
					batchNo = "";
					if(pharmacy.getBatchNo()!=null){
						batchNo =  pharmacy.getBatchNo();
					}
					PdfPCell  e16 = new PdfPCell(new Paragraph(batchNo ,FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK)));
					//expiry
					expDate=null;
					if(pharmacy.getExpDate()!=null){
						expDate =  pharmacy.getExpDate();
					}
					PdfPCell  e17 = new PdfPCell(new Paragraph(sdf.format(expDate) ,FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK)));
					//alternate given
					alternateDrug="";
					if(pharmacy.getEpisodeServiceRenderedTbl()!= null && pharmacy.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTblByChangeMaterialServiceSpId()!=null){
						alternateDrug = pharmacy.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTblByChangeMaterialServiceSpId().getMaterialDesc();
					}
					PdfPCell  e18 = new PdfPCell(new Paragraph(""+alternateDrug ,FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK)));
					if(pharmacy.getCgstItemAmt()!=null && !pharmacy.getCgstItemAmt().equals("")){
						   cgst = pharmacy.getCgstItemAmt();
					}
					PdfPCell  e19 = new PdfPCell(new Paragraph(""+cgst ,FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK)));
					 if(pharmacy.getSgstItemAmt()!=null && !pharmacy.getSgstItemAmt().equals("")){
						   sgst = pharmacy.getSgstItemAmt();
					}
					PdfPCell  e20 = new PdfPCell(new Paragraph(""+sgst,FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK)));
					 if(pharmacy.getIgstItemAmt()!=null && !pharmacy.getIgstItemAmt().equals("")){
						   igst = pharmacy.getIgstItemAmt();
					}
					PdfPCell  e21 = new PdfPCell(new Paragraph(""+igst ,FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK)));
				
					e10.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					e10.disableBorderSide(Rectangle.BOX);
					e11.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					e11.disableBorderSide(Rectangle.BOX);
			    	e12.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					e12.disableBorderSide(Rectangle.BOX);
					e13.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					e13.disableBorderSide(Rectangle.BOX);
					e14.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					e14.disableBorderSide(Rectangle.BOX);
					e15.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					e15.disableBorderSide(Rectangle.BOX);
					e16.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					e16.disableBorderSide(Rectangle.BOX);
					e17.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					e17.disableBorderSide(Rectangle.BOX);
					e18.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					e18.disableBorderSide(Rectangle.BOX);
					e19.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					e19.disableBorderSide(Rectangle.BOX);
					e20.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					e20.disableBorderSide(Rectangle.BOX);
					e21.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					e21.disableBorderSide(Rectangle.BOX);
					
					table2.addCell(e10);
					table2.addCell(e11);
					table2.addCell(e12);
					table2.addCell(e13);
					table2.addCell(e14);
					table2.addCell(e15);
					table2.addCell(e16);
					table2.addCell(e17);
					table2.addCell(e18);
					table2.addCell(e19);
					table2.addCell(e20);
					table2.addCell(e21);
				}
			}
			document.add(table2);
			
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			float[] widths2={0.30f,0.30f,0.15f};
			PdfPTable table22 = new PdfPTable(widths2);
			table22.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table22.setWidthPercentage(100);
			Paragraph r1 =new  Paragraph("* High Risk Medication Verified By",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph r2 =new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph r3 =new  Paragraph("Pharmacist",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
			table22.addCell(r1);
			table22.addCell(r2);
			table22.addCell(r3);
			document.add(table22);
			
			document.close();
		}catch(Exception e){
			//session.getTransaction().rollback();
			util.printStackTraceMessage(e);
			log.equals(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return stockIssueId;
	}
	public String printBillForIPDwithoutLogo(String stockIssueId, String genBy,String episodeId,String path){
		Session session  = HibernateUtil.getSessionFactory().openSession();
		ArrayList<PharmacyStockIssueItemTbl> pharmacyStockIssueList = null;
		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
		SimpleDateFormat sdf1 = new SimpleDateFormat("dd-MM-yyyy");
		SimpleDateFormat sdf2 = new SimpleDateFormat("dd/MM/yyyy HH:mm");
		try{
			String patientId 		=  "";
			String patientName		=	"";	
			Date date 				= 	null;
			String gender			=	"";
			String doctor			=	"";
			String prescNo			=	"";
			String indentdate		=	"";
			String ward    			= 	"";//splittedbed[0];
			String roomno 			= 	"";//splittedbed[1];
			String bedName 			= 	"";//splittedbed[2];
			String catgry			=	"";
			byte[] barcode1;
	        String barCodeConvert =null;
			session.beginTransaction();
			pharmacyStockIssueList = (ArrayList<PharmacyStockIssueItemTbl>) session.createQuery("from PharmacyStockIssueItemTbl p where p.pharStockIssueHeaderTbl.stockIssueId='"+stockIssueId+"'").list();
			session.getTransaction().commit();
			if(pharmacyStockIssueList!=null && pharmacyStockIssueList.size()>0){
				for (int i = 0; i < pharmacyStockIssueList.size(); i++) {
					PharmacyStockIssueItemTbl pharmacy = pharmacyStockIssueList.get(i);
					if(pharmacy.getPharStockIssueHeaderTbl()!=null && pharmacy.getPharStockIssueHeaderTbl().getPatientDetailsTbl()!=null){
						patientId = pharmacy.getPharStockIssueHeaderTbl().getPatientDetailsTbl().getPatientId();
						patientName = util.getPatientFullName(pharmacy.getPharStockIssueHeaderTbl().getPatientDetailsTbl());
					}
					if(pharmacy.getPharStockIssueHeaderTbl()!=null){
						date = pharmacy.getPharStockIssueHeaderTbl().getGeneratedTime();
					}
					if(pharmacy.getPharStockIssueHeaderTbl()!=null && pharmacy.getPharStockIssueHeaderTbl().getPatientDetailsTbl().getDob()!=null){
						String[] splited = util.convertDatetoAge(sdf1.format(pharmacy.getPharStockIssueHeaderTbl().getPatientDetailsTbl().getDob())).split("\\s+");//Split the string by Spaces
						if(splited.length>=2){
						}
					}
					if(pharmacy.getPharStockIssueHeaderTbl()!=null && pharmacy.getPharStockIssueHeaderTbl().getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()!=null){
						gender = pharmacy.getPharStockIssueHeaderTbl().getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc();
						if(gender.equals("Male")){
						}else if(gender.equals("Female")){
						}
					}
				   if(pharmacy.getEpisodeServiceRenderedTbl()!= null && pharmacy.getEpisodeServiceRenderedTbl().getEpisodeDetailsTbl()!=null ){
					     if(pharmacy.getEpisodeServiceRenderedTbl().getEpisodeDetailsTbl().getEmpDetailsTbl()!=null){
					    	 doctor=util.getDoctorFullName(pharmacy.getEpisodeServiceRenderedTbl().getEpisodeDetailsTbl().getEmpDetailsTbl());
					     }
				    }
				   if(pharmacy.getPharStockIssueHeaderTbl()!=null && pharmacy.getPharStockIssueHeaderTbl().getStockIssueId()!=null){
					   prescNo = pharmacy.getPharStockIssueHeaderTbl().getStockIssueId();
				   }
				   if(pharmacy.getEpisodeServiceRenderedTbl()!=null && pharmacy.getEpisodeServiceRenderedTbl().getGeneratedTime()!=null){
					   indentdate = sdf2.format(pharmacy.getEpisodeServiceRenderedTbl().getGeneratedTime());
				   }
					break;
				}
			}
			
			EpisodePayerPlanTbl category    =  util.getActivePayerPlanForPatient(patientId, episodeId);
		    catgry      					=  category.getMsCustomerSpTbl().getName1();
			
			String bedDetails  				=  util.getThreeColumnsFromTblWithTwoConditions("masterBedTbl.nursingCategoryTbl.masterFloorTbl.floorDesc", "masterRateTypeTbl.rateTypeDesc", "masterBedTbl.bedName", "BookBedTbl","episodeDetailsTbl.episodeId",episodeId, "","");
			String splittedbed[] 			=  bedDetails.split(",");
		
			if(splittedbed[0]!=null && !splittedbed[0].equals("")){
				ward 	= splittedbed[0];
			}
			if(splittedbed[1]!=null && !splittedbed[1].equals("")){
				roomno 	= splittedbed[1];
			}
			if(splittedbed[2]!=null && !splittedbed[2].equals("")){
				bedName = splittedbed[2];
			} 
			
			//pdf code
			com.lowagie.text.Document document 		=	 new com.lowagie.text.Document(PageSize.A4, 50, 50, 30, 30);
			String str 				=	 path;
			str 					=	 str+"/Prints/PharmacyIssueBills"+stockIssueId+".pdf";
			PdfWriter.getInstance(document,new FileOutputStream(str));
			document.open();
			//Added for barcode by srikar
			 //barcode start here 
           float[] widthBar={1f};
                   PdfPTable tableBar = new PdfPTable(widthBar);
                   tableBar.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
                   tableBar.setWidthPercentage(100);
					EpisodeDetailsTbl episodeDetailsTbl =(EpisodeDetailsTbl)util.getObjectWithTwoConditions("EpisodeDetailsTbl", "episodeId", episodeId, "patientDetailsTbl.patientId", patientId);
                   if(episodeDetailsTbl.getPatientDetailsTbl().getBarcode()!=null && !episodeDetailsTbl.getPatientDetailsTbl().getBarcode().equals("")){			
       				 barcode1=Base64.encodeBase64(episodeDetailsTbl.getPatientDetailsTbl().getBarcode());
                        barCodeConvert = new String(barcode1); 
       			
                    byte[] imgCodeDecode = Base64.decodeBase64(barCodeConvert.getBytes()); 
                   Image barCodeImage =Image.getInstance(imgCodeDecode);
                   barCodeImage.scaleToFit(150, 100);
                   PdfPCell  tableBar1  =new PdfPCell(barCodeImage);
                   tableBar1.setFixedHeight(25);
   				tableBar1.setPaddingTop(2);
   				tableBar1.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
   				tableBar1.disableBorderSide(Rectangle.BOX);
   				tableBar.addCell(tableBar1);
                   PdfPCell  tableBar2  =new PdfPCell(new Paragraph(patientId,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
                  tableBar2.disableBorderSide(Rectangle.BOX);
   				tableBar2.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
   				tableBar2.setPaddingTop(0);
   				tableBar2.setPaddingRight(60);
   				tableBar.addCell(tableBar2);
   				 }
                  // document.add(tableBar);
               //barcode end here
			  
			// logo and address by Rahiman 
			 float[] widthsH={1f};
       	        PdfPTable tableH = new PdfPTable(widthsH);
       	        tableH.getDefaultCell().setBorder(Rectangle.BOX);
       	        tableH.setWidthPercentage(105);
       	    	Image qrimgH;
       			qrimgH = Image.getInstance(path+"/images/Print_logos/logoAndAddress.png");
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
			
			Paragraph pa13 = new Paragraph(util.getPhoneNo(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			pa12.setAlignment(Element.ALIGN_CENTER);
			
			PdfPCell n1M1 	= 	new PdfPCell();
			n1M1.setBorder(PdfPCell.NO_BORDER);
			n1M1.addElement(pa);	
			//n1M1.addElement(pa1);	
			n1M1.addElement(pa11);	
			n1M1.addElement(pa12);
			n1M1.addElement(pa13);
			//tableH.addCell(n1M1);
			PdfPCell n11HHImg1 = new PdfPCell();
	    	n11HHImg1.setBorder(PdfPCell.NO_BORDER);
			tableH.addCell(n11HHImg1);

			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			String reportName	   		=	"IP PHARMACY BILL";
			Paragraph pForm4	    	=	new Paragraph(reportName ,FontFactory.getFont("Calibri",12,Font.BOLD,Color.BLACK));
			pForm4.setAlignment(Paragraph.ALIGN_CENTER);
			document.add(tableBar);
			document.add(pForm4);
			
			document.add(new Paragraph("\n"));
			float[] widths={0.28f,0.35f,0.25f,0.35f};
			PdfPTable table = new PdfPTable(widths);
			table.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table.setWidthPercentage(100);
			PdfPCell a1 =	new PdfPCell(new Paragraph("Presc No " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell a2 =	new PdfPCell(new Paragraph(""+prescNo,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell a3 =	new PdfPCell(new Paragraph("IndentDate" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell a4 =	new PdfPCell(new Paragraph(""+indentdate,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			a1.disableBorderSide(Rectangle.BOX);
			a2.disableBorderSide(Rectangle.BOX);
			a3.disableBorderSide(Rectangle.BOX);
			a4.disableBorderSide(Rectangle.BOX);
			table.addCell(a1);
			table.addCell(a2);
			table.addCell(a3);
			table.addCell(a4);
			
			PdfPCell b1 =	new PdfPCell(new  Paragraph("Patient Id",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell b2 =	new PdfPCell(new  Paragraph(""+patientId,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell b3 =	new PdfPCell(new  Paragraph("IP No",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell b4 =	new PdfPCell(new  Paragraph(""+episodeId,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			b1.disableBorderSide(Rectangle.BOX);
			b2.disableBorderSide(Rectangle.BOX);
			b3.disableBorderSide(Rectangle.BOX);
			b4.disableBorderSide(Rectangle.BOX);
			table.addCell(b1);
			table.addCell(b2);
			table.addCell(b3);
			table.addCell(b4);
			
			PdfPCell f1 =	new PdfPCell(new Paragraph("Patient Name",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell f2 =	new PdfPCell(new Paragraph(""+patientName,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell f3 =	new PdfPCell(new Paragraph("Date",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell f4 =	new PdfPCell(new Paragraph(""+sdf.format(date),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			f1.disableBorderSide(Rectangle.BOX);
			f2.disableBorderSide(Rectangle.BOX);
			f3.disableBorderSide(Rectangle.BOX);
			f4.disableBorderSide(Rectangle.BOX);
			table.addCell(f1);
			table.addCell(f2);
			table.addCell(f3);
			table.addCell(f4);
			
			PdfPCell c11 =	new PdfPCell(new  Paragraph("Doctor",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell c12 =	new PdfPCell(new  Paragraph(""+doctor,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell c13 =	new PdfPCell(new  Paragraph("Category",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell c14 =	new PdfPCell(new  Paragraph(""+catgry,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			c11.disableBorderSide(Rectangle.BOX);
			c12.disableBorderSide(Rectangle.BOX);
			c13.disableBorderSide(Rectangle.BOX);
			c14.disableBorderSide(Rectangle.BOX);
			table.addCell(c11);
			table.addCell(c12);
			table.addCell(c13);
			table.addCell(c14);
			
			PdfPCell d11 =	new PdfPCell(new  Paragraph("Floor/Ward/Bed",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell d12 =	new PdfPCell(new  Paragraph(""+ward+"/"+roomno+"/"+bedName,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell d13 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell d14 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			d11.disableBorderSide(Rectangle.BOX);
			d12.disableBorderSide(Rectangle.BOX);
			d13.disableBorderSide(Rectangle.BOX);
			d14.disableBorderSide(Rectangle.BOX);
			table.addCell(d11);
			table.addCell(d12);
			table.addCell(d13);
			table.addCell(d14);
			
			document.add(table);
			document.add(new Paragraph("__________________________________________________________________________"));
			document.add(new Paragraph("\n"));
			float[] widthsDR={0.12f,0.40f,0.15f,0.12f,0.12f,0.15f,0.25f,0.25f,0.30f};
			 
			PdfPTable table1 = new PdfPTable(widthsDR);
			table1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table1.setWidthPercentage(100);
			
			PdfPCell  d1	=	new PdfPCell(new Paragraph("S.No ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			d1.disableBorderSide(Rectangle.BOX);
			d1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
			
			PdfPCell  d2  	=	new PdfPCell(new Paragraph("Drug Name ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			d2.disableBorderSide(Rectangle.BOX);
			d2.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			
			PdfPCell  d22  	=	new PdfPCell(new Paragraph("SCH",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			d22.disableBorderSide(Rectangle.BOX);
			d22.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
			
			PdfPCell  d3 	=	new PdfPCell(new Paragraph("Ind Qty ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			d3.disableBorderSide(Rectangle.BOX);
			d3.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
			
			PdfPCell  d4  	=	new PdfPCell(new Paragraph("Iss Qty ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			d4.disableBorderSide(Rectangle.BOX);
			d4.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
			
			PdfPCell  d5  	=	new PdfPCell(new Paragraph("Rate",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			d5.disableBorderSide(Rectangle.BOX);
			d5.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
			
			PdfPCell  d6  	=	new PdfPCell(new Paragraph("Batch No",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			d6.disableBorderSide(Rectangle.BOX);
			d6.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
			
			PdfPCell  d7  	=	new PdfPCell(new Paragraph("Expiry",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			d7.disableBorderSide(Rectangle.BOX);
			d7.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
			
			
			PdfPCell  d8  	=	new PdfPCell(new Paragraph("Alternate Given",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			d8.disableBorderSide(Rectangle.BOX);
			d8.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
			
			table1.addCell(d1);
			table1.addCell(d2);
			table1.addCell(d22);
			table1.addCell(d3);
			table1.addCell(d4);
			table1.addCell(d5);
			table1.addCell(d6);
			table1.addCell(d7);
			table1.addCell(d8);
			document.add(table1);
			document.add(new Paragraph("__________________________________________________________________________"));
			document.add(new Paragraph("\n"));
			float[] widthsDR1={0.12f,0.40f,0.15f,0.12f,0.12f,0.15f,0.25f,0.25f,0.30f};
			PdfPTable table2 = new PdfPTable(widthsDR1);
			table2.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table2.setWidthPercentage(100);
			
			int sNo=0,qty=0, orderQty=0;
			double mrp = 0.0;
			Date expDate = null;
			String matDesc = "",batchNo = "",scheduled="",alternateDrug="";
			if(pharmacyStockIssueList!=null && pharmacyStockIssueList.size()>0){
				for (PharmacyStockIssueItemTbl pharmacy : pharmacyStockIssueList) {
					sNo = sNo+1;
					PdfPCell  e10 = new PdfPCell(new Paragraph(""+sNo ,FontFactory.getFont("Calibri",10,Font.NORMAL,Color.BLACK)));
					matDesc = "";
					if(pharmacy.getMsMatServiceHeaderSpTbl()!=null){
						if(pharmacy.getMsMatServiceHeaderSpTbl().getMaterialDesc()!= null && pharmacy.getMsMatServiceHeaderSpTbl().getHighlyRiskyDrugs()!=null && pharmacy.getMsMatServiceHeaderSpTbl().getHighlyRiskyDrugs().equalsIgnoreCase("X")){
							matDesc = "*"+pharmacy.getMsMatServiceHeaderSpTbl().getMaterialDesc();
						}else{
							matDesc = pharmacy.getMsMatServiceHeaderSpTbl().getMaterialDesc();
						}
						
					}
					PdfPCell  e11 = new PdfPCell(new Paragraph(matDesc ,FontFactory.getFont("Calibri",10,Font.NORMAL,Color.BLACK)));
					//SCH
					if(pharmacy.getScheduled()!=null){
						scheduled=pharmacy.getScheduled();
					}
					PdfPCell  e12 = new PdfPCell(new Paragraph(""+scheduled ,FontFactory.getFont("Calibri",10,Font.NORMAL,Color.BLACK)));
					//Ind qty
					orderQty=0;
					if(pharmacy.getReqQuantity()!=null){
						orderQty = pharmacy.getReqQuantity();
					}
					PdfPCell  e13 = new PdfPCell(new Paragraph(""+orderQty ,FontFactory.getFont("Calibri",10,Font.NORMAL,Color.BLACK)));
					//Issue qty
					qty = 0;
					if(pharmacy.getConfirmQuantity()!=null && pharmacy.getReturnQuantity()!=null){
						qty = pharmacy.getConfirmQuantity()-pharmacy.getReturnQuantity();
					}else{
						qty = pharmacy.getConfirmQuantity();
					}
					if(pharmacy.getConfirmQuantity()!=null){
						qty = pharmacy.getConfirmQuantity();
					}
					PdfPCell  e14 = new PdfPCell(new Paragraph(""+qty ,FontFactory.getFont("Calibri",10,Font.NORMAL,Color.BLACK)));
					//mrp--rate
					mrp = 0;
					if(pharmacy.getMrp()!=null){
						mrp	= pharmacy.getMrp();
					}
					PdfPCell  e15 = new PdfPCell(new Paragraph(""+mrp ,FontFactory.getFont("Calibri",10,Font.NORMAL,Color.BLACK)));
					//batch no
					batchNo = "";
					if(pharmacy.getBatchNo()!=null){
						batchNo =  pharmacy.getBatchNo();
					}
					PdfPCell  e16 = new PdfPCell(new Paragraph(batchNo ,FontFactory.getFont("Calibri",10,Font.NORMAL,Color.BLACK)));
					//expiry
					expDate=null;
					if(pharmacy.getExpDate()!=null){
						expDate =  pharmacy.getExpDate();
					}
					PdfPCell  e17 = new PdfPCell(new Paragraph(sdf.format(expDate) ,FontFactory.getFont("Calibri",10,Font.NORMAL,Color.BLACK)));
					//alternate given
					alternateDrug="";
					if(pharmacy.getEpisodeServiceRenderedTbl()!= null && pharmacy.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTblByChangeMaterialServiceSpId()!=null){
						alternateDrug = pharmacy.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTblByChangeMaterialServiceSpId().getMaterialDesc();
					}
					PdfPCell  e18 = new PdfPCell(new Paragraph(""+alternateDrug ,FontFactory.getFont("Calibri",10,Font.NORMAL,Color.BLACK)));
				
					e10.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					e10.disableBorderSide(Rectangle.BOX);
					e11.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					e11.disableBorderSide(Rectangle.BOX);
			    	e12.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					e12.disableBorderSide(Rectangle.BOX);
					e13.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					e13.disableBorderSide(Rectangle.BOX);
					e14.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					e14.disableBorderSide(Rectangle.BOX);
					e15.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					e15.disableBorderSide(Rectangle.BOX);
					e16.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					e16.disableBorderSide(Rectangle.BOX);
					e17.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					e17.disableBorderSide(Rectangle.BOX);
					e18.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					e18.disableBorderSide(Rectangle.BOX);
					
					table2.addCell(e10);
					table2.addCell(e11);
					table2.addCell(e12);
					table2.addCell(e13);
					table2.addCell(e14);
					table2.addCell(e15);
					table2.addCell(e16);
					table2.addCell(e17);
					table2.addCell(e18);
				}
			}
			document.add(table2);
			
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			float[] widths2={0.30f,0.30f,0.15f};
			PdfPTable table22 = new PdfPTable(widths2);
			table22.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table22.setWidthPercentage(100);
			Paragraph r1 =new  Paragraph("* High Risk Medication Verified By",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph r2 =new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph r3 =new  Paragraph("Pharmacist",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
			table22.addCell(r1);
			table22.addCell(r2);
			table22.addCell(r3);
			document.add(table22);
			
			document.close();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.equals(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return stockIssueId;
	}
  //added by varshini
	public void updatePrintCount(String stockId,Integer printCount) {
		Session session 				=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			session.createQuery("update PharStockIssueHeaderTbl p set p.printCount="+printCount+" where p.stockIssueId='"+stockId+"'").executeUpdate();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally{
			 if(session.isOpen()){session.close();}
		}
	}
		public String printForPharmacyUnReturnedWithOut(String receiptId, String genBy,String path){
			Session session  = HibernateUtil.getSessionFactory().openSession();
			ArrayList<PharmacyStockIssueItemTbl> pharmacyReturnList = null;
			SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
			DecimalFormat df = new DecimalFormat("#0.00");
			try{
				String patientId = "",patientName = "";
				String consultantName="";
				String age="";
				String gender="";
				String AgeOrGender="Age/Gender :";
				Date date = null;
				Date age5=null;
				session.beginTransaction();
				try{
					if(receiptId!=null && !receiptId.equals("")){
						if(receiptId.startsWith("AUPH")){
							pharmacyReturnList = (ArrayList<PharmacyStockIssueItemTbl>) session.createQuery("from PharmacyStockIssueItemTbl p where p.pharStockIssueHeaderTbl.authorizeHeaderTbl.authorizeHeaderId='"+receiptId+"' and p.confirmQuantity >= p.returnQuantity").list();
						}else{
							pharmacyReturnList = (ArrayList<PharmacyStockIssueItemTbl>) session.createQuery("from PharmacyStockIssueItemTbl p where p.pharStockIssueHeaderTbl.paymentDetailsTbl.receiptId='"+receiptId+"' and p.confirmQuantity >= p.returnQuantity").list();
						}
						if(pharmacyReturnList==null || pharmacyReturnList.size()<=0){
							receiptId=receiptId+"SR";
							pharmacyReturnList = (ArrayList<PharmacyStockIssueItemTbl>) session.createQuery("from PharmacyStockIssueItemTbl p where p.pharStockIssueHeaderTbl.stockReductionRefNo='"+receiptId+"' and p.confirmQuantity >= p.returnQuantity").list();
						}
					}
				if(pharmacyReturnList!=null && pharmacyReturnList.size()>0){
					for (int i = 0; i < pharmacyReturnList.size(); i++) {
						PharmacyStockIssueItemTbl pharmacy = pharmacyReturnList.get(i);
						if(pharmacy.getPharStockIssueHeaderTbl()!=null && pharmacy.getPharStockIssueHeaderTbl().getPatientDetailsTbl()!=null){
							patientId = pharmacy.getPharStockIssueHeaderTbl().getPatientDetailsTbl().getPatientId();
							patientName = util.getPatientFullName(pharmacy.getPharStockIssueHeaderTbl().getPatientDetailsTbl());
						}
						if(pharmacy.getPharStockIssueHeaderTbl()!=null){
							date = pharmacy.getPharStockIssueHeaderTbl().getGeneratedTime();
						}
						if(pharmacy.getPharStockIssueHeaderTbl()!=null){
							if(pharmacy.getPharStockIssueHeaderTbl().getEpisodeDetailsTbl().getEpisodeId().contains("RTED")){
								consultantName = pharmacy.getPharStockIssueHeaderTbl().getPrescribedBy();
							}
							else if(pharmacy.getPharStockIssueHeaderTbl().getEpisodeDetailsTbl().getEpisodeId().contains("OPMR")){
							if(pharmacy.getPharStockIssueHeaderTbl().getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName()!=null){
							consultantName = consultantName+" "+pharmacy.getPharStockIssueHeaderTbl().getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName();
							}
							if(pharmacy.getPatientPrescribeDrugsTbl().getEmpDetailsTblOnBehalfOrderBy().getLastName()!=null){
								consultantName = consultantName+" "+pharmacy.getPharStockIssueHeaderTbl().getEpisodeDetailsTbl().getEmpDetailsTbl().getLastName();
								}
							}
								if(pharmacy.getPharStockIssueHeaderTbl()!=null && pharmacy.getPharStockIssueHeaderTbl().getPatientDetailsTbl().getDob()!=null){
								age5 = pharmacy.getPharStockIssueHeaderTbl().getPatientDetailsTbl().getDob();
								SimpleDateFormat sdf6=new SimpleDateFormat(util.getDateFormat());
								age=sdf6.format(age5);
								age=util.convertDatetoAge(age);
							}
							if(pharmacy.getPharStockIssueHeaderTbl()!=null && pharmacy.getPharStockIssueHeaderTbl().getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()!=null){
								gender=pharmacy.getPharStockIssueHeaderTbl().getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc();
								}
						}
						break;
					}
				}
				session.getTransaction().commit();
				}catch(Exception e){
					session.getTransaction().rollback();
					util.printStackTraceMessage(e);
					log.equals(e);
					
				}
				if(age.equals(""))
				{
					AgeOrGender=AgeOrGender+""+gender;
				}else{
					AgeOrGender=AgeOrGender+""+age+"/"+gender;
				}
				
				//pdf code
				com.lowagie.text.Document document 		=	 new com.lowagie.text.Document(PageSize.A4, 50, 50, 30, 30);
				String str 				=	 path;
				str 					=	 str+"/Prints/PharmacyUnReturnedBill"+receiptId+".pdf";
				PdfWriter.getInstance(document,new FileOutputStream(str));
				document.open();
				
				// logo and address by Rahiman 
			 float[] widthsH={1f};
       	        PdfPTable tableH = new PdfPTable(widthsH);
       	        tableH.getDefaultCell().setBorder(Rectangle.BOX);
       	        tableH.setWidthPercentage(105);
       	    	Image qrimgH;
       			qrimgH = Image.getInstance(path+"/images/Print_logos/logoAndAddress.png");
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
				
				Paragraph pa13 = new Paragraph(util.getPhoneNo(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
				pa12.setAlignment(Element.ALIGN_CENTER);
				
				PdfPCell n1M1 	= 	new PdfPCell();
				n1M1.setBorder(PdfPCell.NO_BORDER);
				n1M1.addElement(pa);	
				n1M1.addElement(pa11);	
				n1M1.addElement(pa12);
				n1M1.addElement(pa13);
				//tableH.addCell(n1M1);
				PdfPCell n11HHImg1 = new PdfPCell();
		    	n11HHImg1.setBorder(PdfPCell.NO_BORDER);
				tableH.addCell(n11HHImg1);
			  
				document.add(new Paragraph("\n"));
				document.add(new Paragraph("\n"));
				document.add(new Paragraph("\n"));
				document.add(new Paragraph("\n"));
				document.add(new Paragraph("\n"));

				String reportName	=	"PHARMACY UN RETURN BILL";
				Paragraph pForm3			=	new Paragraph(reportName ,FontFactory.getFont("Calibri",10,Font.BOLD,Color.BLACK));
				pForm3.setAlignment(Paragraph.ALIGN_CENTER);
				document.add(pForm3);
				document.add(new Paragraph("\n"));
				
				float[] widths={0.50f,0.50f};
				PdfPTable table = new PdfPTable(widths);
				table.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table.setWidthPercentage(100);
				
				PdfPCell a1 =	new PdfPCell(new Paragraph("Patient ID	: "+patientId ,FontFactory.getFont("Calibri",12,Font.NORMAL,Color.BLACK)));
				PdfPCell a2 =	new PdfPCell(new Paragraph("Bill No		: "+receiptId ,FontFactory.getFont("Calibri",12,Font.NORMAL,Color.BLACK)));
				table.addCell(a1);
				table.addCell(a2);
				
				PdfPCell b1 =	new PdfPCell(new Paragraph("Patient Name: "+patientName ,FontFactory.getFont("Calibri",12,Font.NORMAL,Color.BLACK)));
				PdfPCell b2 =	new PdfPCell(new Paragraph("Date        : "+sdf.format(date) ,FontFactory.getFont("Calibri",12,Font.NORMAL,Color.BLACK)));
				table.addCell(b1);
				table.addCell(b2);
				
				PdfPCell c1 =	new PdfPCell(new Paragraph("Doctor Name :  "+consultantName ,FontFactory.getFont("Calibri",12,Font.NORMAL,Color.BLACK)));
				PdfPCell c2 =	new PdfPCell(new Paragraph(AgeOrGender,FontFactory.getFont("Calibri",12,Font.NORMAL,Color.BLACK)));
				table.addCell(c1);
				table.addCell(c2);
				
				document.add(table);
				document.add(new Paragraph("\n"));
				
				float[] widths1={0.10f,0.45f,0.10f,0.25f,0.25f,0.08f,0.20f,0.25f};
				PdfPTable table1 = new PdfPTable(widths1);
				table1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table1.setWidthPercentage(100);
				PdfPCell  e0 = new PdfPCell(new Paragraph("S.No" ,FontFactory.getFont("Calibri",10,Font.BOLD,Color.BLACK)));
				PdfPCell  e1 = new PdfPCell(new Paragraph("DESCRIPTION" ,FontFactory.getFont("Calibri",10,Font.BOLD,Color.BLACK)));
				PdfPCell  e2 = new PdfPCell(new Paragraph("SCH" ,FontFactory.getFont("Calibri",10,Font.BOLD,Color.BLACK)));
				PdfPCell  e3 = new PdfPCell(new Paragraph("Batch No" ,FontFactory.getFont("Calibri",10,Font.BOLD,Color.BLACK)));
				PdfPCell  e4 = new PdfPCell(new Paragraph("Exp. Date" ,FontFactory.getFont("Calibri",10,Font.BOLD,Color.BLACK)));
				PdfPCell  e5 = new PdfPCell(new Paragraph("Qty" ,FontFactory.getFont("Calibri",10,Font.BOLD,Color.BLACK)));
				PdfPCell  e6 = new PdfPCell(new Paragraph("Unit Price" ,FontFactory.getFont("Calibri",10,Font.BOLD,Color.BLACK)));
				PdfPCell  e7 = new PdfPCell(new Paragraph("Total" ,FontFactory.getFont("Calibri",10,Font.BOLD,Color.BLACK)));
				e0.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				e1.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				e2.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				e3.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				e4.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				e5.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				e6.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				e7.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				table1.addCell(e0);
				table1.addCell(e1);
				table1.addCell(e2);
				table1.addCell(e3);
				table1.addCell(e4);
				table1.addCell(e5);
				table1.addCell(e6);
				table1.addCell(e7);
				int sNo=0,qty=0;
				double mrp = 0.0,total=0.0,discAmnt=0.00,grandTotal = 0.0;
				Date expDate = null;
				String matDesc = "",batchNo = "";
				if(pharmacyReturnList!=null && pharmacyReturnList.size()>0){
					for (PharmacyStockIssueItemTbl pharmacy : pharmacyReturnList) {
						sNo = sNo+1;
						PdfPCell  e10 = new PdfPCell(new Paragraph(""+sNo ,FontFactory.getFont("Calibri",10,Font.NORMAL,Color.BLACK)));
						matDesc = "";
						if(pharmacy.getMsMatServiceHeaderSpTbl()!=null){
							matDesc = pharmacy.getMsMatServiceHeaderSpTbl().getMaterialDesc();
						}
						PdfPCell  e11 = new PdfPCell(new Paragraph(matDesc ,FontFactory.getFont("Calibri",10,Font.NORMAL,Color.BLACK)));
						//SCH
						PdfPCell  e12 = new PdfPCell(new Paragraph("" ,FontFactory.getFont("Calibri",10,Font.NORMAL,Color.BLACK)));
						batchNo = "";
						if(pharmacy.getBatchNo()!=null){
							batchNo =  pharmacy.getBatchNo();
						}
						PdfPCell  e13 = new PdfPCell(new Paragraph(batchNo ,FontFactory.getFont("Calibri",10,Font.NORMAL,Color.BLACK)));
						if(pharmacy.getExpDate()!=null){
							expDate =  pharmacy.getExpDate();
						}
						PdfPCell  e14 = new PdfPCell(new Paragraph(sdf.format(expDate) ,FontFactory.getFont("Calibri",10,Font.NORMAL,Color.BLACK)));
						qty = 0;
						mrp = 0;
						if(pharmacy.getConfirmQuantity()!=null && pharmacy.getReturnQuantity()!=null){
							qty = pharmacy.getConfirmQuantity()-pharmacy.getReturnQuantity();
						}else{
							qty = pharmacy.getConfirmQuantity();
						}
						PdfPCell  e15 = new PdfPCell(new Paragraph(""+qty ,FontFactory.getFont("Calibri",10,Font.NORMAL,Color.BLACK)));
						if(pharmacy.getMrp()!=null){
							mrp	= pharmacy.getMrp();
						}
						PdfPCell  e16 = new PdfPCell(new Paragraph(""+mrp ,FontFactory.getFont("Calibri",10,Font.NORMAL,Color.BLACK)));
						
						total 		= 	qty*mrp;
						grandTotal	=	grandTotal + total;
						PdfPCell  e17 = new PdfPCell(new Paragraph(""+df.format(total) ,FontFactory.getFont("Calibri",10,Font.NORMAL,Color.BLACK)));
						
						if(pharmacy.getReturnQuantity()!=null){
							if(pharmacy.getDiscPer()!=null){
								discAmnt	=	discAmnt + (Math.round(total*(pharmacy.getDiscPer()/100) * 100.0)/100.0);
							}
						}else{
							if(pharmacy.getDiscAmt()!=null){
								discAmnt	=	discAmnt + pharmacy.getDiscAmt();
							}
						}
						e10.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						e11.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						e12.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						e13.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						e14.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						e15.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						e16.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						e17.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						table1.addCell(e10);
						table1.addCell(e11);
						table1.addCell(e12);
						table1.addCell(e13);
						table1.addCell(e14);
						table1.addCell(e15);
						table1.addCell(e16);
						table1.addCell(e17);
						
					}
				}
				document.add(table1);
				
				
				float[] widths2 = {0.55f,0.30f,0.15f};
				PdfPTable table2 = new PdfPTable(widths2);        
				table2.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table2.setWidthPercentage(100);
				
				PdfPCell  f1  = new PdfPCell(new Paragraph("",FontFactory.getFont("Calibri",12,Font.NORMAL,Color.BLACK)));
				PdfPCell  f2  = new PdfPCell(new Paragraph("Total Amount",FontFactory.getFont("Calibri",12,Font.BOLD,Color.BLACK)));
				PdfPCell  f3  = new PdfPCell(new Paragraph(""+df.format(grandTotal),FontFactory.getFont("Calibri",12,Font.BOLD,Color.BLACK)));
				f3.disableBorderSide(Rectangle.BOX);
				f2.disableBorderSide(Rectangle.BOX);
				f1.disableBorderSide(Rectangle.BOX);
				table2.addCell(f1);
				table2.addCell(f2);
				table2.addCell(f3);
			
				PdfPCell  g1  = new PdfPCell(new Paragraph("",FontFactory.getFont("Calibri",12,Font.NORMAL,Color.BLACK)));
				PdfPCell  g2  = new PdfPCell(new Paragraph("Discount",FontFactory.getFont("Calibri",12,Font.BOLD,Color.BLACK)));
				PdfPCell  g3  = new PdfPCell(new Paragraph(""+df.format(discAmnt),FontFactory.getFont("Calibri",12,Font.BOLD,Color.BLACK)));
				g3.disableBorderSide(Rectangle.BOX);
				g2.disableBorderSide(Rectangle.BOX);
				g1.disableBorderSide(Rectangle.BOX);
				table2.addCell(g1);
				table2.addCell(g2);
				table2.addCell(g3);
				
				PdfPCell  h1  = new PdfPCell(new Paragraph("",FontFactory.getFont("Calibri",12,Font.NORMAL,Color.BLACK)));
				PdfPCell  h2  = new PdfPCell(new Paragraph("Net Amount",FontFactory.getFont("Calibri",12,Font.BOLD,Color.BLACK)));
				PdfPCell  h3  = new PdfPCell(new Paragraph(""+df.format(Math.round(grandTotal-discAmnt)),FontFactory.getFont("Calibri",12,Font.BOLD,Color.BLACK)));
				h3.disableBorderSide(Rectangle.BOX);
				h2.disableBorderSide(Rectangle.BOX);
				h1.disableBorderSide(Rectangle.BOX);
				table2.addCell(h1);
				table2.addCell(h2);
				table2.addCell(h3);
				document.add(table2);
				
				document.add(new Paragraph("\n"));
				Paragraph i1 =new  Paragraph("Received with Thanks From "+patientName+" an amount of Rs "+df.format(Math.round(grandTotal-discAmnt))+" /-",FontFactory.getFont("Calibri",12,Font.NORMAL,Color.BLACK));
				document.add(i1);
				
				float[] widths3 = {100};
				PdfPTable table3 = new PdfPTable(widths3);
				table3.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table3.setWidthPercentage(100);
				PdfPCell j3 = new PdfPCell(new  Paragraph(""+genBy,FontFactory.getFont("Calibri",12,Font.NORMAL,Color.BLACK)));
				j3.disableBorderSide(Rectangle.BOX);
				j3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				table3.addCell(j3);
				document.add(table3);
				
				document.add(new Paragraph("\n"));
				Paragraph para1 =new  Paragraph("Price inclusive of Surcharge & Taxes. Goods once sold will not be taken back.",FontFactory.getFont("Calibri",10,Font.NORMAL,Color.BLACK));
				para1.setAlignment(Paragraph.ALIGN_LEFT);
				document.add(para1);
				Paragraph para2 =new  Paragraph("Please consult with Physician before use.",FontFactory.getFont("Calibri",10,Font.NORMAL,Color.BLACK));
				para2.setAlignment(Paragraph.ALIGN_LEFT);
				document.add(para2);
				document.add(new Paragraph("\n"));
				Paragraph para3 =new  Paragraph("Thank you for choosing "+util.getHospitals()+".",FontFactory.getFont("Calibri",10,Font.NORMAL,Color.BLACK));
				para3.setAlignment(Paragraph.ALIGN_CENTER);
				document.add(para3);
				
				document.close();
			}catch(Exception e){
				session.getTransaction().rollback();
				util.printStackTraceMessage(e);
				log.equals(e);
			}finally{
				if(session.isOpen()){
					session.close();
				}
			}
			return receiptId;
		}
		
		public EntityWithPageCount searchReturnBill(Date fromDate,Date toDate,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
			
			SimpleDateFormat sdf							=	new SimpleDateFormat(util.getDateFormat());		
			long serverTime 								=	System.currentTimeMillis(); // Get current server time.
			java.util.Date resultdate 						=	new java.util.Date(serverTime);
			List<Object[]> screeningList 	= 	null;
			int listSize									=	0;
			Date   tDate 									= 	null;
			
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				Calendar cal2					=	Calendar.getInstance();
				cal2.setTime(toDate);
				cal2.add(Calendar.DAY_OF_YEAR, 1);
				tDate=cal2.getTime();
			}
			
			Session session  	=	HibernateUtil.getSessionFactory().openSession();
			try{			
				session.beginTransaction();			
				StringBuffer queryBuf			=	new StringBuffer("select r.invoiceNo,r.patientDetailsTbl.patientId," +
						"concat(r.patientDetailsTbl.firstName,concat(' ',r.patientDetailsTbl.lastName))," +
						"r.pharStockIssueHeaderTbl.netAmt,r.returnedAmount,r.pharStockIssueHeaderTbl.generatedDate,r.generatedDate,r.returnedId from ReturnedServiceDrugsHeaderTbl r  ");
				
				if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
					queryBuf.append(" where r.generatedDate >= '"+sdf.format(fromDate)+"' and r.generatedDate < '"+sdf.format(tDate)+"'");
				}else{
					queryBuf.append(" where ("+util.getDateFunction()+"(r.generatedDate) >= '"+sdf.format(resultdate)+"') ");
				}
				if(searchString!=null && !searchString.equals("")){
					double netAmt = 0.0;
					try{
						netAmt = Double.parseDouble(searchString);
					}catch(Exception exception){
						System.out.println(exception.getMessage());
					}
					if(netAmt>0.0){
						if(searchString!=null && !searchString.equals("")){
							queryBuf.append(" and ((r.pharStockIssueHeaderTbl.netAmt='"+netAmt+"') or (UPPER(r.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(r.patientDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(r.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(r.invoiceNo) like '%"+searchString+"%') ) ");
						}
					}else{
						if(searchString!=null && !searchString.equals("") && ("0.0".equalsIgnoreCase(searchString) || "0".equalsIgnoreCase(searchString))){
							queryBuf.append(" and ((r.pharStockIssueHeaderTbl.netAmt='0.0') or (UPPER(r.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(r.patientDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(r.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(r.invoiceNo) like '%"+searchString+"%') ) ");
						}else{
							queryBuf.append(" and ((r.pharStockIssueHeaderTbl.netAmt='') or (UPPER(r.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(r.patientDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(r.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(r.invoiceNo) like '%"+searchString+"%') ) ");
						}
					}
					
				}
				
				switch(sortColumn) {
					case 0:
						String sortD=sortDirection.equals("asc") ? "desc" : "asc";
						queryBuf.append(" order by r.invoiceNo "+sortD+"");
						break;
					case 1:
						queryBuf.append(" order by r.patientDetailsTbl.patientId "+sortDirection+"");
						break;	
					case 2:
						queryBuf.append(" order by r.patientDetailsTbl.firstName "+sortDirection+"");
						break;
					case 3:
						queryBuf.append(" order by r.pharStockIssueHeaderTbl.netAmt "+sortDirection+"");
						break;
					case 4:
						queryBuf.append(" order by r.returnedAmount "+sortDirection+"");
						break;
					case 5:
						queryBuf.append(" order by r.pharStockIssueHeaderTbl.generatedDate "+sortDirection+"");
						break;
					case 6:
						queryBuf.append(" order by r.generatedDate "+sortDirection+"");
						break;
					case 7:
						queryBuf.append(" order by r.returnedId "+sortDirection+"");
						break;
				}
				
				StringBuffer queryBuf1  		= 	new StringBuffer("select count(r.returnedId) from ReturnedServiceDrugsHeaderTbl r");
				if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
					queryBuf1.append(" where r.generatedDate >= '"+sdf.format(fromDate)+"' and r.generatedDate < '"+sdf.format(tDate)+"'");
				}else{
					queryBuf1.append(" where ("+util.getDateFunction()+"(r.generatedDate) = '"+sdf.format(resultdate)+"') ");
				}
				if(searchString!=null && !searchString.equals("")){
					double netAmt = 0.0;
					try{
						netAmt = Double.parseDouble(searchString);
					}catch(Exception exception){
						System.out.println(exception.getMessage());
					}
					if(netAmt>0.0){
						if(searchString!=null && !searchString.equals("")){
							queryBuf.append(" and ((r.pharStockIssueHeaderTbl.netAmt='"+netAmt+"') or (UPPER(r.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(r.patientDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(r.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(r.invoiceNo) like '%"+searchString+"%') ) ");
						}
					}else{
						if(searchString!=null && !searchString.equals("") && ("0.0".equalsIgnoreCase(searchString) || "0".equalsIgnoreCase(searchString))){
							queryBuf.append(" and ((r.pharStockIssueHeaderTbl.netAmt='0.0') or (UPPER(r.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(r.patientDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(r.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(r.invoiceNo) like '%"+searchString+"%') ) ");
						}else{
							queryBuf.append(" and ((r.pharStockIssueHeaderTbl.netAmt='') or (UPPER(r.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(r.patientDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(r.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(r.invoiceNo) like '%"+searchString+"%') ) ");
						}
					}
					
				}
				
				Long size				=   (Long)session.createQuery(queryBuf1.toString()).uniqueResult();
				if(size!=null){
					listSize			=	size.intValue();
				}
				Query qry = session.createQuery(queryBuf.toString()).setMaxResults(pageSize);
				qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
				screeningList = (List<Object[]>) qry.list();
				session.getTransaction().commit();
			} catch(Exception e) { 
				session.getTransaction().rollback();
				util.printStackTraceMessage(e);
				log.error(e);
			}finally{
				if(session.isOpen()){
					session.close();
				}
			}
			return new EntityWithPageCount(screeningList, listSize);
		}
		
		public boolean checkMedicalDischargeStatus(String episodeId) {
			String dischargeId = "";
			boolean flag = false;
			Session session = null;
			try{
				if(episodeId!=null && !episodeId.equals("")){
					session = HibernateUtil.getSessionFactory().getCurrentSession();			
					session.beginTransaction();
					dischargeId =	(String)session.createQuery("select dischargeId from MedicalDischargeDetailsTbl where episodeDetailsTbl.episodeId='"+episodeId+"' and cancelFlag='0' ").uniqueResult();
					session.getTransaction().commit();
				}
				if(dischargeId!=null && !dischargeId.equals("")){
					flag = true;
				}
			} catch (JsonIOException e) {
				util.printStackTraceMessage(e);
				log.error(e);
			}finally{
				if(session.isOpen()){
					session.close();
				}
			}
			return flag;
		}
		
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
		
		public ArrayList<PaymentDetailsTbl> getServiceAliasListByCorporateWiseForOutStanding(ArrayList<PaymentDetailsTbl> serList,String customerSpCode) {
			Session session = null;
			ArrayList<String> materialIdsList = new ArrayList<String>();
			try {
				session = HibernateUtil.getSessionFactory().openSession();
				session.beginTransaction();
				if(serList!=null){
					for (PaymentDetailsTbl payServ : serList) {
						materialIdsList.add(payServ.getMaterialServiceId());
					}
					List<Object[]> objsList = session.createQuery("select msMatServiceHeaderSpTbl.materialServiceSpId,serviceAliasName from PayerWiseServicesTbl where msMatServiceHeaderSpTbl.materialServiceSpId in (:serviceIds) and msCustomerSpTbl.customerSpCode='"+customerSpCode+"' ").setParameterList("serviceIds", materialIdsList).list();
					if(objsList!=null){
						for (Object[] objs : objsList) {
							if(objs[0]!=null && objs[1]!=null){
								for (PaymentDetailsTbl payServ : serList) {
									if(objs[0].toString().equalsIgnoreCase(payServ.getMaterialServiceId())){
										payServ.setSerName(objs[1].toString());
									}
								}
							}
							
						}
					}
				}
				session.getTransaction().commit();
			} catch (Exception e) {
				
			}finally {
				if (session!=null && session.isOpen()) {
					session.close();
				}
			}
			return serList;
		}
		public ArrayList<MultiModePaymentDetailsTbl> getPaymentListBasedOnAuthHeadId(String receiptId) {
			ArrayList<MultiModePaymentDetailsTbl> list		=	new ArrayList();
			Session session 	=	HibernateUtil.getSessionFactory().openSession();
			try {
				session.beginTransaction();
				String sql 						=	"from MultiModePaymentDetailsTbl m where m.paymentDetailsTbl.authorizeHeaderTbl.authorizeHeaderId='"+receiptId+"'";
				list							=	(ArrayList<MultiModePaymentDetailsTbl>)session.createQuery(sql).list();
				session.getTransaction().commit();
			}catch(Exception e){
				util.printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
			}
			finally{
				 if(session.isOpen()){session.close();}
			}
			return list;
		}
		//varsini start
		public String reprintForIPDPharmacyBilling(String patientId,String stockIssueId,String episodeId,ArrayList itemList,Date dispensedDate,String dispensedBy,Integer printCount,String path,String username,String authId,String receiptId,String genBy){
					Session session  = HibernateUtil.getSessionFactory().openSession();
					ArrayList<PharmacyStockIssueItemTbl> pharmacyStockIssueList = null;
					SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
					DecimalFormat df = new DecimalFormat("#0.00");
					Random random = new Random();
					int random4Digits = random.nextInt(9000)+1000;
					try{
						String patientName = "",prescribedBy = "";
						Date date = null;
						Date age2=null;
						String age="";
						String gender="";
						int deptId2					= 0;
						byte[] barcode1;
			            String barCodeConvert =null;
						if(dispensedBy!=null){
						}
						session.beginTransaction();
						if(authId!=null && !authId.equals("")){
							pharmacyStockIssueList = (ArrayList<PharmacyStockIssueItemTbl>) session.createQuery("from PharmacyStockIssueItemTbl p where p.pharStockIssueHeaderTbl.authorizeHeaderTbl.authorizeHeaderId='"+authId+"'").list();
						}else{
							pharmacyStockIssueList = (ArrayList<PharmacyStockIssueItemTbl>) session.createQuery("from PharmacyStockIssueItemTbl p where p.pharStockIssueHeaderTbl.paymentDetailsTbl.receiptId='"+receiptId+"'").list();
							if(pharmacyStockIssueList==null || pharmacyStockIssueList.size()==0){
								pharmacyStockIssueList = (ArrayList<PharmacyStockIssueItemTbl>) session.createQuery("from PharmacyStockIssueItemTbl p where p.pharStockIssueHeaderTbl.invoiceRefNo='"+receiptId+"DR'").list();
							}
						}
						
						if(pharmacyStockIssueList!=null && pharmacyStockIssueList.size()>0){
							for (int i = 0; i < pharmacyStockIssueList.size(); i++) {
								PharmacyStockIssueItemTbl pharmacy = pharmacyStockIssueList.get(i);
								if(pharmacy.getPharStockIssueHeaderTbl()!=null && pharmacy.getPharStockIssueHeaderTbl().getPatientDetailsTbl()!=null){
									patientId = pharmacy.getPharStockIssueHeaderTbl().getPatientDetailsTbl().getPatientId();
									patientName = util.getPatientFullName(pharmacy.getPharStockIssueHeaderTbl().getPatientDetailsTbl());
								}
								if(pharmacy.getPharStockIssueHeaderTbl()!=null){
									episodeId=pharmacy.getPharStockIssueHeaderTbl().getEpisodeDetailsTbl().getEpisodeId();
									prescribedBy = pharmacy.getPharStockIssueHeaderTbl().getPrescribedBy();
									date = pharmacy.getPharStockIssueHeaderTbl().getGeneratedTime();
								}
								if(pharmacy.getPharStockIssueHeaderTbl()!=null && pharmacy.getPharStockIssueHeaderTbl().getPatientDetailsTbl().getDob()!=null){
									age2 = pharmacy.getPharStockIssueHeaderTbl().getPatientDetailsTbl().getDob();
									
									age=new SimpleDateFormat(util.getDateFormat()).format(age2);
									age=util.convertDatetoAge(age);
								}
								if(pharmacy.getPharStockIssueHeaderTbl()!=null && pharmacy.getPharStockIssueHeaderTbl().getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()!=null){
									gender = pharmacy.getPharStockIssueHeaderTbl().getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc();
								}
								break;
							}
						}
						String AgeOrGender="";
						
						if(age.equals(""))
						{
							AgeOrGender=AgeOrGender+""+gender;
						}else{
						AgeOrGender=AgeOrGender+""+age+"/"+gender;
						}
						updatePrintCount(stockIssueId,printCount+1);
						//pdf code
						com.lowagie.text.Document document 		=	 new com.lowagie.text.Document(PageSize.A4, 50, 50, 30, 30);
						String str 				=	 path;
						str 					=	 str+"/Prints/Pharmacy"+random4Digits+stockIssueId+".pdf";
						PdfWriter.getInstance(document,new FileOutputStream(str));
						document.open();
						
						//Added for barcode by srikar
						 //barcode start here 
			          float[] widthBar={1f};
			                  PdfPTable tableBar = new PdfPTable(widthBar);
			                  tableBar.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			                  tableBar.setWidthPercentage(100);
								EpisodeDetailsTbl episodeDetailsTbl =(EpisodeDetailsTbl)util.getObjectWithTwoConditions("EpisodeDetailsTbl", "episodeId", episodeId, "patientDetailsTbl.patientId", patientId);
								if(episodeDetailsTbl!=null){
									 if(deptId2!=0){
						      				deptId2=episodeDetailsTbl.getMasterDepartmentTbl().getDeptId();
						      				}
								}
			                  if(episodeDetailsTbl.getPatientDetailsTbl().getBarcode()!=null && !episodeDetailsTbl.getPatientDetailsTbl().getBarcode().equals("")){			
			      				 barcode1=Base64.encodeBase64(episodeDetailsTbl.getPatientDetailsTbl().getBarcode());
			                       barCodeConvert = new String(barcode1); 
			      			
			                   byte[] imgCodeDecode = Base64.decodeBase64(barCodeConvert.getBytes()); 
			                  Image barCodeImage =Image.getInstance(imgCodeDecode);
			                  barCodeImage.scaleToFit(150, 100);
			                  PdfPCell  tableBar1  =new PdfPCell(barCodeImage);
			                  tableBar1.setFixedHeight(25);
			  				tableBar1.setPaddingTop(2);
			  				tableBar1.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			  				tableBar1.disableBorderSide(Rectangle.BOX);
			  				tableBar.addCell(tableBar1);
			                  PdfPCell  tableBar2  =new PdfPCell(new Paragraph(patientId,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			                 tableBar2.disableBorderSide(Rectangle.BOX);
			  				tableBar2.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			  				tableBar2.setPaddingTop(0);
			  				tableBar2.setPaddingRight(60);
			  				tableBar.addCell(tableBar2);
			  				 }
			              //barcode end here
						
						// logo and address by Rahiman 
			 float[] widthsH={1f};
       	        PdfPTable tableH = new PdfPTable(widthsH);
       	        tableH.getDefaultCell().setBorder(Rectangle.BOX);
       	        tableH.setWidthPercentage(105);
	    	Image qrimgH;
	    	int dept=1525;
		 	if(deptId2 == dept ) {    
		 		qrimgH = Image.getInstance(path+"/images/Print_logos/logoAndAddress.png");
            }else{
            	qrimgH = Image.getInstance(path+"/images/Print_logos/logoAndAddress.png");
	 	    }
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
						
						Paragraph pa13 = new Paragraph(util.getPhoneNo(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
						pa13.setAlignment(Element.ALIGN_CENTER);
						
						PdfPCell n1M1 	= 	new PdfPCell();
						n1M1.setBorder(PdfPCell.NO_BORDER);
						n1M1.addElement(pa);	
						n1M1.addElement(pa11);	
						n1M1.addElement(pa12);
						n1M1.addElement(pa13);
						//tableH.addCell(n1M1);
						PdfPCell n11HHImg1 = new PdfPCell();
				    	n11HHImg1.setBorder(PdfPCell.NO_BORDER);
						tableH.addCell(n11HHImg1);
					    document.add(tableH);
						document.add(new Paragraph("\n"));
						
					    String reportName	=	"Tax Invoice";
						Paragraph pForm3			=	new Paragraph(reportName ,FontFactory.getFont("Calibri",12,Font.BOLD,Color.BLACK));
						pForm3.setAlignment(Paragraph.ALIGN_CENTER);
						String reportName1	=	"PHARMACY BILL";
						Paragraph pForm1			=	new Paragraph(reportName1 ,FontFactory.getFont("Calibri",9,Font.BOLD,Color.BLACK));
						pForm1.setAlignment(Paragraph.ALIGN_CENTER);
						document.add(pForm3);
						document.add(pForm1);
						document.add(tableBar);
						document.add(new Paragraph("\n"));
						String	netAmtVal	=	"";
						
							netAmtVal="0.00";
						
						float[] widths={0.28f,0.35f,0.25f,0.35f};
						PdfPTable table = new PdfPTable(widths);
						table.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
						table.setWidthPercentage(100);
						PdfPCell a1 =	new PdfPCell(new Paragraph("Patient ID :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
						PdfPCell a2 =	new PdfPCell(new Paragraph(""+patientId,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
						PdfPCell a3 =	new PdfPCell(new Paragraph("Bill No :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
						PdfPCell a4 =	new PdfPCell();
						if(authId!=null && !authId.equals("")){
							a4	=new PdfPCell(new Paragraph(""+authId,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
						}else{
							a4	=new PdfPCell(new Paragraph(""+receiptId,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));	
						}
						table.addCell(a1);
						table.addCell(a2);
						table.addCell(a3);
						table.addCell(a4);
						
						PdfPCell b1 =	new PdfPCell(new  Paragraph("Patient Name :",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
						PdfPCell b2 =	new PdfPCell(new  Paragraph(""+patientName,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
						PdfPCell kk1 =	new PdfPCell(new  Paragraph("Age/Gender :",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
						PdfPCell kk2 =	new PdfPCell(new  Paragraph(""+AgeOrGender,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
						table.addCell(b1);
						table.addCell(b2);
						table.addCell(kk1);
						table.addCell(kk2);
						
						PdfPCell v1 =	new PdfPCell(new  Paragraph("Doctor Name :",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
						PdfPCell v2 =	new PdfPCell(new  Paragraph(""+prescribedBy,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
						PdfPCell c1 =	new PdfPCell(new  Paragraph("Date&Time ",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
						PdfPCell c2 =	new PdfPCell(new  Paragraph(""+sdf.format(date),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
						table.addCell(v1);
						table.addCell(v2);
						table.addCell(c1);
						table.addCell(c2);
						
						PdfPCell  c11 =	new PdfPCell(new  Paragraph("DL No ",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));

						PdfPCell  c21 =	new PdfPCell(new  Paragraph("TS/HYD/2023-100214",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));

						PdfPCell  c31 =	new PdfPCell(new  Paragraph("GSTIN ",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));

						PdfPCell  c41 =	new PdfPCell(new  Paragraph("36AAJCV1075C1ZG",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));

					
						table.addCell(c11);
						table.addCell(c21);
						table.addCell(c31);
						table.addCell(c41);
						
						document.add(table);
						document.add(new Paragraph("\n"));
						
						float[] widths1={0.03f,0.08f,0.04f,0.04f,0.06f,0.06f,0.03f,0.04f,0.06f,0.05f,0.06f,0.04f,0.05f,0.05f,0.06f};
						PdfPTable table1 = new PdfPTable(widths1);
						table1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
						table1.setWidthPercentage(100);
						float[] emptyWidths={0.03f,0.08f,0.04f,0.04f,0.06f,0.06f,0.03f,0.04f,0.11f,0.10f,0.10f,0.06f};
						PdfPTable tableEmpty = new PdfPTable(emptyWidths);
						tableEmpty.setWidthPercentage(100);
						PdfPCell  e0 = new PdfPCell(new Paragraph("S.No" ,FontFactory.getFont("Calibri",7,Font.BOLD,Color.BLACK)));
						PdfPCell  e1 = new PdfPCell(new Paragraph("DESCRIPTION" ,FontFactory.getFont("Calibri",7,Font.BOLD,Color.BLACK)));
						PdfPCell  e2 = new PdfPCell(new Paragraph("HSN Code" ,FontFactory.getFont("Calibri",7,Font.BOLD,Color.BLACK)));
						PdfPCell  e3 = new PdfPCell(new Paragraph("SCH" ,FontFactory.getFont("Calibri",7,Font.BOLD,Color.BLACK)));
						PdfPCell  e4 = new PdfPCell(new Paragraph("Batch No" ,FontFactory.getFont("Calibri",7,Font.BOLD,Color.BLACK)));
						PdfPCell  e5 = new PdfPCell(new Paragraph("Exp.Date" ,FontFactory.getFont("Calibri",7,Font.BOLD,Color.BLACK)));
						PdfPCell  e6 = new PdfPCell(new Paragraph("Qty" ,FontFactory.getFont("Calibri",7,Font.BOLD,Color.BLACK)));
						PdfPCell  e7 = new PdfPCell(new Paragraph("Unit Price" ,FontFactory.getFont("Calibri",7,Font.BOLD,Color.BLACK)));
						PdfPCell  e8 = new PdfPCell(new Paragraph("(%)" ,FontFactory.getFont("Calibri",7,Font.BOLD,Color.BLACK)));
						PdfPCell  e9 = new PdfPCell(new Paragraph("Amt" ,FontFactory.getFont("Calibri",7,Font.BOLD,Color.BLACK)));
						PdfPCell  e10 = new PdfPCell(new Paragraph("(%)" ,FontFactory.getFont("Calibri",7,Font.BOLD,Color.BLACK)));
						PdfPCell  e11 = new PdfPCell(new Paragraph("Amt" ,FontFactory.getFont("Calibri",7,Font.BOLD,Color.BLACK)));
						PdfPCell  e12 = new PdfPCell(new Paragraph("(%)" ,FontFactory.getFont("Calibri",7,Font.BOLD,Color.BLACK)));
						PdfPCell  e13 = new PdfPCell(new Paragraph("Amt" ,FontFactory.getFont("Calibri",7,Font.BOLD,Color.BLACK)));
						PdfPCell  e14 = new PdfPCell(new Paragraph("Total" ,FontFactory.getFont("Calibri",7,Font.BOLD,Color.BLACK)));
						e0.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						e1.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						e2.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						e3.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						e4.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						e5.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						e6.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						e7.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						e8.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						e9.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						e10.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						e11.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						e12.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						e13.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						e14.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						
						e0.disableBorderSide(Rectangle.TOP);
						e1.disableBorderSide(Rectangle.TOP);
						e2.disableBorderSide(Rectangle.TOP);
						e3.disableBorderSide(Rectangle.TOP);
						e4.disableBorderSide(Rectangle.TOP);
						e5.disableBorderSide(Rectangle.TOP);
						e6.disableBorderSide(Rectangle.TOP);
						e7.disableBorderSide(Rectangle.TOP);
						e14.disableBorderSide(Rectangle.TOP);
						
						table1.addCell(e0);
						table1.addCell(e1);
						table1.addCell(e2);
						table1.addCell(e3);
						table1.addCell(e4);
						table1.addCell(e5);
						table1.addCell(e6);
						table1.addCell(e7);
						table1.addCell(e8);
						table1.addCell(e9);
						table1.addCell(e10);
						table1.addCell(e11);
						table1.addCell(e12);
						table1.addCell(e13);
						table1.addCell(e14);
						
						int sNo=0,qty=0;
						double mrp = 0.0,total=0.0,discAmnt=0.00,grandTotal = 0.0,rateTot=0.0,grandRateTot=0.0,grandSgstFinal=0.0,grandCgstFinal=0.0,grandIgstFinal=0.0;
						Date expDate = null;
						String matDesc = "",batchNo = "",hsnCode="";
						if(pharmacyStockIssueList!=null && pharmacyStockIssueList.size()>0){
							for (PharmacyStockIssueItemTbl pharmacy : pharmacyStockIssueList) {
								double cgstPer=0.0,cgstAmount=0.0,sgstPer=0.0,sgstAmount=0.0,igstPer=0.0,igstAmount=0.0,rate=0.0;
								sNo = sNo+1;
								PdfPCell  e15 = new PdfPCell(new Paragraph(""+sNo ,FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK)));
								matDesc = "";
								if(pharmacy.getMsMatServiceHeaderSpTbl()!=null){
									matDesc = pharmacy.getMsMatServiceHeaderSpTbl().getMaterialDesc();
								}
								PdfPCell  e16 = new PdfPCell(new Paragraph(matDesc ,FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK)));
								// HSN Code
								if(pharmacy.getMsMatServiceHeaderSpTbl()!=null && pharmacy.getMsMatServiceHeaderSpTbl().getHsnCode()!=null && !pharmacy.getMsMatServiceHeaderSpTbl().getHsnCode().equals("")){
									hsnCode = pharmacy.getMsMatServiceHeaderSpTbl().getHsnCode();
								}
								PdfPCell  e29 = new PdfPCell(new Paragraph(""+hsnCode ,FontFactory.getFont("Calibri",7,Font.NORMAL,Color.BLACK)));
								//SCH
								PdfPCell  e17 = new PdfPCell(new Paragraph("" ,FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK)));
								batchNo = "";
								if(pharmacy.getBatchNo()!=null){
									batchNo =  pharmacy.getBatchNo();
								}
								PdfPCell  e18 = new PdfPCell(new Paragraph(batchNo ,FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK)));
								if(pharmacy.getExpDate()!=null){
									expDate =  pharmacy.getExpDate();
								}
								PdfPCell  e19 = new PdfPCell(new Paragraph(sdf.format(expDate) ,FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK)));
								qty = 0;
								mrp = 0;
							
								if(pharmacy.getConfirmQuantity()!=null){
									qty = pharmacy.getConfirmQuantity();
								}
								PdfPCell  e20 = new PdfPCell(new Paragraph(""+qty ,FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK)));
								if(pharmacy.getMrp()!=null){
									mrp	= pharmacy.getMrp();
								}
								//rate
								if(pharmacy.getRateWiseAmt()!=null){
									rate = pharmacy.getRateWiseAmt();
								}
								rateTot = qty* rate;
								grandRateTot = grandRateTot+rateTot;
								
								total 		= 	qty*mrp;
								grandTotal	=	grandTotal + total;
								
								//rate
								PdfPCell  e22 = new PdfPCell(new Paragraph(""+df.format(total) ,FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK)));
								// CGST PERCENTAGE
								if(pharmacy.getCgstTaxId()!=null){
									cgstPer = pharmacy.getCgstTaxId().getTaxRate();
								}
								PdfPCell  e23 = new PdfPCell(new Paragraph(""+cgstPer ,FontFactory.getFont("Calibri",7,Font.NORMAL,Color.BLACK)));
								// SGST PERCENTAGE
								if(pharmacy.getSgstTaxId()!=null){
									sgstPer = pharmacy.getSgstTaxId().getTaxRate();
								}
								PdfPCell  e25 = new PdfPCell(new Paragraph(""+sgstPer ,FontFactory.getFont("Calibri",7,Font.NORMAL,Color.BLACK)));
								// IGST PERCENTAGE
								if(pharmacy.getIgstTaxId()!=null){
									igstPer = pharmacy.getIgstTaxId().getTaxRate();
								}
								PdfPCell  e27 = new PdfPCell(new Paragraph(""+igstPer ,FontFactory.getFont("Calibri",7,Font.NORMAL,Color.BLACK)));
								// CGST AMOUNT
								if(pharmacy.getCgstItemAmt()!=null){
									cgstAmount = pharmacy.getCgstItemAmt();
								}
								PdfPCell  e24 = new PdfPCell(new Paragraph(""+cgstAmount ,FontFactory.getFont("Calibri",7,Font.NORMAL,Color.BLACK)));
								// SGST AMOUNT
								if(pharmacy.getSgstItemAmt()!=null){
									sgstAmount = pharmacy.getSgstItemAmt();
								}
								PdfPCell  e26 = new PdfPCell(new Paragraph(""+sgstAmount ,FontFactory.getFont("Calibri",7,Font.NORMAL,Color.BLACK)));
								// IGST AMOUNT
								if(pharmacy.getIgstItemAmt()!=null){
									igstAmount = pharmacy.getIgstItemAmt();
								}
								grandSgstFinal = grandSgstFinal+sgstAmount;
								grandCgstFinal = grandCgstFinal+cgstAmount;
								grandIgstFinal = grandIgstFinal+igstAmount;
								
								PdfPCell  e28 = new PdfPCell(new Paragraph(""+igstAmount ,FontFactory.getFont("Calibri",7,Font.NORMAL,Color.BLACK)));
								
			                    PdfPCell  e21 = new PdfPCell(new Paragraph(""+mrp ,FontFactory.getFont("Calibri",7,Font.NORMAL,Color.BLACK)));
								
								if(pharmacy.getDiscAmt()!=null){
									discAmnt	=	discAmnt + pharmacy.getDiscAmt();
								}
								e15.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
								e16.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
								e29.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
								e17.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
								e18.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
								e19.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
								e20.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
								
								e22.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
								e23.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
								e24.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
								e25.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
								e26.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
								e27.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
								e28.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
								table1.addCell(e15);
								table1.addCell(e16);
								table1.addCell(e29);
								table1.addCell(e17);
								table1.addCell(e18);
								table1.addCell(e19);
								table1.addCell(e20);
								table1.addCell(e21);
								
								table1.addCell(e23);
								table1.addCell(e24);
								table1.addCell(e25);
								table1.addCell(e26);
								table1.addCell(e27);
								table1.addCell(e28);
								table1.addCell(e22);
							}
							PdfPCell  d1 = new PdfPCell(new Paragraph(" ",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
							PdfPCell  cg = new PdfPCell(new Paragraph("CGST",FontFactory.getFont("Calibri",7,Font.BOLD,Color.BLACK)));
							PdfPCell  sg = new PdfPCell(new Paragraph("SGST",FontFactory.getFont("Calibri",7,Font.BOLD,Color.BLACK)));
							PdfPCell  ig = new PdfPCell(new Paragraph("IGST",FontFactory.getFont("Calibri",7,Font.BOLD,Color.BLACK)));
							d1.disableBorderSide(Rectangle.BOTTOM);
							cg.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							sg.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							ig.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							tableEmpty.addCell(d1);
							tableEmpty.addCell(d1);
							tableEmpty.addCell(d1);
							tableEmpty.addCell(d1);
							tableEmpty.addCell(d1);
							tableEmpty.addCell(d1);
							tableEmpty.addCell(d1);
							tableEmpty.addCell(d1);
							tableEmpty.addCell(cg);
							tableEmpty.addCell(sg);
							tableEmpty.addCell(ig);
							tableEmpty.addCell(d1);
							
							document.add(tableEmpty);
						}
						document.add(table1);
						float[] widths2 = {0.55f,0.30f,0.15f};
						PdfPTable table2 = new PdfPTable(widths2);        
						table2.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
						table2.setWidthPercentage(100);
						
						PdfPTable table220 = new PdfPTable(widths2);        
						table220.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
						table220.setWidthPercentage(100);
						
						//subtotal
						PdfPCell  m11  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
						PdfPCell  m21  =new PdfPCell(new Paragraph("Sub Total",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
						PdfPCell  m31  =new PdfPCell(new Paragraph(""+df.format(grandTotal),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
						m31.disableBorderSide(Rectangle.BOX);
						m21.disableBorderSide(Rectangle.BOX);
						m11.disableBorderSide(Rectangle.BOX);
						table220.addCell(m11);
						table220.addCell(m21);
						table220.addCell(m31);
						
						//Discount
						PdfPCell  m111  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
						PdfPCell  m211  =new PdfPCell(new Paragraph("Discount",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
						PdfPCell  m311  =new PdfPCell(new Paragraph(""+df.format(discAmnt),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
						m311.disableBorderSide(Rectangle.BOX);
						m211.disableBorderSide(Rectangle.BOX);
						m111.disableBorderSide(Rectangle.BOX);
						table220.addCell(m111);
						table220.addCell(m211);
						table220.addCell(m311);
						
						//Total Bill Value
						PdfPCell  m1111  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
						PdfPCell  m2111  =new PdfPCell(new Paragraph("Tot Bill Value",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
						PdfPCell  m3111  =new PdfPCell(new Paragraph(""+df.format(Math.round(grandTotal-discAmnt)),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
						m3111.disableBorderSide(Rectangle.BOX);
						m2111.disableBorderSide(Rectangle.BOX);
						m1111.disableBorderSide(Rectangle.BOX);
						table220.addCell(m1111);
						table220.addCell(m2111);
						table220.addCell(m3111);
						
						document.add(table220);
						document.add(new Paragraph("_________________________________________________________________________"));
						document.add(new Paragraph("\n"));
						
						PdfPCell  f1  = new PdfPCell(new Paragraph("",FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
						PdfPCell  f2  = new PdfPCell(new Paragraph("Net Amount",FontFactory.getFont("Calibri",9,Font.BOLD,Color.BLACK)));
						PdfPCell  f3  = new PdfPCell(new Paragraph(""+df.format(grandTotal-grandIgstFinal-grandCgstFinal-grandSgstFinal-discAmnt),FontFactory.getFont("Calibri",9,Font.BOLD,Color.BLACK)));
						f3.disableBorderSide(Rectangle.BOX);
						f2.disableBorderSide(Rectangle.BOX);
						f1.disableBorderSide(Rectangle.BOX);
						table2.addCell(f1);
						table2.addCell(f2);
						table2.addCell(f3);
						if(authId!=null && !authId.equals("")){
						PdfPCell p1  =new PdfPCell(new Paragraph("",FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
						PdfPCell p2  =new PdfPCell(new Paragraph("Receipt",FontFactory.getFont("Calibri",9,Font.BOLD,Color.BLACK)));
						PdfPCell p3  =new PdfPCell(new Paragraph(""+df.format(Double.parseDouble(netAmtVal)),FontFactory.getFont("Calibri",9,Font.BOLD,Color.BLACK)));
						p3.disableBorderSide(Rectangle.BOX);
						p2.disableBorderSide(Rectangle.BOX);
						p1.disableBorderSide(Rectangle.BOX);
						table2.addCell(p1);
						table2.addCell(p2);
						table2.addCell(p3);


						PdfPCell  q1 =new PdfPCell(new Paragraph("",FontFactory.getFont("Calibri",9,Font.BOLD,Color.BLACK)));
						PdfPCell  q2 =new PdfPCell(new Paragraph("Bill Outstanding",FontFactory.getFont("Calibri",9,Font.BOLD,Color.BLACK)));
						PdfPCell  q3 =new PdfPCell(new Paragraph(""+df.format(Math.round(grandTotal-discAmnt-(Double.parseDouble(netAmtVal)))),FontFactory.getFont("Calibri",9,Font.BOLD,Color.BLACK)));
						q3.disableBorderSide(Rectangle.BOX);
						q2.disableBorderSide(Rectangle.BOX);
						q1.disableBorderSide(Rectangle.BOX);
						table2.addCell(q1);
						table2.addCell(q2);
						table2.addCell(q3);
						}
						//sgsttot
						PdfPCell  f10  = new PdfPCell(new Paragraph("",FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
						PdfPCell  f20  = new PdfPCell(new Paragraph("CGST Amount",FontFactory.getFont("Calibri",9,Font.BOLD,Color.BLACK)));
						PdfPCell  f30  = new PdfPCell(new Paragraph(""+df.format(grandCgstFinal),FontFactory.getFont("Calibri",9,Font.BOLD,Color.BLACK)));
						f30.disableBorderSide(Rectangle.BOX);
						f20.disableBorderSide(Rectangle.BOX);
						f10.disableBorderSide(Rectangle.BOX);
						table2.addCell(f10);
						table2.addCell(f20);
						table2.addCell(f30);
						//cgsttot
						PdfPCell  f11  = new PdfPCell(new Paragraph("",FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
						PdfPCell  f21  = new PdfPCell(new Paragraph("SGST Amount",FontFactory.getFont("Calibri",9,Font.BOLD,Color.BLACK)));
						PdfPCell  f31  = new PdfPCell(new Paragraph(""+df.format(grandSgstFinal),FontFactory.getFont("Calibri",9,Font.BOLD,Color.BLACK)));
						f31.disableBorderSide(Rectangle.BOX);
						f21.disableBorderSide(Rectangle.BOX);
						f11.disableBorderSide(Rectangle.BOX);
						table2.addCell(f11);
						table2.addCell(f21);
						table2.addCell(f31);
						//igsttot
						PdfPCell  f12  = new PdfPCell(new Paragraph("",FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
						PdfPCell  f22 = new PdfPCell(new Paragraph("IGST Amount",FontFactory.getFont("Calibri",9,Font.BOLD,Color.BLACK)));
						PdfPCell  f32  = new PdfPCell(new Paragraph(""+df.format(grandIgstFinal),FontFactory.getFont("Calibri",9,Font.BOLD,Color.BLACK)));
						f32.disableBorderSide(Rectangle.BOX);
						f22.disableBorderSide(Rectangle.BOX);
						f12.disableBorderSide(Rectangle.BOX);
						table2.addCell(f12);
						table2.addCell(f22);
						table2.addCell(f32);
						
					
						PdfPCell  r1  = new PdfPCell(new Paragraph("",FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
						PdfPCell  r2  = new PdfPCell(new Paragraph("Total Amount",FontFactory.getFont("Calibri",9,Font.BOLD,Color.BLACK)));
						PdfPCell  r3  = new PdfPCell(new Paragraph(""+df.format(Math.round(grandTotal-discAmnt)),FontFactory.getFont("Calibri",9,Font.BOLD,Color.BLACK)));
						r3.disableBorderSide(Rectangle.BOX);
						r2.disableBorderSide(Rectangle.BOX);
						r1.disableBorderSide(Rectangle.BOX);
						
						document.add(table2);
						float[] widthsDR2 = {0.55f};
						PdfPTable table22 = new PdfPTable(widthsDR2);        
						table22.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
						table22.setWidthPercentage(100);
						
						PdfPCell  k1  = new PdfPCell(new Paragraph("",FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
						k1.disableBorderSide(Rectangle.RIGHT);
						k1.disableBorderSide(Rectangle.LEFT);
						k1.disableBorderSide(Rectangle.BOTTOM);
						table22.addCell(k1);
						
						document.add(table22);
						//newly added
						float[] widthsDR3={0.15f,0.15f,0.25f,0.15f,0.15f,0.15f};
						PdfPTable table33 = new PdfPTable(widthsDR3);
						table33.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
						table33.setWidthPercentage(100);
						ArrayList<MultiModePaymentDetailsTbl> paymentModeAmt	= 		new ArrayList();
						paymentModeAmt	=	getPaymentModeObject(receiptId);
						if(paymentModeAmt.size()>0){
							Paragraph s01 =new  Paragraph("Mode",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK));
							Paragraph s02 =new  Paragraph("Amount",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK));
							Paragraph s03 =new  Paragraph("Holder Name",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK));
							Paragraph s04 =new  Paragraph("Card No",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK));
							Paragraph s07 =new  Paragraph("Batch No",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK));
							Paragraph s08 =new  Paragraph("Approval No",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK));
							table33.addCell(s01);
							table33.addCell(s02);
							table33.addCell(s03);
							table33.addCell(s04);
							table33.addCell(s07);
							table33.addCell(s08);
						}
						
						for(MultiModePaymentDetailsTbl bean:paymentModeAmt){
							String	mode		=	"";
							Double	amt			=	0.00;
							String holderName	=	"";
							String cardNo		=	"";
							String batchNo1  	=	"";
							String appNo		=	"";
							if(bean.getMasterPaymentModeTbl()!=null){
								mode	=	bean.getMasterPaymentModeTbl().getPaymentModeDesc();
							}
							if(bean.getAmount()>0){
								amt	=	bean.getAmount();
							}
							if(bean.getCardHolderName()!=null && !bean.getCardHolderName().equals("")){
								holderName	=	bean.getCardHolderName();
							}
							if(bean.getCardNo()!=null && !bean.getCardNo().equals("")){
								cardNo		=	bean.getCardNo();
							}
							if(bean.getMasterBankTbl()!=null){
							}
							if(bean.getCardType()!=null && !bean.getCardType().equals("")){
							}
							if(bean.getBatchNo()!=null && !bean.getBatchNo().equals("")){
								batchNo1		=	bean.getBatchNo();
							}
							if(bean.getApprovalNo()!=null && !bean.getApprovalNo().equals("")){
								appNo		=	bean.getApprovalNo();
							}
							Paragraph s11 =new  Paragraph(""+mode,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
							Paragraph s12 =new  Paragraph(""+df.format(amt),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
							Paragraph s13 =new  Paragraph(""+holderName,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
							Paragraph s14 =new  Paragraph(""+cardNo,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
							Paragraph s17 =new  Paragraph(""+batchNo1,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
							Paragraph s18 =new  Paragraph(""+appNo,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
							table33.addCell(s11);
							table33.addCell(s12);
							table33.addCell(s13);
							table33.addCell(s14);
							table33.addCell(s17);
							table33.addCell(s18);
						}
						if(authId!=null && !authId.equals("") && Double.parseDouble(netAmtVal)<=0){
							
						}else{
							document.add(table33);
						}
						float[] widthsDR333 = {0.55f};
						PdfPTable table333 = new PdfPTable(widthsDR333);        
						table333.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
						table333.setWidthPercentage(100);
						
						PdfPCell  m1  = new PdfPCell(new Paragraph("",FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
						m1.disableBorderSide(Rectangle.RIGHT);
						m1.disableBorderSide(Rectangle.LEFT);
						m1.disableBorderSide(Rectangle.BOTTOM);
						table333.addCell(m1);
						document.add(table333);
						Paragraph i1 =new  Paragraph("Received with Thanks From "+patientName+" an amount of Rs "+Double.parseDouble((netAmtVal))+" /-",FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK));
						if(Double.parseDouble(netAmtVal)>0){
							document.add(i1);
						}
						
						float[] widths3 = {100};
						PdfPTable table3 = new PdfPTable(widths3);
						table3.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
						table3.setWidthPercentage(100);
						PdfPCell j3 = new PdfPCell(new  Paragraph(""+genBy,FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
						j3.disableBorderSide(Rectangle.BOX);
						j3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						table3.addCell(j3);
						document.add(table3);
						
						Paragraph para1 =new  Paragraph("Price inclusive of Surcharge & Taxes. Goods once sold will not be taken back.",FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK));
						para1.setAlignment(Paragraph.ALIGN_LEFT);
						document.add(para1);
						Paragraph para2 =new  Paragraph("Please consult with Physician before use.",FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK));
						para2.setAlignment(Paragraph.ALIGN_LEFT);
						document.add(para2);
						Paragraph para3 =new  Paragraph("Thank you for choosing "+util.getHospitals()+".",FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK));
						para3.setAlignment(Paragraph.ALIGN_CENTER);
						document.add(para3);
						
						document.close();
					}catch(Exception e){
						session.getTransaction().rollback();
						util.printStackTraceMessage(e);
						log.equals(e);
					}finally{
						if(session.isOpen()){
							session.close();
						}
					}
					return random4Digits+stockIssueId;
				
			     }
				public String reprintForIPDPharmacyBillingWithoutLogo(String patientId,String stockIssueId,String episodeId,ArrayList itemList,Date dispensedDate,String dispensedBy,Integer printCount,String path,String username,String authId,String receiptId,String genBy){
					Session session  = HibernateUtil.getSessionFactory().openSession();
					ArrayList<PharmacyStockIssueItemTbl> pharmacyStockIssueList = null;
					SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
					DecimalFormat df = new DecimalFormat("#0.00");
					try{
						String patientName = "",prescribedBy = "";
						Date date = null;
						Date age2=null;
						String age="";
						String gender="";
						session.beginTransaction();
						if(authId!=null && !authId.equals("")){
							pharmacyStockIssueList = (ArrayList<PharmacyStockIssueItemTbl>) session.createQuery("from PharmacyStockIssueItemTbl p where p.pharStockIssueHeaderTbl.authorizeHeaderTbl.authorizeHeaderId='"+authId+"'").list();
						}else{
							pharmacyStockIssueList = (ArrayList<PharmacyStockIssueItemTbl>) session.createQuery("from PharmacyStockIssueItemTbl p where p.pharStockIssueHeaderTbl.paymentDetailsTbl.receiptId='"+receiptId+"'").list();
							if(pharmacyStockIssueList==null || pharmacyStockIssueList.size()==0){
								pharmacyStockIssueList = (ArrayList<PharmacyStockIssueItemTbl>) session.createQuery("from PharmacyStockIssueItemTbl p where p.pharStockIssueHeaderTbl.invoiceRefNo='"+receiptId+"DR'").list();
							}
						}
						
						if(pharmacyStockIssueList!=null && pharmacyStockIssueList.size()>0){
							for (int i = 0; i < pharmacyStockIssueList.size(); i++) {
								PharmacyStockIssueItemTbl pharmacy = pharmacyStockIssueList.get(i);
								if(pharmacy.getPharStockIssueHeaderTbl()!=null && pharmacy.getPharStockIssueHeaderTbl().getPatientDetailsTbl()!=null){
									patientId = pharmacy.getPharStockIssueHeaderTbl().getPatientDetailsTbl().getPatientId();
									patientName = util.getPatientFullName(pharmacy.getPharStockIssueHeaderTbl().getPatientDetailsTbl());
								}
								if(pharmacy.getPharStockIssueHeaderTbl()!=null){
									if(pharmacy.getPharStockIssueHeaderTbl().getEpisodeDetailsTbl().getEpisodeId()!=null){
										episodeId=pharmacy.getPharStockIssueHeaderTbl().getEpisodeDetailsTbl().getEpisodeId();
									}if(pharmacy.getPharStockIssueHeaderTbl().getPrescribedBy()!=null){
										prescribedBy = pharmacy.getPharStockIssueHeaderTbl().getPrescribedBy();
									}
									if(pharmacy.getPharStockIssueHeaderTbl().getGeneratedTime()!=null){
									  date = pharmacy.getPharStockIssueHeaderTbl().getGeneratedTime();
									}
								}
								if(pharmacy.getPharStockIssueHeaderTbl()!=null && pharmacy.getPharStockIssueHeaderTbl().getPatientDetailsTbl().getDob()!=null){
									age2 = pharmacy.getPharStockIssueHeaderTbl().getPatientDetailsTbl().getDob();
									
									age=new SimpleDateFormat(util.getDateFormat()).format(age2);
									age=util.convertDatetoAge(age);
								}
								if(pharmacy.getPharStockIssueHeaderTbl()!=null && pharmacy.getPharStockIssueHeaderTbl().getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()!=null){
									gender = pharmacy.getPharStockIssueHeaderTbl().getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc();
								}
								break;
							}
						}
						
						String AgeOrGender="";
						
						if(age.equals(""))
						{
							AgeOrGender=AgeOrGender+""+gender;
						}else{
						AgeOrGender=AgeOrGender+""+age+"/"+gender;
						}
						updatePrintCount(stockIssueId,printCount+1);
						//pdf code
						com.lowagie.text.Document document 		=	 new com.lowagie.text.Document(PageSize.A4, 50, 50, 30, 30);
						String str 				=	 path;
						str 					=	 str+"/Prints/Pharmacy"+stockIssueId+".pdf";
						PdfWriter.getInstance(document,new FileOutputStream(str));
						document.open();
						//Added for barcode by srikar
						 //barcode start here 
			          
					    String reportName	=	"Tax Invoice";
						Paragraph pForm3			=	new Paragraph(reportName ,FontFactory.getFont("Calibri",12,Font.BOLD,Color.BLACK));
						pForm3.setAlignment(Paragraph.ALIGN_CENTER);
						String reportName1	=	"PHARMACY BILL";
						Paragraph pForm1			=	new Paragraph(reportName1 ,FontFactory.getFont("Calibri",9,Font.BOLD,Color.BLACK));
						pForm1.setAlignment(Paragraph.ALIGN_CENTER);
						document.add(pForm3);
						document.add(pForm1);
						document.add(new Paragraph("\n"));
						String	netAmtVal	=	"";
					
						netAmtVal="0.00";
						float[] widths={0.28f,0.35f,0.25f,0.35f};
						PdfPTable table = new PdfPTable(widths);
						table.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
						table.setWidthPercentage(100);
						PdfPCell a1 =	new PdfPCell(new Paragraph("Patient ID :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
						PdfPCell a2 =	new PdfPCell(new Paragraph(""+patientId,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
						PdfPCell a3 =	new PdfPCell(new Paragraph("Bill No :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
						PdfPCell a4 =	new PdfPCell();
						if(authId!=null && !authId.equals("")){
							a4	=new PdfPCell(new Paragraph(""+authId,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
						}else{
							a4	=new PdfPCell(new Paragraph(""+receiptId,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));	
						}
						table.addCell(a1);
						table.addCell(a2);
						table.addCell(a3);
						table.addCell(a4);
						
						PdfPCell b1 =	new PdfPCell(new  Paragraph("Patient Name :",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
						PdfPCell b2 =	new PdfPCell(new  Paragraph(""+patientName,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
						PdfPCell kk1 =	new PdfPCell(new  Paragraph("Age/Gender :",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
						PdfPCell kk2 =	new PdfPCell(new  Paragraph(""+AgeOrGender,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
						table.addCell(b1);
						table.addCell(b2);
						table.addCell(kk1);
						table.addCell(kk2);
						
						PdfPCell v1 =	new PdfPCell(new  Paragraph("Doctor Name :",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
						PdfPCell v2 =	new PdfPCell(new  Paragraph(""+prescribedBy,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
						PdfPCell c1 =	new PdfPCell(new  Paragraph("Date&Time ",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
						PdfPCell c2 ;
						if(date!=null) {
							 c2 =	new PdfPCell(new  Paragraph(""+sdf.format(date),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
						}else {
							 c2 =	new PdfPCell(new  Paragraph(""+sdf.format(date),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
						}
						
						table.addCell(v1);
						table.addCell(v2);
						table.addCell(c1);
						table.addCell(c2);
						
						
						PdfPCell  c11 =	new PdfPCell(new  Paragraph("DL No ",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));

						PdfPCell  c21 =	new PdfPCell(new  Paragraph("TS/HYD/2023-100214",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));

						PdfPCell  c31 =	new PdfPCell(new  Paragraph("GSTIN ",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));

						PdfPCell  c41 =	new PdfPCell(new  Paragraph("36AAJCV1075C1ZG",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));

						table.addCell(c11);
						table.addCell(c21);
						table.addCell(c31);
						table.addCell(c41);
						
						document.add(table);
						document.add(new Paragraph("\n"));
						
						float[] widths1={0.03f,0.08f,0.04f,0.04f,0.06f,0.06f,0.03f,0.04f,0.06f,0.05f,0.06f,0.04f,0.05f,0.05f,0.06f};
						PdfPTable table1 = new PdfPTable(widths1);
						table1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
						table1.setWidthPercentage(100);
						float[] emptyWidths={0.03f,0.08f,0.04f,0.04f,0.06f,0.06f,0.03f,0.04f,0.11f,0.10f,0.10f,0.06f};
						PdfPTable tableEmpty = new PdfPTable(emptyWidths);
						tableEmpty.setWidthPercentage(100);
						PdfPCell  e0 = new PdfPCell(new Paragraph("S.No" ,FontFactory.getFont("Calibri",7,Font.BOLD,Color.BLACK)));
						PdfPCell  e1 = new PdfPCell(new Paragraph("DESCRIPTION" ,FontFactory.getFont("Calibri",7,Font.BOLD,Color.BLACK)));
						PdfPCell  e2 = new PdfPCell(new Paragraph("HSN Code" ,FontFactory.getFont("Calibri",7,Font.BOLD,Color.BLACK)));
						PdfPCell  e3 = new PdfPCell(new Paragraph("SCH" ,FontFactory.getFont("Calibri",7,Font.BOLD,Color.BLACK)));
						PdfPCell  e4 = new PdfPCell(new Paragraph("Batch No" ,FontFactory.getFont("Calibri",7,Font.BOLD,Color.BLACK)));
						PdfPCell  e5 = new PdfPCell(new Paragraph("Exp.Date" ,FontFactory.getFont("Calibri",7,Font.BOLD,Color.BLACK)));
						PdfPCell  e6 = new PdfPCell(new Paragraph("Qty" ,FontFactory.getFont("Calibri",7,Font.BOLD,Color.BLACK)));
						PdfPCell  e7 = new PdfPCell(new Paragraph("Unit Price" ,FontFactory.getFont("Calibri",7,Font.BOLD,Color.BLACK)));
						PdfPCell  e8 = new PdfPCell(new Paragraph("(%)" ,FontFactory.getFont("Calibri",7,Font.BOLD,Color.BLACK)));
						PdfPCell  e9 = new PdfPCell(new Paragraph("Amt" ,FontFactory.getFont("Calibri",7,Font.BOLD,Color.BLACK)));
						PdfPCell  e10 = new PdfPCell(new Paragraph("(%)" ,FontFactory.getFont("Calibri",7,Font.BOLD,Color.BLACK)));
						PdfPCell  e11 = new PdfPCell(new Paragraph("Amt" ,FontFactory.getFont("Calibri",7,Font.BOLD,Color.BLACK)));
						PdfPCell  e12 = new PdfPCell(new Paragraph("(%)" ,FontFactory.getFont("Calibri",7,Font.BOLD,Color.BLACK)));
						PdfPCell  e13 = new PdfPCell(new Paragraph("Amt" ,FontFactory.getFont("Calibri",7,Font.BOLD,Color.BLACK)));
						PdfPCell  e14 = new PdfPCell(new Paragraph("Total" ,FontFactory.getFont("Calibri",7,Font.BOLD,Color.BLACK)));
						e0.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						e1.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						e2.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						e3.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						e4.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						e5.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						e6.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						e7.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						e8.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						e9.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						e10.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						e11.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						e12.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						e13.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						e14.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						
						e0.disableBorderSide(Rectangle.TOP);
						e1.disableBorderSide(Rectangle.TOP);
						e2.disableBorderSide(Rectangle.TOP);
						e3.disableBorderSide(Rectangle.TOP);
						e4.disableBorderSide(Rectangle.TOP);
						e5.disableBorderSide(Rectangle.TOP);
						e6.disableBorderSide(Rectangle.TOP);
						e7.disableBorderSide(Rectangle.TOP);
						e14.disableBorderSide(Rectangle.TOP);
						
						table1.addCell(e0);
						table1.addCell(e1);
						table1.addCell(e2);
						table1.addCell(e3);
						table1.addCell(e4);
						table1.addCell(e5);
						table1.addCell(e6);
						table1.addCell(e7);
						table1.addCell(e8);
						table1.addCell(e9);
						table1.addCell(e10);
						table1.addCell(e11);
						table1.addCell(e12);
						table1.addCell(e13);
						table1.addCell(e14);
						
						int sNo=0,qty=0;
						double mrp = 0.0,total=0.0,discAmnt=0.00,grandTotal = 0.0,rateTot=0.0,grandRateTot=0.0,grandSgstFinal=0.0,grandCgstFinal=0.0,grandIgstFinal=0.0;
						Date expDate = null;
						String matDesc = "",batchNo = "",hsnCode="";
						if(pharmacyStockIssueList!=null && pharmacyStockIssueList.size()>0){
							for (PharmacyStockIssueItemTbl pharmacy : pharmacyStockIssueList) {
								double cgstPer=0.0,cgstAmount=0.0,sgstPer=0.0,sgstAmount=0.0,igstPer=0.0,igstAmount=0.0,rate=0.0;
								sNo = sNo+1;
								PdfPCell  e15 = new PdfPCell(new Paragraph(""+sNo ,FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK)));
								matDesc = "";
								if(pharmacy.getMsMatServiceHeaderSpTbl()!=null){
									matDesc = pharmacy.getMsMatServiceHeaderSpTbl().getMaterialDesc();
								}
								PdfPCell  e16 = new PdfPCell(new Paragraph(matDesc ,FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK)));
								// HSN Code
								if(pharmacy.getMsMatServiceHeaderSpTbl()!=null && pharmacy.getMsMatServiceHeaderSpTbl().getHsnCode()!=null && !pharmacy.getMsMatServiceHeaderSpTbl().getHsnCode().equals("")){
									hsnCode = pharmacy.getMsMatServiceHeaderSpTbl().getHsnCode();
								}
								PdfPCell  e29 = new PdfPCell(new Paragraph(""+hsnCode ,FontFactory.getFont("Calibri",7,Font.NORMAL,Color.BLACK)));
								//SCH
								PdfPCell  e17 = new PdfPCell(new Paragraph("" ,FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK)));
								batchNo = "";
								if(pharmacy.getBatchNo()!=null){
									batchNo =  pharmacy.getBatchNo();
								}
								PdfPCell  e18 = new PdfPCell(new Paragraph(batchNo ,FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK)));
								if(pharmacy.getExpDate()!=null){
									expDate =  pharmacy.getExpDate();
								}
								PdfPCell  e19 = new PdfPCell(new Paragraph(sdf.format(expDate) ,FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK)));
								qty = 0;
								mrp = 0;
								
								if(pharmacy.getConfirmQuantity()!=null){
									qty = pharmacy.getConfirmQuantity();
								}
								PdfPCell  e20 = new PdfPCell(new Paragraph(""+qty ,FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK)));
								if(pharmacy.getMrp()!=null){
									mrp	= pharmacy.getMrp();
								}
								//rate
								if(pharmacy.getRateWiseAmt()!=null){
									rate = pharmacy.getRateWiseAmt();
								}
								rateTot = qty* rate;
								grandRateTot = grandRateTot+rateTot;
								
								total 		= 	qty*mrp;
								grandTotal	=	grandTotal + total;
								
								//rate
								
								PdfPCell  e22 = new PdfPCell(new Paragraph(""+df.format(total) ,FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK)));
								// CGST PERCENTAGE
								if(pharmacy.getCgstTaxId()!=null){
									cgstPer = pharmacy.getCgstTaxId().getTaxRate();
								}
								PdfPCell  e23 = new PdfPCell(new Paragraph(""+cgstPer ,FontFactory.getFont("Calibri",7,Font.NORMAL,Color.BLACK)));
								// SGST PERCENTAGE
								if(pharmacy.getSgstTaxId()!=null){
									sgstPer = pharmacy.getSgstTaxId().getTaxRate();
								}
								PdfPCell  e25 = new PdfPCell(new Paragraph(""+sgstPer ,FontFactory.getFont("Calibri",7,Font.NORMAL,Color.BLACK)));
								// IGST PERCENTAGE
								if(pharmacy.getIgstTaxId()!=null){
									igstPer = pharmacy.getIgstTaxId().getTaxRate();
								}
								PdfPCell  e27 = new PdfPCell(new Paragraph(""+igstPer ,FontFactory.getFont("Calibri",7,Font.NORMAL,Color.BLACK)));
								// CGST AMOUNT
								if(pharmacy.getCgstItemAmt()!=null){
									cgstAmount = pharmacy.getCgstItemAmt();
								}
								PdfPCell  e24 = new PdfPCell(new Paragraph(""+cgstAmount ,FontFactory.getFont("Calibri",7,Font.NORMAL,Color.BLACK)));
								// SGST AMOUNT
								if(pharmacy.getSgstItemAmt()!=null){
									sgstAmount = pharmacy.getSgstItemAmt();
								}
								PdfPCell  e26 = new PdfPCell(new Paragraph(""+sgstAmount ,FontFactory.getFont("Calibri",7,Font.NORMAL,Color.BLACK)));
								// IGST AMOUNT
								if(pharmacy.getIgstItemAmt()!=null){
									igstAmount = pharmacy.getIgstItemAmt();
								}
								grandSgstFinal = grandSgstFinal+sgstAmount;
								grandCgstFinal = grandCgstFinal+cgstAmount;
								grandIgstFinal = grandIgstFinal+igstAmount;
								
								PdfPCell  e28 = new PdfPCell(new Paragraph(""+igstAmount ,FontFactory.getFont("Calibri",7,Font.NORMAL,Color.BLACK)));
								
			                    PdfPCell  e21 = new PdfPCell(new Paragraph(""+mrp ,FontFactory.getFont("Calibri",7,Font.NORMAL,Color.BLACK)));
								
								if(pharmacy.getDiscAmt()!=null){
									discAmnt	=	discAmnt + pharmacy.getDiscAmt();
								}
								e15.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
								e16.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
								e29.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
								e17.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
								e18.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
								e19.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
								e20.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
								
								e22.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
								e23.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
								e24.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
								e25.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
								e26.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
								e27.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
								e28.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
								table1.addCell(e15);
								table1.addCell(e16);
								table1.addCell(e29);
								table1.addCell(e17);
								table1.addCell(e18);
								table1.addCell(e19);
								table1.addCell(e20);
								table1.addCell(e21);
								
								table1.addCell(e23);
								table1.addCell(e24);
								table1.addCell(e25);
								table1.addCell(e26);
								table1.addCell(e27);
								table1.addCell(e28);
								table1.addCell(e22);
							}
							PdfPCell  d1 = new PdfPCell(new Paragraph(" ",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
							PdfPCell  cg = new PdfPCell(new Paragraph("CGST",FontFactory.getFont("Calibri",7,Font.BOLD,Color.BLACK)));
							PdfPCell  sg = new PdfPCell(new Paragraph("SGST",FontFactory.getFont("Calibri",7,Font.BOLD,Color.BLACK)));
							PdfPCell  ig = new PdfPCell(new Paragraph("IGST",FontFactory.getFont("Calibri",7,Font.BOLD,Color.BLACK)));
							d1.disableBorderSide(Rectangle.BOTTOM);
							cg.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							sg.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							ig.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							tableEmpty.addCell(d1);
							tableEmpty.addCell(d1);
							tableEmpty.addCell(d1);
							tableEmpty.addCell(d1);
							tableEmpty.addCell(d1);
							tableEmpty.addCell(d1);
							tableEmpty.addCell(d1);
							tableEmpty.addCell(d1);
							tableEmpty.addCell(cg);
							tableEmpty.addCell(sg);
							tableEmpty.addCell(ig);
							tableEmpty.addCell(d1);
							
							document.add(tableEmpty);
						}
						document.add(table1);
						float[] widths2 = {0.55f,0.30f,0.15f};
						PdfPTable table2 = new PdfPTable(widths2);        
						table2.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
						table2.setWidthPercentage(100);
						
						PdfPTable table220 = new PdfPTable(widths2);        
						table220.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
						table220.setWidthPercentage(100);
						
						//subtotal
						PdfPCell  m11  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
						PdfPCell  m21  =new PdfPCell(new Paragraph("Sub Total",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
						PdfPCell  m31  =new PdfPCell(new Paragraph(""+df.format(grandTotal),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
						m31.disableBorderSide(Rectangle.BOX);
						m21.disableBorderSide(Rectangle.BOX);
						m11.disableBorderSide(Rectangle.BOX);
						table220.addCell(m11);
						table220.addCell(m21);
						table220.addCell(m31);
						
						//Discount
						PdfPCell  m111  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
						PdfPCell  m211  =new PdfPCell(new Paragraph("Discount",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
						PdfPCell  m311  =new PdfPCell(new Paragraph(""+df.format(discAmnt),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
						m311.disableBorderSide(Rectangle.BOX);
						m211.disableBorderSide(Rectangle.BOX);
						m111.disableBorderSide(Rectangle.BOX);
						table220.addCell(m111);
						table220.addCell(m211);
						table220.addCell(m311);
						
						//Total Bill Value
						PdfPCell  m1111  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
						PdfPCell  m2111  =new PdfPCell(new Paragraph("Tot Bill Value",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
						PdfPCell  m3111  =new PdfPCell(new Paragraph(""+df.format(Math.round(grandTotal-discAmnt)),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
						m3111.disableBorderSide(Rectangle.BOX);
						m2111.disableBorderSide(Rectangle.BOX);
						m1111.disableBorderSide(Rectangle.BOX);
						table220.addCell(m1111);
						table220.addCell(m2111);
						table220.addCell(m3111);
						
						document.add(table220);
						document.add(new Paragraph("_________________________________________________________________________"));
						document.add(new Paragraph("\n"));
						
						PdfPCell  f1  = new PdfPCell(new Paragraph("",FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
						PdfPCell  f2  = new PdfPCell(new Paragraph("Net Amount",FontFactory.getFont("Calibri",9,Font.BOLD,Color.BLACK)));
						PdfPCell  f3  = new PdfPCell(new Paragraph(""+df.format(grandTotal-grandIgstFinal-grandCgstFinal-grandSgstFinal-discAmnt),FontFactory.getFont("Calibri",9,Font.BOLD,Color.BLACK)));
						f3.disableBorderSide(Rectangle.BOX);
						f2.disableBorderSide(Rectangle.BOX);
						f1.disableBorderSide(Rectangle.BOX);
						table2.addCell(f1);
						table2.addCell(f2);
						table2.addCell(f3);
						if(authId!=null && !authId.equals("")){
						PdfPCell p1  =new PdfPCell(new Paragraph("",FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
						PdfPCell p2  =new PdfPCell(new Paragraph("Receipt",FontFactory.getFont("Calibri",9,Font.BOLD,Color.BLACK)));
						PdfPCell p3  =new PdfPCell(new Paragraph(""+df.format(Double.parseDouble(netAmtVal)),FontFactory.getFont("Calibri",9,Font.BOLD,Color.BLACK)));
						//p3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						p3.disableBorderSide(Rectangle.BOX);
						p2.disableBorderSide(Rectangle.BOX);
						p1.disableBorderSide(Rectangle.BOX);
						table2.addCell(p1);
						table2.addCell(p2);
						table2.addCell(p3);


						PdfPCell  q1 =new PdfPCell(new Paragraph("",FontFactory.getFont("Calibri",9,Font.BOLD,Color.BLACK)));
						PdfPCell  q2 =new PdfPCell(new Paragraph("Bill Outstanding",FontFactory.getFont("Calibri",9,Font.BOLD,Color.BLACK)));
						PdfPCell  q3 =new PdfPCell(new Paragraph(""+df.format(Math.round(grandTotal-discAmnt-(Double.parseDouble(netAmtVal)))),FontFactory.getFont("Calibri",9,Font.BOLD,Color.BLACK)));
						q3.disableBorderSide(Rectangle.BOX);
						q2.disableBorderSide(Rectangle.BOX);
						q1.disableBorderSide(Rectangle.BOX);
						table2.addCell(q1);
						table2.addCell(q2);
						table2.addCell(q3);
						}
						//sgsttot
						PdfPCell  f10  = new PdfPCell(new Paragraph("",FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
						PdfPCell  f20  = new PdfPCell(new Paragraph("CGST Amount",FontFactory.getFont("Calibri",9,Font.BOLD,Color.BLACK)));
						PdfPCell  f30  = new PdfPCell(new Paragraph(""+df.format(grandCgstFinal),FontFactory.getFont("Calibri",9,Font.BOLD,Color.BLACK)));
						f30.disableBorderSide(Rectangle.BOX);
						f20.disableBorderSide(Rectangle.BOX);
						f10.disableBorderSide(Rectangle.BOX);
						table2.addCell(f10);
						table2.addCell(f20);
						table2.addCell(f30);
						//cgsttot
						PdfPCell  f11  = new PdfPCell(new Paragraph("",FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
						PdfPCell  f21  = new PdfPCell(new Paragraph("SGST Amount",FontFactory.getFont("Calibri",9,Font.BOLD,Color.BLACK)));
						PdfPCell  f31  = new PdfPCell(new Paragraph(""+df.format(grandSgstFinal),FontFactory.getFont("Calibri",9,Font.BOLD,Color.BLACK)));
						f31.disableBorderSide(Rectangle.BOX);
						f21.disableBorderSide(Rectangle.BOX);
						f11.disableBorderSide(Rectangle.BOX);
						table2.addCell(f11);
						table2.addCell(f21);
						table2.addCell(f31);
						//igsttot
						PdfPCell  f12  = new PdfPCell(new Paragraph("",FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
						PdfPCell  f22 = new PdfPCell(new Paragraph("IGST Amount",FontFactory.getFont("Calibri",9,Font.BOLD,Color.BLACK)));
						PdfPCell  f32  = new PdfPCell(new Paragraph(""+df.format(grandIgstFinal),FontFactory.getFont("Calibri",9,Font.BOLD,Color.BLACK)));
						f32.disableBorderSide(Rectangle.BOX);
						f22.disableBorderSide(Rectangle.BOX);
						f12.disableBorderSide(Rectangle.BOX);
						table2.addCell(f12);
						table2.addCell(f22);
						table2.addCell(f32);
						
					
						PdfPCell  r1  = new PdfPCell(new Paragraph("",FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
						PdfPCell  r2  = new PdfPCell(new Paragraph("Total Amount",FontFactory.getFont("Calibri",9,Font.BOLD,Color.BLACK)));
						PdfPCell  r3  = new PdfPCell(new Paragraph(""+df.format(Math.round(grandTotal-discAmnt)),FontFactory.getFont("Calibri",9,Font.BOLD,Color.BLACK)));
						r3.disableBorderSide(Rectangle.BOX);
						r2.disableBorderSide(Rectangle.BOX);
						r1.disableBorderSide(Rectangle.BOX);
						//table2.addCell(r1);
						//table2.addCell(r2);
						//table2.addCell(r3);
						
						document.add(table2);
						float[] widthsDR2 = {0.55f};
						PdfPTable table22 = new PdfPTable(widthsDR2);        
						table22.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
						table22.setWidthPercentage(100);
						
						PdfPCell  k1  = new PdfPCell(new Paragraph("",FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
						k1.disableBorderSide(Rectangle.RIGHT);
						k1.disableBorderSide(Rectangle.LEFT);
						k1.disableBorderSide(Rectangle.BOTTOM);
						table22.addCell(k1);
						
						document.add(table22);
						float[] widthsDR3={0.15f,0.15f,0.25f,0.15f,0.15f,0.15f};
						PdfPTable table33 = new PdfPTable(widthsDR3);
						table33.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
						table33.setWidthPercentage(100);
						ArrayList<MultiModePaymentDetailsTbl> paymentModeAmt	= 		new ArrayList();
						paymentModeAmt	=	getPaymentModeObject(receiptId);
						if(paymentModeAmt.size()>0){
							Paragraph s01 =new  Paragraph("Mode",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK));
							Paragraph s02 =new  Paragraph("Amount",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK));
							Paragraph s03 =new  Paragraph("Holder Name",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK));
							Paragraph s04 =new  Paragraph("Card No",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK));
							Paragraph s07 =new  Paragraph("Batch No",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK));
							Paragraph s08 =new  Paragraph("Approval No",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK));
							table33.addCell(s01);
							table33.addCell(s02);
							table33.addCell(s03);
							table33.addCell(s04);
							table33.addCell(s07);
							table33.addCell(s08);
						}
						
						for(MultiModePaymentDetailsTbl bean:paymentModeAmt){
							String	mode		=	"";
							Double	amt			=	0.00;
							String holderName	=	"";
							String cardNo		=	"";
							String batchNo1  	=	"";
							String appNo		=	"";
							if(bean.getMasterPaymentModeTbl()!=null){
								mode	=	bean.getMasterPaymentModeTbl().getPaymentModeDesc();
							}
							if(bean.getAmount()>0){
								amt	=	bean.getAmount();
							}
							if(bean.getCardHolderName()!=null && !bean.getCardHolderName().equals("")){
								holderName	=	bean.getCardHolderName();
							}
							if(bean.getCardNo()!=null && !bean.getCardNo().equals("")){
								cardNo		=	bean.getCardNo();
							}
							if(bean.getMasterBankTbl()!=null){
							}
							if(bean.getCardType()!=null && !bean.getCardType().equals("")){
							}
							if(bean.getBatchNo()!=null && !bean.getBatchNo().equals("")){
								batchNo1		=	bean.getBatchNo();
							}
							if(bean.getApprovalNo()!=null && !bean.getApprovalNo().equals("")){
								appNo		=	bean.getApprovalNo();
							}
							Paragraph s11 =new  Paragraph(""+mode,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
							Paragraph s12 =new  Paragraph(""+df.format(amt),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
							Paragraph s13 =new  Paragraph(""+holderName,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
							Paragraph s14 =new  Paragraph(""+cardNo,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
							Paragraph s17 =new  Paragraph(""+batchNo1,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
							Paragraph s18 =new  Paragraph(""+appNo,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
							table33.addCell(s11);
							table33.addCell(s12);
							table33.addCell(s13);
							table33.addCell(s14);
							table33.addCell(s17);
							table33.addCell(s18);
						}
						if(authId!=null && !authId.equals("") && Double.parseDouble(netAmtVal)<=0){
							
						}else{
							document.add(table33);
						}
						float[] widthsDR333 = {0.55f};
						PdfPTable table333 = new PdfPTable(widthsDR333);        
						table333.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
						table333.setWidthPercentage(100);
						
						PdfPCell  m1  = new PdfPCell(new Paragraph("",FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
						m1.disableBorderSide(Rectangle.RIGHT);
						m1.disableBorderSide(Rectangle.LEFT);
						m1.disableBorderSide(Rectangle.BOTTOM);
						table333.addCell(m1);
						document.add(table333);
						Paragraph i1 =new  Paragraph("Received with Thanks From "+patientName+" an amount of Rs "+Double.parseDouble((netAmtVal))+" /-",FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK));
						if(Double.parseDouble(netAmtVal)>0){
							document.add(i1);
						}
						
						float[] widths3 = {100};
						PdfPTable table3 = new PdfPTable(widths3);
						table3.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
						table3.setWidthPercentage(100);
						PdfPCell j3 = new PdfPCell(new  Paragraph(""+genBy,FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
						j3.disableBorderSide(Rectangle.BOX);
						j3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						table3.addCell(j3);
						document.add(table3);
						
						Paragraph para1 =new  Paragraph("Price inclusive of Surcharge & Taxes. Goods once sold will not be taken back.",FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK));
						para1.setAlignment(Paragraph.ALIGN_LEFT);
						document.add(para1);
						Paragraph para2 =new  Paragraph("Please consult with Physician before use.",FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK));
						para2.setAlignment(Paragraph.ALIGN_LEFT);
						document.add(para2);
						Paragraph para3 =new  Paragraph("Thank you for choosing "+util.getHospitals()+".",FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK));
						para3.setAlignment(Paragraph.ALIGN_CENTER);
						document.add(para3);
						
						document.close();
					}catch(Exception e){
						session.getTransaction().rollback();
						util.printStackTraceMessage(e);
						log.equals(e);
					}finally{
						if(session.isOpen()){
							session.close();
						}
					}
					return stockIssueId;
				
			     }

				//end
				//addd by varshini
				public PharmacyStockIssueItemTbl getCurrentReturnQty(String stockIssueId,  String drugId,String batchNo ) {
					
					String currentReturnQty = " from PharmacyStockIssueItemTbl p where p.pharStockIssueHeaderTbl.stockIssueId ='"+stockIssueId+"' and p.msMatServiceHeaderSpTbl.materialServiceSpId='"+drugId+"' and p.batchNo='"+batchNo+"'";
					Session session			=	HibernateUtil.getSessionFactory().openSession();
					PharmacyStockIssueItemTbl phrmacyStockIssueTbl = new PharmacyStockIssueItemTbl();
					try {
						session.beginTransaction();	
						phrmacyStockIssueTbl = (PharmacyStockIssueItemTbl) session.createQuery(currentReturnQty).uniqueResult();
						
					}catch (Exception e) {	
						session.getTransaction().rollback();
						util.printStackTraceMessage(e);
						log.error(e);
					}finally{
						if(session.isOpen()){
							session.close();
						}
					}
					
					return phrmacyStockIssueTbl;
				}
				public String printForPharmacyUnReturned(String receiptId, String genBy,String path){
					System.out.println("--------printForPharmacyUnReturned----------");
					Session session  = HibernateUtil.getSessionFactory().openSession();
					ArrayList<PharmacyStockIssueItemTbl> pharmacyReturnList = null;
					SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
					DecimalFormat df = new DecimalFormat("#0.00");
					try{
						String patientId = "",patientName = "",prescribedBy = "";
						String consultantName="";
						String age="";
						String gender="";
						String AgeOrGender="";
						Date date = null;
						double amount = 0;
						Date age5=null;
						session.beginTransaction();
						try{
						//pharmacyReturnList = (ArrayList<PharmacyStockIssueItemTbl>) session.createQuery("from PharmacyStockIssueItemTbl p where p.pharStockIssueHeaderTbl.paymentDetailsTbl.receiptId='"+receiptId+"' and p.confirmQuantity >= p.returnQuantity").list();
						if(receiptId!=null && !receiptId.equals("")){
							if(receiptId.startsWith("AUPH")){
								pharmacyReturnList = (ArrayList<PharmacyStockIssueItemTbl>) session.createQuery("from PharmacyStockIssueItemTbl p where p.pharStockIssueHeaderTbl.authorizeHeaderTbl.authorizeHeaderId='"+receiptId+"' and p.confirmQuantity >= p.returnQuantity").list();
							}else{
								pharmacyReturnList = (ArrayList<PharmacyStockIssueItemTbl>) session.createQuery("from PharmacyStockIssueItemTbl p where p.pharStockIssueHeaderTbl.paymentDetailsTbl.receiptId='"+receiptId+"' and p.confirmQuantity >= p.returnQuantity").list();
							}
							if(pharmacyReturnList==null || pharmacyReturnList.size()<=0){
								receiptId=receiptId+"SR";
								pharmacyReturnList = (ArrayList<PharmacyStockIssueItemTbl>) session.createQuery("from PharmacyStockIssueItemTbl p where p.pharStockIssueHeaderTbl.stockReductionRefNo='"+receiptId+"' and p.confirmQuantity >= p.returnQuantity").list();
							}
						}
						//session.getTransaction().commit();
						if(pharmacyReturnList!=null && pharmacyReturnList.size()>0){
							for (int i = 0; i < pharmacyReturnList.size(); i++) {
								PharmacyStockIssueItemTbl pharmacy = pharmacyReturnList.get(i);
								if(pharmacy.getPharStockIssueHeaderTbl()!=null && pharmacy.getPharStockIssueHeaderTbl().getPatientDetailsTbl()!=null){
									patientId = pharmacy.getPharStockIssueHeaderTbl().getPatientDetailsTbl().getPatientId();
									patientName = util.getPatientFullName(pharmacy.getPharStockIssueHeaderTbl().getPatientDetailsTbl());
								}
								if(pharmacy.getPharStockIssueHeaderTbl()!=null){
									prescribedBy = pharmacy.getPharStockIssueHeaderTbl().getPrescribedBy();
									date = pharmacy.getPharStockIssueHeaderTbl().getGeneratedTime();
								}
								if(pharmacy.getPharStockIssueHeaderTbl()!=null){
									if(pharmacy.getPharStockIssueHeaderTbl().getEpisodeDetailsTbl().getEpisodeId().contains("RTED")){
										consultantName = pharmacy.getPharStockIssueHeaderTbl().getPrescribedBy();
									}
									else if(pharmacy.getPharStockIssueHeaderTbl().getEpisodeDetailsTbl().getEpisodeId().contains("OPMR")){
									if(pharmacy.getPharStockIssueHeaderTbl().getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName()!=null){
									consultantName = consultantName+" "+pharmacy.getPharStockIssueHeaderTbl().getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName();
									}
									if(pharmacy.getPatientPrescribeDrugsTbl().getEmpDetailsTblOnBehalfOrderBy().getLastName()!=null){
										consultantName = consultantName+" "+pharmacy.getPharStockIssueHeaderTbl().getEpisodeDetailsTbl().getEmpDetailsTbl().getLastName();
										}
									}
										if(pharmacy.getPharStockIssueHeaderTbl()!=null && pharmacy.getPharStockIssueHeaderTbl().getPatientDetailsTbl().getDob()!=null){
										age5 = pharmacy.getPharStockIssueHeaderTbl().getPatientDetailsTbl().getDob();
										SimpleDateFormat sdf6=new SimpleDateFormat(util.getDateFormat());
										age=sdf6.format(age5);
										age=util.convertDatetoAge(age);
									}
									if(pharmacy.getPharStockIssueHeaderTbl()!=null && pharmacy.getPharStockIssueHeaderTbl().getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()!=null){
										gender=pharmacy.getPharStockIssueHeaderTbl().getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc();
										}
								}
								break;
							}
						}
						session.getTransaction().commit();
						}catch(Exception e){
							session.getTransaction().rollback();
							util.printStackTraceMessage(e);
							log.equals(e);
							
						}finally{
							if(session.isOpen()){
								session.close();
							}
						}
						/*gender=UtilityDAO.getInstance().getGenderOPPharmacy(patientId);
						age=UtilityDAO.getInstance().getDOBOPPharmacy(patientId);
						SimpleDateFormat sdf6=new SimpleDateFormat("dd/MM/yyyy");
						String age5=sdf6.format(age);
						String age6="";
						age6=Utility.getInstance().convertDatetoAge(age);*/
						if(age.equals(""))
						{
							AgeOrGender=AgeOrGender+""+gender;
						}else{
						AgeOrGender=AgeOrGender+""+age+"/"+gender;
						}
						
						//pdf code
						com.lowagie.text.Document document 		=	 new com.lowagie.text.Document(PageSize.A4, 50, 50, 30, 30);
						String str 				=	 path;
						System.out.println("real path"+str);
						str 					=	 str+"/Prints/PharmacyUnReturnedBill"+receiptId+".pdf";
						PdfWriter.getInstance(document,new FileOutputStream(str));
						document.open();
						
						float[] headWidths={0.10f,0.32f,0.70f};
						PdfPTable ta1 = new PdfPTable(headWidths); // main table
						ta1.getDefaultCell().setBorder(Rectangle.BOX);
						ta1.setWidthPercentage(110);
						 PdfPCell cell1 = new PdfPCell();
						 PdfPCell cell2 = new PdfPCell();
						 PdfPCell cell3 = new PdfPCell();
						 
						 PdfPTable ta = new PdfPTable(1);  // logo 
						 PdfPTable nestedTable = new PdfPTable(1); // hospital details 
					
						 Image qrimgH;
					    	int dept=1525;
						 	if(dept == dept ) {    
						 		qrimgH = Image.getInstance(path+"/images/Print_logos/logoAndAddress.png");
					        }else{
					        	qrimgH = Image.getInstance(path+"/images/Print_logos/logoAndAddress.png");
						    }
						 	qrimgH.scaleToFit(520, 720);
								qrimgH.setAbsolutePosition(10, 500); 
								qrimgH.setLeft(0f);
								qrimgH.setAlignment(Image.ALIGN_CENTER);
								PdfPCell n11HHImg = new PdfPCell();
						    	n11HHImg.setBorder(PdfPCell.NO_BORDER);
						    	n11HHImg.setFixedHeight(85f);
						    	n11HHImg.addElement(qrimgH);
						    	ta.addCell(n11HHImg);
						    	
						    	Paragraph pa = new Paragraph(util.getHospitalFullName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,16,Font.BOLD,Color.BLACK));
								pa.setAlignment(Element.ALIGN_CENTER);
								
								Paragraph pa1 = new Paragraph(util.getStreetAddress(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
								pa1.setAlignment(Element.ALIGN_CENTER);
								
								Paragraph pa11 = new Paragraph(util.getMainAddress(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
								pa11.setAlignment(Element.ALIGN_CENTER);
								
								Paragraph pa12 = new Paragraph(util.getPhoneNo(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
								pa12.setAlignment(Element.ALIGN_CENTER);
								
								PdfPCell n1M1 	= 	new PdfPCell();
								n1M1.setBorder(PdfPCell.NO_BORDER);
								n1M1.addElement(pa);	
								n1M1.addElement(pa1);	
								n1M1.addElement(pa11);	
								//n1M1.addElement(pa12);
								n1M1.addElement(pa12);
								//tableH.addCell(n1M1);
								PdfPCell n11HHImg1 = new PdfPCell();
						    	n11HHImg1.setBorder(PdfPCell.NO_BORDER);
								ta.addCell(n11HHImg1);
							    document.add(ta);
							    
						cell1.addElement(ta);
						cell1.disableBorderSide(Rectangle.RIGHT);
				    	
						
						cell2.addElement(nestedTable);
						cell2.disableBorderSide(Rectangle.LEFT);
						
							    String reportName	=	"REFUND VOUCHER";
								Paragraph pForm3			=	new Paragraph(reportName ,FontFactory.getFont("Calibri",10,Font.BOLD,Color.BLACK));
								pForm3.setAlignment(Paragraph.ALIGN_CENTER);
								
								String reportName1	=	"PHARMACY UN RETURN BILL";
								Paragraph pForm1			=	new Paragraph(reportName1 ,FontFactory.getFont("Calibri",8,Font.BOLD,Color.BLACK));
								pForm1.setAlignment(Paragraph.ALIGN_CENTER);
								
								document.add(pForm3);
								document.add(pForm1);
								//document.add(ta);
								document.add(new Paragraph("\n"));
						
						float[] widths={0.20f,0.35f,0.20f,0.40f};
						PdfPTable table = new PdfPTable(widths);
						table.getDefaultCell().setBorder(Rectangle.NO_BORDER);
						table.setWidthPercentage(100);
						PdfPCell a1 =	new PdfPCell(new Paragraph("UH ID " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						PdfPCell a2 =	new PdfPCell(new  Paragraph(""+patientId,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						PdfPCell a3 =	new PdfPCell(new Paragraph("Bill No " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						PdfPCell a4 =	new PdfPCell(new  Paragraph(""+receiptId,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						table.addCell(a1);
						table.addCell(a2);
						table.addCell(a3);
						table.addCell(a4);
						
						PdfPCell  b11 =	new PdfPCell(new  Paragraph("Patient Name ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						PdfPCell  b21 =	new PdfPCell(new  Paragraph(""+patientName,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						PdfPCell  b31 =	new PdfPCell(new  Paragraph("Date ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						PdfPCell  b41;
						if(date!=null) {
						   b41 =	new PdfPCell(new  Paragraph(""+sdf.format(date),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						}else {
							b41 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						}
						table.addCell(b11);
						table.addCell(b21);
						table.addCell(b31);
						table.addCell(b41);
						
						PdfPCell  b1 =	new PdfPCell(new  Paragraph("Doctor Name ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						PdfPCell  b2 =	new PdfPCell(new  Paragraph(""+prescribedBy,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						PdfPCell  b3 =	new PdfPCell(new  Paragraph("Age/Gender ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						PdfPCell  b4 =	new PdfPCell(new  Paragraph(""+AgeOrGender,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					
						table.addCell(b1);
						table.addCell(b2);
						table.addCell(b3);
						table.addCell(b4);
						
						
						PdfPCell  c1 =	new PdfPCell(new  Paragraph("DL No ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						PdfPCell  c2 =	new PdfPCell(new  Paragraph("TS/HYD/2023-100214",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						PdfPCell  c3 =	new PdfPCell(new  Paragraph("GSTIN",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						PdfPCell  c4 =	new PdfPCell(new  Paragraph("36AAJCV1075C1ZG",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					
						table.addCell(c1);
						table.addCell(c2);
						table.addCell(c3);
						table.addCell(c4);
						
						
						document.add(table);
						document.add(new Paragraph("\n"));
						
						//float[] widths1={0.10f,0.45f,0.20f,0.25f,0.30f,0.15f,0.20f,0.20f,0.20f,0.20f,0.20f,0.20f,0.20f,0.20f,0.20f};
						float[] widths1={0.10f,0.45f,0.20f,0.20f,0.25f,0.30f,0.15f,0.20f,0.20f,0.20f,0.20f,0.20f,0.20f,0.20f,0.20f};
						float[] emptyWidths={0.10f,0.45f,0.20f,0.20f,0.25f,0.30f,0.15f,0.20f,0.40f,0.40f,0.40f,0.20f};
						PdfPTable table1 = new PdfPTable(widths1);
						table1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
						table1.setWidthPercentage(100);
						PdfPTable tableEmpty = new PdfPTable(emptyWidths);
						tableEmpty.setWidthPercentage(100);
						PdfPCell  e0 = new PdfPCell(new Paragraph("S.No" ,FontFactory.getFont("Calibri",7,Font.BOLD,Color.BLACK)));
						PdfPCell  e1 = new PdfPCell(new Paragraph("DESCRIPTION" ,FontFactory.getFont("Calibri",7,Font.BOLD,Color.BLACK)));
						PdfPCell  e2 = new PdfPCell(new Paragraph("SCH" ,FontFactory.getFont("Calibri",7,Font.BOLD,Color.BLACK)));
						PdfPCell  e3 = new PdfPCell(new Paragraph("Batch No" ,FontFactory.getFont("Calibri",7,Font.BOLD,Color.BLACK)));
						PdfPCell  e4 = new PdfPCell(new Paragraph("Exp. Date" ,FontFactory.getFont("Calibri",7,Font.BOLD,Color.BLACK)));
						PdfPCell  e5 = new PdfPCell(new Paragraph("Qty" ,FontFactory.getFont("Calibri",7,Font.BOLD,Color.BLACK)));
						PdfPCell  e6 = new PdfPCell(new Paragraph("Unit Price" ,FontFactory.getFont("Calibri",7,Font.BOLD,Color.BLACK)));
						PdfPCell  e7 = new PdfPCell(new Paragraph("Total" ,FontFactory.getFont("Calibri",7,Font.BOLD,Color.BLACK)));
						
						PdfPCell  f8 = new PdfPCell(new Paragraph("(%)" ,FontFactory.getFont("Calibri",7,Font.BOLD,Color.BLACK)));
						PdfPCell  f9 = new PdfPCell(new Paragraph("Amt" ,FontFactory.getFont("Calibri",7,Font.BOLD,Color.BLACK)));
						//PdfPCell  f10 = new PdfPCell(new Paragraph("SGST(%)" ,FontFactory.getFont("Calibri",7,Font.BOLD,Color.BLACK)));
						//PdfPCell  f11 = new PdfPCell(new Paragraph("SGST Amt" ,FontFactory.getFont("Calibri",7,Font.BOLD,Color.BLACK)));
						//PdfPCell  f12 = new PdfPCell(new Paragraph("IGST(%)" ,FontFactory.getFont("Calibri",7,Font.BOLD,Color.BLACK)));
						//PdfPCell  f13 = new PdfPCell(new Paragraph("IGST" ,FontFactory.getFont("Calibri",7,Font.BOLD,Color.BLACK)));
						PdfPCell  f14 = new PdfPCell(new Paragraph("HSN Code" ,FontFactory.getFont("Calibri",7,Font.BOLD,Color.BLACK)));
						e0.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						e1.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						e2.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						e3.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						e4.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						e5.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						e6.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						e7.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						f8.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						f9.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						//f10.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						//f11.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						//f12.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						//f13.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						f14.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						e0.disableBorderSide(Rectangle.TOP);
						e1.disableBorderSide(Rectangle.TOP);
						e2.disableBorderSide(Rectangle.TOP);
						e3.disableBorderSide(Rectangle.TOP);
						e4.disableBorderSide(Rectangle.TOP);
						e5.disableBorderSide(Rectangle.TOP);
						e6.disableBorderSide(Rectangle.TOP);
						e7.disableBorderSide(Rectangle.TOP);
						f14.disableBorderSide(Rectangle.TOP);
						 
						table1.addCell(e0);
						table1.addCell(e1);
						table1.addCell(f14);
						table1.addCell(e2);
						table1.addCell(e3);
						table1.addCell(e4);
						table1.addCell(e5);
						table1.addCell(e6);
						
						table1.addCell(f8);
						table1.addCell(f9);
						table1.addCell(f8);
						table1.addCell(f9);
						table1.addCell(f8);
						table1.addCell(f9);
						
						table1.addCell(e7);
						//document.add(table1);
						int sNo=0,qty=0;
						double mrp = 0.0,itemRate=0.0,total=0.0,tot=0.0,discAmnt=0.00,grandTotal = 0.0, rate=0.0,rateTot=0.0,grandRateTot=0.0,grandSgstFinal=0.0,grandCgstFinal=0.0,grandIgstFinal=0.0;
						Date expDate = null;
						String matDesc = "",batchNo = "";
						if(pharmacyReturnList!=null && pharmacyReturnList.size()>0){
							for (PharmacyStockIssueItemTbl pharmacy : pharmacyReturnList) {
								sNo = sNo+1;
								PdfPCell  e10 = new PdfPCell(new Paragraph(""+sNo ,FontFactory.getFont("Calibri",7,Font.NORMAL,Color.BLACK)));
								matDesc = "";
								if(pharmacy.getMsMatServiceHeaderSpTbl()!=null){
									matDesc = pharmacy.getMsMatServiceHeaderSpTbl().getMaterialDesc();
								}
								PdfPCell  e11 = new PdfPCell(new Paragraph(matDesc ,FontFactory.getFont("Calibri",7,Font.NORMAL,Color.BLACK)));
								//SCH
								PdfPCell  e12 = new PdfPCell(new Paragraph("" ,FontFactory.getFont("Calibri",7,Font.NORMAL,Color.BLACK)));
								batchNo = "";
								if(pharmacy.getBatchNo()!=null){
									batchNo =  pharmacy.getBatchNo();
								}
								PdfPCell  e13 = new PdfPCell(new Paragraph(batchNo ,FontFactory.getFont("Calibri",7,Font.NORMAL,Color.BLACK)));
								if(pharmacy.getExpDate()!=null){
									expDate =  pharmacy.getExpDate();
								}
								PdfPCell  e14 = new PdfPCell(new Paragraph(sdf.format(expDate) ,FontFactory.getFont("Calibri",7,Font.NORMAL,Color.BLACK)));
								qty = 0;
								mrp = 0;
								if(pharmacy.getConfirmQuantity()!=null && pharmacy.getReturnQuantity()!=null){
									qty = pharmacy.getConfirmQuantity()-pharmacy.getReturnQuantity();
								}else{
									qty = pharmacy.getConfirmQuantity();
								}
								PdfPCell  e15 = new PdfPCell(new Paragraph(""+qty ,FontFactory.getFont("Calibri",7,Font.NORMAL,Color.BLACK)));
								if(pharmacy.getMrp()!=null){
									mrp	= pharmacy.getMrp();
								}
								PdfPCell  e16 = new PdfPCell(new Paragraph(""+mrp ,FontFactory.getFont("Calibri",7,Font.NORMAL,Color.BLACK)));
								
								
								if(pharmacy.getRateWiseAmt()!=null){
									
								}
								total 		= 	qty*mrp;
								grandTotal	=	grandTotal + total;
								
								
								//cgst per
								Double cgstPer=0.0,sgstPer=0.0,igstPer=0.0; 
								if(pharmacy.getCgstTaxId()!=null){
									cgstPer = pharmacy.getCgstTaxId().getTaxRate();
								}
								//sgstPer
								if(pharmacy.getSgstTaxId()!=null){
									sgstPer = pharmacy.getSgstTaxId().getTaxRate();
								}
								//igstPEr
								if(pharmacy.getIgstTaxId()!=null){
									igstPer = pharmacy.getIgstTaxId().getTaxRate();
								}
								
								
								double cgstAmt=0.0,sgstAmt=0.0,igstAmt=0.0,val=0.0;
								if(pharmacy.getReturnQuantity()!=null){
									if(pharmacy.getDiscPer()!=null){
										discAmnt	=	discAmnt + (Math.round(total*(pharmacy.getDiscPer()/100) * 100.0)/100.0);
										//after discount gstrev calculation
										
										
									}
								}else{
									if(pharmacy.getDiscAmt()!=null){
										discAmnt	=	discAmnt + pharmacy.getDiscAmt();
									}
								}
								/*cgstAmt 	=  (((qty*mrp)-discAmnt)*cgstPer)/100;
								sgstAmt 	=  (((qty*mrp)-discAmnt)*sgstPer)/100;
								igstAmt 	=  (((qty*mrp)-discAmnt)*igstPer)/100;*/
								val =	(((qty*mrp)-discAmnt)/(100+sgstPer+cgstPer+igstPer)*100);
								cgstAmt 	=  ((val)*cgstPer)/100;
								sgstAmt 	=  ((val)*sgstPer)/100;
								igstAmt 	=  ((val)*igstPer)/100;
								String hsnCode="";
								if(pharmacy.getMsMatServiceHeaderSpTbl()!=null && pharmacy.getMsMatServiceHeaderSpTbl().getHsnCode()!=null && !pharmacy.getMsMatServiceHeaderSpTbl().getHsnCode().equals("")){
									hsnCode = pharmacy.getMsMatServiceHeaderSpTbl().getHsnCode();
								}
								if(pharmacy.getRateWiseAmt()!=null){
									rate = pharmacy.getRateWiseAmt();
								}
								rateTot = qty* rate;
								grandRateTot = grandRateTot+rateTot;
								if(grandTotal>0){
									grandSgstFinal = grandSgstFinal+sgstAmt;
									grandCgstFinal = grandCgstFinal+cgstAmt;
									grandIgstFinal = grandIgstFinal+igstAmt;
								}
								
								PdfPCell  e17 = new PdfPCell(new Paragraph(""+cgstPer ,FontFactory.getFont("Calibri",7,Font.NORMAL,Color.BLACK)));
								PdfPCell  f18 = new PdfPCell(new Paragraph(""+sgstPer ,FontFactory.getFont("Calibri",7,Font.NORMAL,Color.BLACK)));
								PdfPCell  f19 = new PdfPCell(new Paragraph(""+igstPer ,FontFactory.getFont("Calibri",7,Font.NORMAL,Color.BLACK)));
								PdfPCell  f20 = new PdfPCell(new Paragraph(""+df.format(cgstAmt) ,FontFactory.getFont("Calibri",7,Font.NORMAL,Color.BLACK)));
								PdfPCell  f21 = new PdfPCell(new Paragraph(""+df.format(sgstAmt) ,FontFactory.getFont("Calibri",7,Font.NORMAL,Color.BLACK)));
								PdfPCell  f22 = new PdfPCell(new Paragraph(""+df.format(igstAmt) ,FontFactory.getFont("Calibri",7,Font.NORMAL,Color.BLACK)));
								PdfPCell  f23 = new PdfPCell(new Paragraph(""+hsnCode ,FontFactory.getFont("Calibri",7,Font.NORMAL,Color.BLACK)));
								//tot
								PdfPCell  f24 = new PdfPCell(new Paragraph(""+df.format(total) ,FontFactory.getFont("Calibri",7,Font.NORMAL,Color.BLACK)));
								
								
								e10.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
								e11.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
								e12.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
								e13.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
								e14.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
								e15.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
								e16.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
								e17.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
								f18.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
								f19.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
								f20.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
								f21.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
								f22.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
								f23.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
								f24.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
								table1.addCell(e10);
								table1.addCell(e11);
								table1.addCell(f23);
								table1.addCell(e12);
								table1.addCell(e13);
								table1.addCell(e14);
								table1.addCell(e15);
								table1.addCell(e16);
								table1.addCell(e17);
								table1.addCell(f20);
								table1.addCell(f18);
								table1.addCell(f21);
								table1.addCell(f19);
								table1.addCell(f22);
								table1.addCell(f24);
							}
							PdfPCell  d1 = new PdfPCell(new Paragraph(" ",FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.BOLD,Color.BLACK)));
							PdfPCell  cg = new PdfPCell(new Paragraph("CGST",FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.BOLD,Color.BLACK)));
							PdfPCell  sg = new PdfPCell(new Paragraph("SGST",FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.BOLD,Color.BLACK)));
							PdfPCell  ig = new PdfPCell(new Paragraph("IGST",FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.BOLD,Color.BLACK)));
							d1.disableBorderSide(Rectangle.BOTTOM);
							cg.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							sg.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							ig.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							tableEmpty.addCell(d1);
							tableEmpty.addCell(d1);
							tableEmpty.addCell(d1);
							tableEmpty.addCell(d1);
							tableEmpty.addCell(d1);
							tableEmpty.addCell(d1);
							tableEmpty.addCell(d1);
							tableEmpty.addCell(d1);
							tableEmpty.addCell(cg);
							tableEmpty.addCell(sg);
							tableEmpty.addCell(ig);
							tableEmpty.addCell(d1);
							
							document.add(tableEmpty);
						}
						document.add(table1);
						
						
						float[] widths2 = {0.55f,0.30f,0.15f};
						PdfPTable table2 = new PdfPTable(widths2);        
						table2.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
						table2.setWidthPercentage(100);
						
						
						PdfPTable table22 = new PdfPTable(widths2);        
						table22.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
						table22.setWidthPercentage(100);
						
						
						if(grandTotal>0){
							//subtotal
							PdfPCell  m11  =new PdfPCell(new Paragraph("",FontFactory.getFont("Calibri",12,Font.BOLD,Color.BLACK)));
							PdfPCell  m21  =new PdfPCell(new Paragraph("Sub Total",FontFactory.getFont("Calibri",12,Font.BOLD,Color.BLACK)));
							PdfPCell  m31  =new PdfPCell(new Paragraph(""+df.format(grandTotal),FontFactory.getFont("Calibri",12,Font.BOLD,Color.BLACK)));
							m31.disableBorderSide(Rectangle.BOX);
							m21.disableBorderSide(Rectangle.BOX);
							m11.disableBorderSide(Rectangle.BOX);
							
							m31.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
							m21.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
							m11.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
							
							table22.addCell(m11);
							table22.addCell(m21);
							table22.addCell(m31);
							
							//Discount
							PdfPCell  m111  =new PdfPCell(new Paragraph("",FontFactory.getFont("Calibri",12,Font.BOLD,Color.BLACK)));
							PdfPCell  m211  =new PdfPCell(new Paragraph("Discount",FontFactory.getFont("Calibri",12,Font.BOLD,Color.BLACK)));
							PdfPCell  m311  =new PdfPCell(new Paragraph(""+df.format(discAmnt),FontFactory.getFont("Calibri",12,Font.BOLD,Color.BLACK)));
							m311.disableBorderSide(Rectangle.BOX);
							m211.disableBorderSide(Rectangle.BOX);
							m111.disableBorderSide(Rectangle.BOX);
							
							m311.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
							m211.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
							m111.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
							
							table22.addCell(m111);
							table22.addCell(m211);
							table22.addCell(m311);
							
							//Total Bill Value
							PdfPCell  m1111  =new PdfPCell(new Paragraph("",FontFactory.getFont("Calibri",12,Font.BOLD,Color.BLACK)));
							PdfPCell  m2111  =new PdfPCell(new Paragraph("Tot Bill Value",FontFactory.getFont("Calibri",12,Font.BOLD,Color.BLACK)));
							PdfPCell  m3111  =new PdfPCell(new Paragraph(""+df.format(Math.round(grandTotal-discAmnt)),FontFactory.getFont("Calibri",12,Font.BOLD,Color.BLACK)));
							m3111.disableBorderSide(Rectangle.BOX);
							m2111.disableBorderSide(Rectangle.BOX);
							m1111.disableBorderSide(Rectangle.BOX);
							
							m3111.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
							m2111.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
							m1111.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
							
							table22.addCell(m1111);
							table22.addCell(m2111);
							table22.addCell(m3111);
							
							document.add(table22);
							document.add(new Paragraph("_________________________________________________________________________"));
							document.add(new Paragraph("\n"));
							
							
							
						PdfPCell  f1  = new PdfPCell(new Paragraph("",FontFactory.getFont("Calibri",12,Font.NORMAL,Color.BLACK)));
						PdfPCell  f2  = new PdfPCell(new Paragraph("Net Amount",FontFactory.getFont("Calibri",12,Font.BOLD,Color.BLACK)));
						PdfPCell  f3  = new PdfPCell(new Paragraph(""+df.format(grandTotal-grandCgstFinal-grandSgstFinal-grandIgstFinal-discAmnt),FontFactory.getFont("Calibri",12,Font.BOLD,Color.BLACK)));
						f3.disableBorderSide(Rectangle.BOX);
						f2.disableBorderSide(Rectangle.BOX);
						f1.disableBorderSide(Rectangle.BOX);
						f1.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						f2.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						f3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						table2.addCell(f1);
						table2.addCell(f2);
						table2.addCell(f3);
						}else{
							PdfPCell  f1  = new PdfPCell(new Paragraph("",FontFactory.getFont("Calibri",12,Font.NORMAL,Color.BLACK)));
							PdfPCell  f2  = new PdfPCell(new Paragraph("Net Amount",FontFactory.getFont("Calibri",12,Font.BOLD,Color.BLACK)));
							PdfPCell  f3  = new PdfPCell(new Paragraph(""+df.format(grandTotal),FontFactory.getFont("Calibri",12,Font.BOLD,Color.BLACK)));
							f3.disableBorderSide(Rectangle.BOX);
							f2.disableBorderSide(Rectangle.BOX);
							f1.disableBorderSide(Rectangle.BOX);
							f1.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
							f2.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
							f3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
							table2.addCell(f1);
							table2.addCell(f2);
							table2.addCell(f3);
						}
						
						//if(grandCgstFinal>0){
						//Cgsttot
						PdfPCell  f100  = new PdfPCell(new Paragraph("",FontFactory.getFont("Calibri",12,Font.NORMAL,Color.BLACK)));
						PdfPCell  f20  = new PdfPCell(new Paragraph("CGST Amount",FontFactory.getFont("Calibri",12,Font.BOLD,Color.BLACK)));
						PdfPCell  f30  = new PdfPCell(new Paragraph(""+df.format(grandCgstFinal),FontFactory.getFont("Calibri",12,Font.BOLD,Color.BLACK)));
						f30.disableBorderSide(Rectangle.BOX);
						f20.disableBorderSide(Rectangle.BOX);
						f100.disableBorderSide(Rectangle.BOX);
						f100.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						f20.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						f30.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						table2.addCell(f100);
						table2.addCell(f20);
						table2.addCell(f30);
						//Sgsttot
						PdfPCell  f110  = new PdfPCell(new Paragraph("",FontFactory.getFont("Calibri",12,Font.NORMAL,Color.BLACK)));
						PdfPCell  f21  = new PdfPCell(new Paragraph("SGST Amount",FontFactory.getFont("Calibri",12,Font.BOLD,Color.BLACK)));
						PdfPCell  f31  = new PdfPCell(new Paragraph(""+df.format(grandSgstFinal),FontFactory.getFont("Calibri",12,Font.BOLD,Color.BLACK)));
						f31.disableBorderSide(Rectangle.BOX);
						f21.disableBorderSide(Rectangle.BOX);
						f110.disableBorderSide(Rectangle.BOX);
						f110.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						f21.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						f31.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						table2.addCell(f110);
						table2.addCell(f21);
						table2.addCell(f31);
						//igsttot
						PdfPCell  f120  = new PdfPCell(new Paragraph("",FontFactory.getFont("Calibri",12,Font.NORMAL,Color.BLACK)));
						PdfPCell  f22 = new PdfPCell(new Paragraph("IGST Amount",FontFactory.getFont("Calibri",12,Font.BOLD,Color.BLACK)));
						PdfPCell  f32  = new PdfPCell(new Paragraph(""+df.format(grandIgstFinal),FontFactory.getFont("Calibri",12,Font.BOLD,Color.BLACK)));
						f32.disableBorderSide(Rectangle.BOX);
						f22.disableBorderSide(Rectangle.BOX);
						f120.disableBorderSide(Rectangle.BOX);
						f120.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						f22.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						f32.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						table2.addCell(f120);
						table2.addCell(f22);
						table2.addCell(f32);
						//}
						
						
						PdfPCell  h1  = new PdfPCell(new Paragraph("",FontFactory.getFont("Calibri",12,Font.NORMAL,Color.BLACK)));
						PdfPCell  h2  = new PdfPCell(new Paragraph("Total Amount",FontFactory.getFont("Calibri",12,Font.BOLD,Color.BLACK)));
						PdfPCell  h3  = new PdfPCell(new Paragraph(""+df.format(Math.round(grandTotal-discAmnt)),FontFactory.getFont("Calibri",12,Font.BOLD,Color.BLACK)));
						h3.disableBorderSide(Rectangle.BOX);
						h2.disableBorderSide(Rectangle.BOX);
						h1.disableBorderSide(Rectangle.BOX);
						h1.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						h2.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						h3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						table2.addCell(h1);
						table2.addCell(h2);
						table2.addCell(h3);
						document.add(table2);
						
						document.add(new Paragraph("\n"));
						Paragraph i1 =new  Paragraph("Received with Thanks From "+patientName+" an amount of Rs "+df.format(Math.round(grandTotal-discAmnt))+" /-",FontFactory.getFont("Calibri",12,Font.NORMAL,Color.BLACK));
						
						float[] widths3 = {100};
						PdfPTable table3 = new PdfPTable(widths3);
						table3.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
						table3.setWidthPercentage(100);
						PdfPCell j3 = new PdfPCell(new  Paragraph(""+genBy,FontFactory.getFont("Calibri",12,Font.NORMAL,Color.BLACK)));
						j3.disableBorderSide(Rectangle.BOX);
						j3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						table3.addCell(j3);
						document.add(table3);
						
						//document.add(new Paragraph("\n"));
						
						//Paragraph para1 =new  Paragraph("Note: 1. Goods will not be taken back after 90 days from date of purchase",FontFactory.getFont("Calibri",10,Font.NORMAL,Color.BLACK));
						Paragraph para1 =new  Paragraph("Price inclusive of Surcharge & Taxes. Goods once sold will not be taken back.",FontFactory.getFont("Calibri",10,Font.NORMAL,Color.BLACK));
						para1.setAlignment(Paragraph.ALIGN_LEFT);
						document.add(para1);
						Paragraph para2 =new  Paragraph("Please consult with Physician before use.",FontFactory.getFont("Calibri",10,Font.NORMAL,Color.BLACK));
						para2.setAlignment(Paragraph.ALIGN_LEFT);
						document.add(para2);
						document.add(new Paragraph("\n"));
						Paragraph para3 =new  Paragraph("Thank you for choosing "+util.getHospitals()+".",FontFactory.getFont("Calibri",10,Font.NORMAL,Color.BLACK));
						para3.setAlignment(Paragraph.ALIGN_CENTER);
						document.add(para3);
						
						document.close();
						
					}catch(Exception e){
						util.printStackTraceMessage(e);
						session.getTransaction().rollback();
						log.equals(e);
					}finally{
						if(session.isOpen()){
							session.close();
						}
					}
					return receiptId;
				}
				public String printForPharmacyUnReturnedwithoutLogo(String receiptId, String genBy,String path){
					System.out.println("--------printForPharmacyUnReturnedwithoutLogo----------");
					Session session  = HibernateUtil.getSessionFactory().openSession();
					ArrayList<PharmacyStockIssueItemTbl> pharmacyReturnList = null;
					SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
					DecimalFormat df = new DecimalFormat("#0.00");
					try{
						String patientId = "",patientName = "",prescribedBy = "";
						String consultantName="";
						String age="";
						String gender="";
						String AgeOrGender="";
						Date date = null;
						double amount = 0;
						Date age5=null;
						session.beginTransaction();
						try{
						//pharmacyReturnList = (ArrayList<PharmacyStockIssueItemTbl>) session.createQuery("from PharmacyStockIssueItemTbl p where p.pharStockIssueHeaderTbl.paymentDetailsTbl.receiptId='"+receiptId+"' and p.confirmQuantity >= p.returnQuantity").list();
						if(receiptId!=null && !receiptId.equals("")){
							if(receiptId.startsWith("AUPH")){
								pharmacyReturnList = (ArrayList<PharmacyStockIssueItemTbl>) session.createQuery("from PharmacyStockIssueItemTbl p where p.pharStockIssueHeaderTbl.authorizeHeaderTbl.authorizeHeaderId='"+receiptId+"' and p.confirmQuantity >= p.returnQuantity").list();
							}else{
								pharmacyReturnList = (ArrayList<PharmacyStockIssueItemTbl>) session.createQuery("from PharmacyStockIssueItemTbl p where p.pharStockIssueHeaderTbl.paymentDetailsTbl.receiptId='"+receiptId+"' and p.confirmQuantity >= p.returnQuantity").list();
							}
							if(pharmacyReturnList==null || pharmacyReturnList.size()<=0){
								receiptId=receiptId+"SR";
								pharmacyReturnList = (ArrayList<PharmacyStockIssueItemTbl>) session.createQuery("from PharmacyStockIssueItemTbl p where p.pharStockIssueHeaderTbl.stockReductionRefNo='"+receiptId+"' and p.confirmQuantity >= p.returnQuantity").list();
							}
						}
						//session.getTransaction().commit();
						if(pharmacyReturnList!=null && pharmacyReturnList.size()>0){
							for (int i = 0; i < pharmacyReturnList.size(); i++) {
								PharmacyStockIssueItemTbl pharmacy = pharmacyReturnList.get(i);
								if(pharmacy.getPharStockIssueHeaderTbl()!=null && pharmacy.getPharStockIssueHeaderTbl().getPatientDetailsTbl()!=null){
									patientId = pharmacy.getPharStockIssueHeaderTbl().getPatientDetailsTbl().getPatientId();
									patientName = util.getPatientFullName(pharmacy.getPharStockIssueHeaderTbl().getPatientDetailsTbl());
								}
								if(pharmacy.getPharStockIssueHeaderTbl()!=null){
									prescribedBy = pharmacy.getPharStockIssueHeaderTbl().getPrescribedBy();
									date = pharmacy.getPharStockIssueHeaderTbl().getGeneratedTime();
								}
								if(pharmacy.getPharStockIssueHeaderTbl()!=null){
									if(pharmacy.getPharStockIssueHeaderTbl().getEpisodeDetailsTbl().getEpisodeId().contains("RTED")){
										consultantName = pharmacy.getPharStockIssueHeaderTbl().getPrescribedBy();
									}
									else if(pharmacy.getPharStockIssueHeaderTbl().getEpisodeDetailsTbl().getEpisodeId().contains("OPMR")){
									if(pharmacy.getPharStockIssueHeaderTbl().getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName()!=null){
									consultantName = consultantName+" "+pharmacy.getPharStockIssueHeaderTbl().getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName();
									}
									if(pharmacy.getPatientPrescribeDrugsTbl().getEmpDetailsTblOnBehalfOrderBy().getLastName()!=null){
										consultantName = consultantName+" "+pharmacy.getPharStockIssueHeaderTbl().getEpisodeDetailsTbl().getEmpDetailsTbl().getLastName();
										}
									}
										if(pharmacy.getPharStockIssueHeaderTbl()!=null && pharmacy.getPharStockIssueHeaderTbl().getPatientDetailsTbl().getDob()!=null){
										age5 = pharmacy.getPharStockIssueHeaderTbl().getPatientDetailsTbl().getDob();
										SimpleDateFormat sdf6=new SimpleDateFormat(util.getDateFormat());
										age=sdf6.format(age5);
										age=util.convertDatetoAge(age);
									}
									if(pharmacy.getPharStockIssueHeaderTbl()!=null && pharmacy.getPharStockIssueHeaderTbl().getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()!=null){
										gender=pharmacy.getPharStockIssueHeaderTbl().getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc();
										}
								}
								break;
							}
						}
						session.getTransaction().commit();
						}catch(Exception e){
							session.getTransaction().rollback();
							util.printStackTraceMessage(e);
							log.equals(e);
							
						}
						/*gender=UtilityDAO.getInstance().getGenderOPPharmacy(patientId);
						age=UtilityDAO.getInstance().getDOBOPPharmacy(patientId);
						SimpleDateFormat sdf6=new SimpleDateFormat("dd/MM/yyyy");
						String age5=sdf6.format(age);
						String age6="";
						age6=Utility.getInstance().convertDatetoAge(age);*/
						if(age.equals(""))
						{
							AgeOrGender=AgeOrGender+""+gender;
						}else{
						AgeOrGender=AgeOrGender+""+age+"/"+gender;
						}
						
						//pdf code
						com.lowagie.text.Document document 		=	 new com.lowagie.text.Document(PageSize.A4, 50, 50, 30, 30);
						String str 				=	 path;
						System.out.println("real path"+str);
						str 					=	 str+"/Prints/PharmacyUnReturnedBillwithoutLogo"+receiptId+".pdf";
						PdfWriter.getInstance(document,new FileOutputStream(str));
						document.open();
						
						//for showing logo in pdf page
						float[] widthsH={0.15f,0.35f,0.1f};
				        PdfPTable tableH = new PdfPTable(widthsH);
				        tableH.getDefaultCell().setBorder(Rectangle.BOX);
				        tableH.setWidthPercentage(100);
				    	Image qrimgH;
						qrimgH = Image.getInstance(path+"/images/idcard_logo.png");
						qrimgH.scaleToFit(70, 60);
						qrimgH.setAlignment(Image.RIGHT);
						PdfPCell n11HHImg = new PdfPCell();
				    	n11HHImg.setBorder(PdfPCell.NO_BORDER);
				    	n11HHImg.setFixedHeight(70f);
				    	n11HHImg.addElement(qrimgH);
				    	tableH.addCell(n11HHImg);
						
						Paragraph pa = new Paragraph(util.getHospitalFullName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,16,Font.BOLD,Color.BLACK));
						pa.setAlignment(Element.ALIGN_CENTER);
						
						Paragraph pa1 = new Paragraph("Hyderabad Crane Global Solutions Limited",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
						pa1.setAlignment(Element.ALIGN_CENTER);
						
						Paragraph pa11 = new Paragraph("H.No 8-2-120/113, 4th Floor, Sanali Info Park,",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
						pa11.setAlignment(Element.ALIGN_CENTER);
						
						Paragraph pa12 = new Paragraph("Banjara Hills, Hyderabad - 500034, India",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
						pa12.setAlignment(Element.ALIGN_CENTER);
						
						PdfPCell n1M1 	= 	new PdfPCell();
						n1M1.setBorder(PdfPCell.NO_BORDER);
						n1M1.addElement(pa);	
						n1M1.addElement(pa1);	
						n1M1.addElement(pa11);	
						n1M1.addElement(pa12);
						tableH.addCell(n1M1);
						PdfPCell n11HHImg1 = new PdfPCell();
				    	n11HHImg1.setBorder(PdfPCell.NO_BORDER);
						tableH.addCell(n11HHImg1);
					   // document.add(tableH);
						/*Paragraph pForm1			=	new Paragraph(util.getHospitalFullName() ,FontFactory.getFont(FontFactory.TIMES_ROMAN,16,Font.BOLD,Color.BLACK));
						pForm1.setAlignment(Paragraph.ALIGN_CENTER);
						document.add(pForm1);
						document.add(new Paragraph("\n"));
						Paragraph pForm2			=	new Paragraph("MLA Colony, RoadNo-12, Banjara Hills, Hyderabad-34, TS, India" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,13,Font.BOLD,Color.BLACK));
						pForm2.setAlignment(Paragraph.ALIGN_CENTER);
						document.add(pForm2);*/
						//document.add(new Paragraph("\n"));
						//Paragraph pForm4			=	new Paragraph("APGST:PJT/10/1/243B/99-2000      DL No:187/HD/AP/2000/R" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
						//pForm4.setAlignment(Paragraph.ALIGN_CENTER);
						//document.add(pForm4);
						document.add(new Paragraph("\n"));
						document.add(new Paragraph("\n"));
						document.add(new Paragraph("\n"));
						document.add(new Paragraph("\n"));
						document.add(new Paragraph("\n"));
						
						String reportName	=	"REFUND VOUCHER";
						Paragraph pForm3			=	new Paragraph(reportName ,FontFactory.getFont("Calibri",11,Font.BOLD,Color.BLACK));
						pForm3.setAlignment(Paragraph.ALIGN_CENTER);
						
						String reportName1	=	"PHARMACY UN RETURN BILL";
						Paragraph pForm1			=	new Paragraph(reportName1 ,FontFactory.getFont("Calibri",8,Font.BOLD,Color.BLACK));
						pForm1.setAlignment(Paragraph.ALIGN_CENTER);
						
						
						document.add(pForm3);
						document.add(pForm1);
						document.add(new Paragraph("\n"));
						
						float[] widths={0.50f,0.50f};
						PdfPTable table = new PdfPTable(widths);
						table.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
						table.setWidthPercentage(100);
						
						PdfPCell a1 =	new PdfPCell(new Paragraph("Patient ID	: "+patientId ,FontFactory.getFont("Calibri",12,Font.NORMAL,Color.BLACK)));
						PdfPCell a2 =	new PdfPCell(new Paragraph("Bill No		: "+receiptId ,FontFactory.getFont("Calibri",12,Font.NORMAL,Color.BLACK)));
						table.addCell(a1);
						table.addCell(a2);
						
						PdfPCell b1 =	new PdfPCell(new Paragraph("Patient Name: "+patientName ,FontFactory.getFont("Calibri",12,Font.NORMAL,Color.BLACK)));
						//PdfPCell b2 =	new PdfPCell(new Paragraph("Date : "+sdf.format(date) ,FontFactory.getFont("Calibri",12,Font.NORMAL,Color.BLACK)));
						PdfPCell b2 ;
						if(date!=null) {
							b2 =	new PdfPCell(new  Paragraph(""+sdf.format(date),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
						}else {
							b2 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
						}
						table.addCell(b1);
						table.addCell(b2);
						
						PdfPCell c1 =	new PdfPCell(new Paragraph("Doctor Name :  "+consultantName ,FontFactory.getFont("Calibri",12,Font.NORMAL,Color.BLACK)));
						PdfPCell c2 =	new PdfPCell(new Paragraph("Age/Gender :  "+AgeOrGender ,FontFactory.getFont("Calibri",12,Font.NORMAL,Color.BLACK)));
						table.addCell(c1);
						table.addCell(c2);
						
						document.add(table);
						document.add(new Paragraph("\n"));
						
						//float[] widths1={0.10f,0.45f,0.20f,0.25f,0.30f,0.15f,0.20f,0.20f,0.20f,0.20f,0.20f,0.20f,0.20f,0.20f,0.20f};
						float[] widths1={0.10f,0.45f,0.20f,0.20f,0.25f,0.30f,0.15f,0.20f,0.20f,0.20f,0.20f,0.20f,0.20f,0.20f,0.20f};
						float[] emptyWidths={0.10f,0.45f,0.20f,0.20f,0.25f,0.30f,0.15f,0.20f,0.40f,0.40f,0.40f,0.20f};
						PdfPTable table1 = new PdfPTable(widths1);
						table1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
						table1.setWidthPercentage(100);
						PdfPTable tableEmpty = new PdfPTable(emptyWidths);
						tableEmpty.setWidthPercentage(100);
						PdfPCell  e0 = new PdfPCell(new Paragraph("S.No" ,FontFactory.getFont("Calibri",8,Font.BOLD,Color.BLACK)));
						PdfPCell  e1 = new PdfPCell(new Paragraph("DESCRIPTION" ,FontFactory.getFont("Calibri",8,Font.BOLD,Color.BLACK)));
						PdfPCell  e2 = new PdfPCell(new Paragraph("SCH" ,FontFactory.getFont("Calibri",8,Font.BOLD,Color.BLACK)));
						PdfPCell  e3 = new PdfPCell(new Paragraph("Batch No" ,FontFactory.getFont("Calibri",8,Font.BOLD,Color.BLACK)));
						PdfPCell  e4 = new PdfPCell(new Paragraph("Exp. Date" ,FontFactory.getFont("Calibri",8,Font.BOLD,Color.BLACK)));
						PdfPCell  e5 = new PdfPCell(new Paragraph("Qty" ,FontFactory.getFont("Calibri",8,Font.BOLD,Color.BLACK)));
						PdfPCell  e6 = new PdfPCell(new Paragraph("Unit Price" ,FontFactory.getFont("Calibri",8,Font.BOLD,Color.BLACK)));
						PdfPCell  e7 = new PdfPCell(new Paragraph("Total" ,FontFactory.getFont("Calibri",8,Font.BOLD,Color.BLACK)));
						
						PdfPCell  f8 = new PdfPCell(new Paragraph("(%)" ,FontFactory.getFont("Calibri",8,Font.BOLD,Color.BLACK)));
						PdfPCell  f9 = new PdfPCell(new Paragraph("Amt" ,FontFactory.getFont("Calibri",8,Font.BOLD,Color.BLACK)));
						//PdfPCell  f10 = new PdfPCell(new Paragraph("SGST(%)" ,FontFactory.getFont("Calibri",10,Font.BOLD,Color.BLACK)));
						//PdfPCell  f11 = new PdfPCell(new Paragraph("SGST Amt" ,FontFactory.getFont("Calibri",8,Font.BOLD,Color.BLACK)));
						//PdfPCell  f12 = new PdfPCell(new Paragraph("IGST(%)" ,FontFactory.getFont("Calibri",8,Font.BOLD,Color.BLACK)));
						//PdfPCell  f13 = new PdfPCell(new Paragraph("IGST Amt" ,FontFactory.getFont("Calibri",8,Font.BOLD,Color.BLACK)));
						PdfPCell  f14 = new PdfPCell(new Paragraph("HSN Code" ,FontFactory.getFont("Calibri",8,Font.BOLD,Color.BLACK)));
						e0.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						e1.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						e2.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						e3.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						e4.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						e5.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						e6.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						e7.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						f8.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						f9.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						//f10.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						//f11.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						//f12.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						//f13.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						f14.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						e0.disableBorderSide(Rectangle.TOP);
						e1.disableBorderSide(Rectangle.TOP);
						e2.disableBorderSide(Rectangle.TOP);
						e3.disableBorderSide(Rectangle.TOP);
						e4.disableBorderSide(Rectangle.TOP);
						e5.disableBorderSide(Rectangle.TOP);
						e6.disableBorderSide(Rectangle.TOP);
						e7.disableBorderSide(Rectangle.TOP);
						f14.disableBorderSide(Rectangle.TOP);
						
						table1.addCell(e0);
						table1.addCell(e1);
						table1.addCell(f14);
						table1.addCell(e2);
						table1.addCell(e3);
						table1.addCell(e4);
						table1.addCell(e5);
						table1.addCell(e6);
						
						table1.addCell(f8);
						table1.addCell(f9);
						table1.addCell(f8);
						table1.addCell(f9);
						table1.addCell(f8);
						table1.addCell(f9);
						table1.addCell(e7);
						
						//document.add(table1);
						int sNo=0,qty=0;
						double mrp = 0.0,total=0.0,discAmnt=0.00,grandTotal = 0.0,rate=0.0,rateTot=0.0,grandRateTot=0.0,grandSgstFinal=0.0,grandCgstFinal=0.0,grandIgstFinal=0.0;
						Date expDate = null;
						String matDesc = "",batchNo = "";
						if(pharmacyReturnList!=null && pharmacyReturnList.size()>0){
							for (PharmacyStockIssueItemTbl pharmacy : pharmacyReturnList) {
								sNo = sNo+1;
								PdfPCell  e10 = new PdfPCell(new Paragraph(""+sNo ,FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK)));
								matDesc = "";
								if(pharmacy.getMsMatServiceHeaderSpTbl()!=null){
									matDesc = pharmacy.getMsMatServiceHeaderSpTbl().getMaterialDesc();
								}
								PdfPCell  e11 = new PdfPCell(new Paragraph(matDesc ,FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK)));
								//SCH
								PdfPCell  e12 = new PdfPCell(new Paragraph("" ,FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK)));
								batchNo = "";
								if(pharmacy.getBatchNo()!=null){
									batchNo =  pharmacy.getBatchNo();
								}
								PdfPCell  e13 = new PdfPCell(new Paragraph(batchNo ,FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK)));
								if(pharmacy.getExpDate()!=null){
									expDate =  pharmacy.getExpDate();
								}
								PdfPCell  e14 = new PdfPCell(new Paragraph(sdf.format(expDate) ,FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK)));
								qty = 0;
								mrp = 0;
								if(pharmacy.getConfirmQuantity()!=null && pharmacy.getReturnQuantity()!=null){
									qty = pharmacy.getConfirmQuantity()-pharmacy.getReturnQuantity();
								}else{
									qty = pharmacy.getConfirmQuantity();
								}
								PdfPCell  e15 = new PdfPCell(new Paragraph(""+qty ,FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK)));
								if(pharmacy.getMrp()!=null){
									mrp	= pharmacy.getMrp();
								}
								PdfPCell  e16 = new PdfPCell(new Paragraph(""+mrp ,FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK)));
								
								total 		= 	qty*mrp;
								grandTotal	=	grandTotal + total;
								
								//cgst per
								Double cgstPer=0.0,sgstPer=0.0,igstPer=0.0; 
								if(pharmacy.getCgstTaxId()!=null){
									cgstPer = pharmacy.getCgstTaxId().getTaxRate();
								}
								//sgstPer
								if(pharmacy.getSgstTaxId()!=null){
									sgstPer = pharmacy.getSgstTaxId().getTaxRate();
								}
								//igstPEr
								if(pharmacy.getIgstTaxId()!=null){
									igstPer = pharmacy.getIgstTaxId().getTaxRate();
								}
								//cgst amt
								double cgstAmt=0.0,sgstAmt=0.0,igstAmt=0.0,val=0.0;
								if(pharmacy.getReturnQuantity()!=null){
									if(pharmacy.getDiscPer()!=null){
										discAmnt	=	discAmnt + (Math.round(total*(pharmacy.getDiscPer()/100) * 100.0)/100.0);
									}
								}else{
									if(pharmacy.getDiscAmt()!=null){
										discAmnt	=	discAmnt + pharmacy.getDiscAmt();
									}
								}
								val =	(((qty*mrp)-discAmnt)/(100+sgstPer+cgstPer+igstPer)*100);
								cgstAmt 	=  ((val)*cgstPer)/100;
								sgstAmt 	=  ((val)*sgstPer)/100;
								igstAmt 	=  ((val)*igstPer)/100;
								String hsnCode="";
								if(pharmacy.getMsMatServiceHeaderSpTbl()!=null && pharmacy.getMsMatServiceHeaderSpTbl().getHsnCode()!=null && !pharmacy.getMsMatServiceHeaderSpTbl().getHsnCode().equals("")){
									hsnCode = pharmacy.getMsMatServiceHeaderSpTbl().getHsnCode();
								}
								if(pharmacy.getRateWiseAmt()!=null){
									rate = pharmacy.getRateWiseAmt();
								}
								rateTot = qty* rate;
								if(grandTotal>0){
								grandRateTot = grandRateTot+rateTot;
								grandSgstFinal = grandSgstFinal+sgstAmt;
								grandCgstFinal = grandCgstFinal+cgstAmt;
								grandIgstFinal = grandIgstFinal+igstAmt;
								}
								
								PdfPCell  e17 = new PdfPCell(new Paragraph(""+cgstPer ,FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK)));
								PdfPCell  f18 = new PdfPCell(new Paragraph(""+sgstPer ,FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK)));
								PdfPCell  f19 = new PdfPCell(new Paragraph(""+igstPer ,FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK)));
								PdfPCell  f20 = new PdfPCell(new Paragraph(""+df.format(cgstAmt) ,FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK)));
								PdfPCell  f21 = new PdfPCell(new Paragraph(""+df.format(sgstAmt),FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK)));
								PdfPCell  f22 = new PdfPCell(new Paragraph(""+df.format(igstAmt) ,FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK)));
								PdfPCell  f23 = new PdfPCell(new Paragraph(""+hsnCode ,FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK)));
								PdfPCell  f24 = new PdfPCell(new Paragraph(""+df.format(total) ,FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK)));
								
								e10.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
								e11.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
								e12.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
								e13.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
								e14.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
								e15.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
								e16.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
								e17.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
								
								table1.addCell(e10);
								table1.addCell(e11);
								table1.addCell(f23);
								table1.addCell(e12);
								table1.addCell(e13);
								table1.addCell(e14);
								table1.addCell(e15);
								table1.addCell(e16);
								table1.addCell(e17);
								table1.addCell(f20);
								table1.addCell(f18);
								table1.addCell(f21);
								table1.addCell(f19);
								table1.addCell(f22);
								table1.addCell(f24);
								
							}
							PdfPCell  d1 = new PdfPCell(new Paragraph(" ",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
							PdfPCell  cg = new PdfPCell(new Paragraph("CGST",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
							PdfPCell  sg = new PdfPCell(new Paragraph("SGST",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
							PdfPCell  ig = new PdfPCell(new Paragraph("IGST",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
							d1.disableBorderSide(Rectangle.BOTTOM);
							cg.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							sg.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							ig.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							tableEmpty.addCell(d1);
							tableEmpty.addCell(d1);
							tableEmpty.addCell(d1);
							tableEmpty.addCell(d1);
							tableEmpty.addCell(d1);
							tableEmpty.addCell(d1);
							tableEmpty.addCell(d1);
							tableEmpty.addCell(d1);
							tableEmpty.addCell(cg);
							tableEmpty.addCell(sg);
							tableEmpty.addCell(ig);
							tableEmpty.addCell(d1);
							
							document.add(tableEmpty);
						}
						document.add(table1);
						
						
						float[] widths2 = {0.55f,0.30f,0.15f};
						PdfPTable table2 = new PdfPTable(widths2);        
						table2.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
						table2.setWidthPercentage(100);
						
						PdfPTable table525 = new PdfPTable(widths2);        
						table2.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
						table2.setWidthPercentage(100);
						if(grandTotal>0){
							
							//subtotal
							PdfPCell  m11  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
							PdfPCell  m21  =new PdfPCell(new Paragraph("Sub Total",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
							PdfPCell  m31  =new PdfPCell(new Paragraph(""+df.format(grandTotal),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
							m31.disableBorderSide(Rectangle.BOX);
							m21.disableBorderSide(Rectangle.BOX);
							m11.disableBorderSide(Rectangle.BOX);
							table525.addCell(m11);
							table525.addCell(m21);
							table525.addCell(m31);
							
							//Discount
							PdfPCell  m111  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
							PdfPCell  m211  =new PdfPCell(new Paragraph("Discount",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
							PdfPCell  m311  =new PdfPCell(new Paragraph(""+df.format(discAmnt),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
							m311.disableBorderSide(Rectangle.BOX);
							m211.disableBorderSide(Rectangle.BOX);
							m111.disableBorderSide(Rectangle.BOX);
							table525.addCell(m111);
							table525.addCell(m211);
							table525.addCell(m311);
							
							//Total Bill Value
							PdfPCell  m1111  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
							PdfPCell  m2111  =new PdfPCell(new Paragraph("Tot Bill Value",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
							PdfPCell  m3111  =new PdfPCell(new Paragraph(""+df.format(Math.round(grandTotal-discAmnt)),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
							m3111.disableBorderSide(Rectangle.BOX);
							m2111.disableBorderSide(Rectangle.BOX);
							m1111.disableBorderSide(Rectangle.BOX);
							table525.addCell(m1111);
							table525.addCell(m2111);
							table525.addCell(m3111);
							
							document.add(table525);
							//document.add(new Paragraph("_________________________________________________________________________"));
							//document.add(new Paragraph("\n"));
							float[] widthsDR20 = {0.55f};
							PdfPTable table221 = new PdfPTable(widthsDR20);        
							table221.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
							table221.setWidthPercentage(100);
							
							PdfPCell  k11  = new PdfPCell(new Paragraph("",FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
							k11.disableBorderSide(Rectangle.RIGHT);
							k11.disableBorderSide(Rectangle.LEFT);
							k11.disableBorderSide(Rectangle.BOTTOM);
							table221.addCell(k11);
							
							document.add(table221);
								
							
							
						PdfPCell  f1  = new PdfPCell(new Paragraph("",FontFactory.getFont("Calibri",10,Font.NORMAL,Color.BLACK)));
						PdfPCell  f2  = new PdfPCell(new Paragraph("Net Amount",FontFactory.getFont("Calibri",10,Font.BOLD,Color.BLACK)));
						PdfPCell  f3  = new PdfPCell(new Paragraph(""+df.format(grandTotal-grandIgstFinal-grandCgstFinal-grandSgstFinal-discAmnt),FontFactory.getFont("Calibri",10,Font.BOLD,Color.BLACK)));
						f3.disableBorderSide(Rectangle.BOX);
						f2.disableBorderSide(Rectangle.BOX);
						f1.disableBorderSide(Rectangle.BOX);
						table2.addCell(f1);
						table2.addCell(f2);
						table2.addCell(f3);
						}else{
							PdfPCell  f1  = new PdfPCell(new Paragraph("",FontFactory.getFont("Calibri",10,Font.NORMAL,Color.BLACK)));
							PdfPCell  f2  = new PdfPCell(new Paragraph("Net Amount",FontFactory.getFont("Calibri",10,Font.BOLD,Color.BLACK)));
							PdfPCell  f3  = new PdfPCell(new Paragraph(""+df.format(grandTotal),FontFactory.getFont("Calibri",10,Font.BOLD,Color.BLACK)));
							f3.disableBorderSide(Rectangle.BOX);
							f2.disableBorderSide(Rectangle.BOX);
							f1.disableBorderSide(Rectangle.BOX);
							table2.addCell(f1);
							table2.addCell(f2);
							table2.addCell(f3);
						}
						
						//cgsttot
						PdfPCell  f101  = new PdfPCell(new Paragraph("",FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
						PdfPCell  f20  = new PdfPCell(new Paragraph("CGST Amount",FontFactory.getFont("Calibri",10,Font.BOLD,Color.BLACK)));
						PdfPCell  f30  = new PdfPCell(new Paragraph(""+df.format(grandCgstFinal),FontFactory.getFont("Calibri",10,Font.BOLD,Color.BLACK)));
						f30.disableBorderSide(Rectangle.BOX);
						f20.disableBorderSide(Rectangle.BOX);
						f101.disableBorderSide(Rectangle.BOX);
						table2.addCell(f101);
						table2.addCell(f20);
						table2.addCell(f30);
						//sgsttot
						PdfPCell  f111  = new PdfPCell(new Paragraph("",FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
						PdfPCell  f21  = new PdfPCell(new Paragraph("SGST Amount",FontFactory.getFont("Calibri",10,Font.BOLD,Color.BLACK)));
						PdfPCell  f31  = new PdfPCell(new Paragraph(""+df.format(grandSgstFinal),FontFactory.getFont("Calibri",10,Font.BOLD,Color.BLACK)));
						f31.disableBorderSide(Rectangle.BOX);
						f21.disableBorderSide(Rectangle.BOX);
						f111.disableBorderSide(Rectangle.BOX);
						table2.addCell(f111);
						table2.addCell(f21);
						table2.addCell(f31);
						//igsttot
						if(grandIgstFinal>0){
							PdfPCell  f121  = new PdfPCell(new Paragraph("",FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
							PdfPCell  f22 = new PdfPCell(new Paragraph("IGST Amount",FontFactory.getFont("Calibri",10,Font.BOLD,Color.BLACK)));
							PdfPCell  f32  = new PdfPCell(new Paragraph(""+df.format(grandIgstFinal),FontFactory.getFont("Calibri",10,Font.BOLD,Color.BLACK)));
							f32.disableBorderSide(Rectangle.BOX);
							f22.disableBorderSide(Rectangle.BOX);
							f121.disableBorderSide(Rectangle.BOX);
							table2.addCell(f121);
							table2.addCell(f22);
							table2.addCell(f32);
						}
						/*PdfPCell  g1  = new PdfPCell(new Paragraph("",FontFactory.getFont("Calibri",10,Font.NORMAL,Color.BLACK)));
						PdfPCell  g2  = new PdfPCell(new Paragraph("Discount",FontFactory.getFont("Calibri",10,Font.BOLD,Color.BLACK)));
						PdfPCell  g3  = new PdfPCell(new Paragraph(""+df.format(discAmnt),FontFactory.getFont("Calibri",10,Font.BOLD,Color.BLACK)));
						g3.disableBorderSide(Rectangle.BOX);
						g2.disableBorderSide(Rectangle.BOX);
						g1.disableBorderSide(Rectangle.BOX);
						table2.addCell(g1);
						table2.addCell(g2);
						table2.addCell(g3);*/
						
						PdfPCell  h1  = new PdfPCell(new Paragraph("",FontFactory.getFont("Calibri",10,Font.NORMAL,Color.BLACK)));
						PdfPCell  h2  = new PdfPCell(new Paragraph("Total Amount",FontFactory.getFont("Calibri",10,Font.BOLD,Color.BLACK)));
						PdfPCell  h3  = new PdfPCell(new Paragraph(""+df.format(Math.round(grandTotal-discAmnt)),FontFactory.getFont("Calibri",12,Font.BOLD,Color.BLACK)));
						h3.disableBorderSide(Rectangle.BOX);
						h2.disableBorderSide(Rectangle.BOX);
						h1.disableBorderSide(Rectangle.BOX);
						table2.addCell(h1);
						table2.addCell(h2);
						table2.addCell(h3);
						document.add(table2);
						
						document.add(new Paragraph("\n"));
						Paragraph i1 =new  Paragraph("Received with Thanks From "+patientName+" an amount of Rs "+df.format(Math.round(grandTotal-discAmnt))+" /-",FontFactory.getFont("Calibri",10,Font.NORMAL,Color.BLACK));
						document.add(i1);
						
						float[] widths3 = {100};
						PdfPTable table3 = new PdfPTable(widths3);
						table3.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
						table3.setWidthPercentage(100);
						PdfPCell j3 = new PdfPCell(new  Paragraph(""+genBy,FontFactory.getFont("Calibri",12,Font.NORMAL,Color.BLACK)));
						j3.disableBorderSide(Rectangle.BOX);
						j3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						table3.addCell(j3);
						document.add(table3);
						
						document.add(new Paragraph("\n"));
						//Paragraph para1 =new  Paragraph("Note: 1. Goods will not be taken back after 90 days from date of purchase",FontFactory.getFont("Calibri",10,Font.NORMAL,Color.BLACK));
						Paragraph para1 =new  Paragraph("Note: 1. Goods will not be taken back after 7 days from date of purchase",FontFactory.getFont("Calibri",10,Font.NORMAL,Color.BLACK));
						para1.setAlignment(Paragraph.ALIGN_LEFT);
						document.add(para1);
						Paragraph para2 =new  Paragraph("2. Medications stored in fridge, once sold will not be taken back",FontFactory.getFont("Calibri",10,Font.NORMAL,Color.BLACK));
						para2.setAlignment(Paragraph.ALIGN_LEFT);
						document.add(para2);
						document.add(new Paragraph("\n"));
						//Paragraph para3 =new  Paragraph("Thank you for choosing Continental Hospitals.",FontFactory.getFont("Calibri",10,Font.NORMAL,Color.BLACK));
						Paragraph para3 =new  Paragraph("Thank you for choosing "+util.getHospitals()+".",FontFactory.getFont("Calibri",10,Font.NORMAL,Color.BLACK));
						para3.setAlignment(Paragraph.ALIGN_CENTER);
						document.add(para3);
						
						document.close();
					}catch(Exception e){
						session.getTransaction().rollback();
						util.printStackTraceMessage(e);
						log.equals(e);
					}finally{
						if(session.isOpen()){
							session.close();
						}
					}
					return receiptId;
				}
}