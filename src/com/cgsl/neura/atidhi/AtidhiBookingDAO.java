package com.cgsl.neura.atidhi;
import java.awt.Color;
import java.io.FileOutputStream;
import java.text.DecimalFormat;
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
import com.cgsl.neura.bean.AtidhiBookRoomTbl;
import com.cgsl.neura.bean.AtidhiPaymentDetailsTbl;
import com.cgsl.neura.bean.AtidhiRefundDetailsTbl;
import com.cgsl.neura.bean.BookBedTbl;
import com.cgsl.neura.bean.MasterBedTbl;
import com.cgsl.neura.bean.MasterFloorTbl;
import com.cgsl.neura.bean.MasterNursingStationTbl;
import com.cgsl.neura.bean.MasterRateTypeTbl;
import com.cgsl.neura.bean.MsCustomerSpTbl;
import com.cgsl.neura.bean.MsServicePackRateTbl;
import com.cgsl.neura.bean.NursingCategoryAssgnTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.dao.UtilityDAO;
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

/**
 * @author rajababu and sandy
 * @version
 */
@SuppressWarnings({"unchecked","rawtypes","deprecation","unlikely-arg-type"})
public class AtidhiBookingDAO {
	org.apache.log4j.Logger log			=	Logger.getLogger(AtidhiBookingDAO.class);
	UtilityDAO udao						= 	UtilityDAO.getInstance();
	Utility util 						= 	Utility.getInstance();
	SimpleDateFormat sdf				=	new SimpleDateFormat(util.getDateFormat());
	SimpleDateFormat sdf1 				=   new SimpleDateFormat("dd/MM/yyyy");
	/**
	 * @param vo
	 * @return bed list
	 */
	public ArrayList searchBedView(String floorId,String buildingId) {
		ArrayList mainList				=	new ArrayList();
		MasterBedTbl bed = null;
		MasterRateTypeTbl rateType = null;
		MasterFloorTbl floor = null;
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			List nurActivityList = session.createQuery("select nursingStationId,nursingStationDesc from MasterNursingStationTbl where masterFloorTbl.floorId="+floorId+" ").list();
			Iterator nurIt = nurActivityList.iterator();
			while(nurIt.hasNext()){
				MasterNursingStationTbl mNurse = new MasterNursingStationTbl();
				Object[] nursingObj = (Object[])nurIt.next();
				mNurse.setNursingStationId(Integer.valueOf(nursingObj[0].toString()));
				mNurse.setNursingStationDesc(nursingObj[1].toString());
				List catList=session.createQuery("select n.masterRateTypeTbl.rateTypeId,n.masterRateTypeTbl.rateTypeDesc,n.masterNursingStationTbl.masterFloorTbl.floorId,n.masterNursingStationTbl.masterFloorTbl.floorDesc from NursingCategoryAssgnTbl n where n.masterNursingStationTbl.nursingStationId="+mNurse.getNursingStationId()+" ").list();
				Iterator catIt = catList.iterator();
				ArrayList finalList	= new ArrayList();
				while(catIt.hasNext()){
					NursingCategoryAssgnTbl nuCat = new NursingCategoryAssgnTbl();
					Object[] nurCatObj = (Object[])catIt.next();
					rateType = new MasterRateTypeTbl();
					rateType.setRateTypeId(Integer.valueOf(nurCatObj[0].toString()));
					rateType.setRateTypeDesc(nurCatObj[1].toString());
					nuCat.setMasterRateTypeTbl(rateType);
					floor = new MasterFloorTbl();
					floor.setFloorId(Integer.valueOf(nurCatObj[2].toString()));
					floor.setFloorDesc(nurCatObj[3].toString());
					nuCat.setMasterFloorTbl(floor);
					List bedFList = new ArrayList();
					List bedList = session.createQuery("select bedId,bedName,currentStatus from MasterBedTbl where nursingCategoryTbl.masterRateTypeTbl.rateTypeId="+nuCat.getMasterRateTypeTbl().getRateTypeId()+" and nursingCategoryTbl.masterNursingStationTbl.nursingStationId="+mNurse.getNursingStationId()+"").list();
					Iterator bedIt = bedList.iterator();
					while(bedIt.hasNext()){
						bed  = new MasterBedTbl();
						Object[] bedObj = (Object[])bedIt.next();
						bed.setBedId(Integer.valueOf(bedObj[0].toString()));
						bed.setBedName(bedObj[1].toString());
						bed.setCurrentStatus(bedObj[2].toString());
						if(bed.getCurrentStatus().equalsIgnoreCase("B") || bed.getCurrentStatus().equalsIgnoreCase("O")){
							AtidhiBookRoomTbl book = (AtidhiBookRoomTbl)session.createQuery("from AtidhiBookRoomTbl b where b.masterBedTbl.bedId='"+bed.getBedId()+"' and b.status='Open' ").uniqueResult();
							if(book!=null && book.getPatientDetailsTbl()!=null){
								bed.setPat(book.getPatientDetailsTbl());
							}
							if(book!=null && book.getEpisodeDetailsTbl()!=null){
								bed.setEpisode(book.getEpisodeDetailsTbl());
							}
						}
						bedFList.add(bed);
					}
					ArrayList bedsList	=  	new ArrayList(bedFList);
					nuCat.setBed(bedsList);
					finalList.add(nuCat);
				}
				ArrayList nuCat = new ArrayList(finalList);
				mNurse.setNurseCat(nuCat);
				mainList.add(mNurse);
			}
			session.getTransaction().commit();
		}catch (Exception e) {
			util.printStackTraceMessage(e);
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return mainList;
	}
	/**
	 * @param fdate
	 * @param tdate
	 * @param pid
	 * @param tblname
	 * @return list of booking bed or waiting bed
	 */
	public boolean checkingPatientID(String fdate,String tdate,String pid,String tblname) {
		boolean flag = false ;
		ArrayList list = null;
		Session session = HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			if(tblname.equalsIgnoreCase("AtidhiBookRoomTbl")){
				list = (ArrayList)session.createQuery("select b.bookingId from "+tblname+" b where b.patientDetailsTbl.patientId='"+pid+"' and status='Open' ").list();
			} else if(tblname.equalsIgnoreCase("WaitBedTbl")){
				list							=	(ArrayList)session.createQuery("from "+tblname+" b where "+util.getDateFunction()+"(b.dateTo)>='"+sdf.format(sdf1.parse(fdate))+"' and "+util.getDateFunction()+"(b.dateFrom)<='"+sdf.format(sdf1.parse(tdate))+"' and b.patientDetailsTbl.patientId='"+pid+"'").list();		
			}
			if(list!=null && list.size()>0){
				flag = true;
			}
			session.getTransaction().commit();
		}catch (Exception e) {
			session.beginTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return flag;
	}
	public boolean checkBedStatus(int bedId){
		boolean flag = false;
		Session session = null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			String currentStatus = (String)session.createQuery("select currentStatus from MasterBedTbl where bedId='"+bedId+"' ").uniqueResult();
			if(currentStatus!=null && currentStatus.equalsIgnoreCase("A")){
				flag = true;
			}
		} catch (Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session!=null && session.isOpen()){
				session.close();
			}
		}
		return flag;
	}
	/**
	 * @param bedID
	 * @return i
	 */
	public int updateBedStatus(int bedID,String status) {
		int i = 0;
		Session session 					= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			i									=	(int)session.createQuery("update MasterBedTbl  b set b.currentStatus='"+status+"' where b.bedId="+bedID+"").executeUpdate();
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
	 * @param bedID
	 * @return i
	 */
	public int updateAtidhiDetails(int athidiId,String roomNo,String currentRoomChargest,Double totalAmt) {
		int i = 0;
		Session session 					= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			i									=	(int)session.createQuery("update AtidhiDetailsTbl  b set b.roomCharge='"+currentRoomChargest+"',b.roomNo='"+roomNo+"',b.totalAmt='"+totalAmt+"',b.advanceToPaid='"+totalAmt+"' where b.atidhiBookedId="+athidiId+"").executeUpdate();
			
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
	 * @param roomName
	 * @return i
	 */
	public int updateRoomStatus(Integer roomNo,String status) {
		int i = 0;
		Session session 					= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			i									=	(int)session.createQuery("update MasterBedTbl  b set b.currentStatus='"+status+"' where b.bedId="+roomNo+" ").executeUpdate();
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
	 * @param roomName
	 * @return i
	 */
	public int updateAtidhiStatus(String bookingId,String status) {
		int i = 0;
		Session session 					= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			i									=	(int)session.createQuery("update AtidhiDetailsTbl  b set b.status='"+status+"' where b.atidhiBookRoomTbl.bookingId='"+bookingId+"'").executeUpdate();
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
	 * @param patientId
	 * @return i
	 */
	public int deleteAtidhiBook(String patientId){
		int i									=	0;
		Session	session = null;
		try {
			session 					= 	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();	
			String usql							=	"delete from AtidhiDetailsTbl b where b.mrTrClNo='"+patientId+"'";
			i									=	session.createQuery(usql).executeUpdate(); 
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
	 * @param patientId
	 * @return i
	 */
	public int deleteBookRoom(String patientId){
		int i									=	0;
		Session	session = null;
		try {
			session 					= 	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();	
			String usql							=	"delete from AtidhiBookRoomTbl b where b.patientDetailsTbl.patientId='"+patientId+"'";
			i									=	session.createQuery(usql).executeUpdate(); 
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
	
	public int getGlAccountFromPaymentMode(Integer paymentModeId){
		int glAcNo=0;
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			Integer glNo				=	(Integer)session.createQuery("select msGlAccountSpTbl.glAccountSpId from MasterPaymentModeTbl where paymentModeId="+paymentModeId+"").uniqueResult();
			if(glNo!=null){
				glAcNo					=	glNo;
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
		return glAcNo;
	}
	public EntityWithPageCount searchAtidhi(Date fromDate,Date toDate,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String datFormat) {
		SimpleDateFormat sdf				=	new SimpleDateFormat(datFormat);
		List<Object[]> screeningList		= 	null;
		Date   tDate = null;
		int listSize						=	0;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("select p.atidhiBookedId,p.atidhiBookRoomTbl.bookingId,p.patientDetailsTbl.patientId,concat(' ',p.patientDetailsTbl.firstName,concat(' ',p.patientDetailsTbl.lastName)),p.attendName,p.roomNo,p.noDaysStay,p.advanceToPaid,p.advancePaid,p.totalAmt,p.roomCharge,p.generatedTime,p.episodeDetailsTbl.episodeId from AtidhiDetailsTbl p where p.status='Open' ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and p.generatedDate >= '"+sdf.format(fromDate)+"' and p.generatedDate <= '"+sdf.format(tDate)+"'");
			}else{
				queryBuf.append(" and p.generatedDate <= '"+util.getCurrentServerDate()+"'");
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and (UPPER(p.atidhiBookRoomTbl.bookingId) like '%"+searchString+"%') or (UPPER(p.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(p.patientDetailsTbl.firstName) like '%"+searchString+"%')   or (UPPER(p.attendName) like '%"+searchString+"%') or  (UPPER(p.episodeDetailsTbl.episodeId) like '%"+searchString+"%'))");
			}
			switch(sortColumn) {
				case 0:
					queryBuf.append(" order by p.atidhiBookedId "+sortDirection+"");
					break;
				case 1:
					queryBuf.append(" order by p.atidhiBookRoomTbl.bookingId "+sortDirection+"");
					break;	
				case 2:
					queryBuf.append(" order by p.patientDetailsTbl.patientId "+sortDirection+"");
					break;
				case 3:
					queryBuf.append(" order by p.patientDetailsTbl.firstName "+sortDirection+"");
					break;
				case 4:
					queryBuf.append(" order by p.attendName "+sortDirection+"");
					break;
				case 7:
					queryBuf.append(" order by p.advanceToPaid "+sortDirection+"");
					break;	
				case 9:
					queryBuf.append(" order by p.totalAmt "+sortDirection+"");
					break;	
				case 10:
					queryBuf.append(" order by p.episodeDetailsTbl.episodeId "+sortDirection+"");
					break;
			}
			
			StringBuffer queryBuf1  		= 	new StringBuffer("select count(p.atidhiBookedId) from AtidhiDetailsTbl p where p.status='Open' ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf1.append(" and p.generatedDate >= '"+sdf.format(fromDate)+"' and p.generatedDate <= '"+sdf.format(tDate)+"'");
			}else{
				queryBuf1.append(" and p.generatedDate <= '"+util.getCurrentServerDate()+"'");
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(" and ((UPPER(p.atidhiBookRoomTbl.bookingId) like '%"+searchString+"%') or (UPPER(p.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(p.patientDetailsTbl.firstName) like '%"+searchString+"%')   or (UPPER(p.attendName) like '%"+searchString+"%') or (UPPER(p.episodeDetailsTbl.episodeId) like '%"+searchString+"%')");
			}
			Long size				=   (Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(size!=null){
				listSize			=	size.intValue();
			}
			String query			=	queryBuf.toString();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<Object[]>) qry.list();
			session.getTransaction().commit();
		} catch(Exception e) {
			util.printStackTraceMessage(e);
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return new EntityWithPageCount(screeningList,listSize);
	}
	public ArrayList getRoomChargeByRateTypeId(String custActGroup, String serviceId,String customerId,String payerTarrif,String doctorId,Integer rateType,Double interPatCat,MsCustomerSpTbl custObj){
		ArrayList list			=	new ArrayList();
		ArrayList<MsServicePackRateTbl> filterlist	=	new ArrayList<MsServicePackRateTbl>();
		ArrayList<MsServicePackRateTbl> fianlList	=	new ArrayList<MsServicePackRateTbl>();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			if(serviceId!=null && !serviceId.equals("")){
				if("Z010".equals(custActGroup)){ //Self
					list 	=	(ArrayList)session.createQuery("from MsServicePackRateTbl c where "+util.getDateFunction()+"(c.validFrom)<='"+util.getCurrentServerDate()+"' and c.msMatServiceHeaderSpTbl.materialServiceSpId='"+serviceId+"' and c.msCustomerSpTbl.customerSpCode='0110000006' and c.masterRateTypeTbl.rateTypeId="+rateType).list();//Self
					if(list!=null && list.size()>0){
					   filterlist	=	list;
					}
				}else{
					list 	=	(ArrayList)session.createQuery("from MsServicePackRateTbl c where "+util.getDateFunction()+"(c.validFrom)<='"+util.getCurrentServerDate()+"' and c.msMatServiceHeaderSpTbl.materialServiceSpId='"+serviceId+"' and c.msCustomerSpTbl.customerSpCode='"+payerTarrif+"'  and c.masterRateTypeTbl.rateTypeId="+rateType).list();
					if(list!=null && list.size()>0){
						filterlist	=	list;
					}
				}
			}
			if(filterlist!=null && filterlist.size()>0){
				Iterator itr	=	filterlist.iterator();
				while (itr.hasNext()) {
					MsServicePackRateTbl type = (MsServicePackRateTbl) itr.next();
					Double price					=	type.getCharge();
					type.setCharge(price);
					fianlList.add(type);
				}
			}
		}catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return fianlList;
	}

	/**
	 * @param bookingId
	 * @return currentCharge
	 */
	public Double getRoomChargeForTransfer(String bookingId){
		Double roomCharge = null;
		Session	session = null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();	
			roomCharge = (Double)session.createQuery("select  currentRoomCharge from AtidhiTransferRoomTbl b where b.atidhiBookRoomTbl.bookingId='"+bookingId+"' order by b.transferingId desc").setMaxResults(1).uniqueResult(); 
			session.getTransaction().commit();
		}catch (Exception e) { 
			e.printStackTrace();
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return roomCharge;
		
	}

	//added by varshini
	public EntityWithPageCount searchPreBookingBedsForCancel( Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		List<BookBedTbl> screeningList 	= 	null;
		int size	=	0;
		Session session  				=	HibernateUtil.getSessionFactory().openSession();		
		try{				
			session.beginTransaction();
			StringBuffer queryBuf = new StringBuffer(" from AtidhiBookRoomTbl b where b.bookingId not in (select atidhiBookRoomTbl.bookingId from AtidhiDetailsTbl where status='Open') and b.status='Open' " );
			StringBuffer queryBuf1 = new StringBuffer("select count(bookingId) from AtidhiBookRoomTbl where bookingId not in (select atidhiBookRoomTbl.bookingId from AtidhiDetailsTbl where status='Open') and status='Open' " );
			switch(sortColumn) {
				case 0:
					String sortD=sortDirection.equals("asc") ? "desc" : "asc";
					queryBuf.append(" order by b.bookingId "+sortD+"");
					break;
				case 1:
					queryBuf.append(" order by b.patientDetailsTbl.patientId "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by b.patientDetailsTbl.firstName "+sortDirection+"");
					break;
				case 4:
					queryBuf.append(" order by b.patientDetailsTbl.masterGenderTbl.genderDesc "+sortDirection+"");
					break;
				case 5:
					queryBuf.append(" order by b.masterBedTbl.bedName "+sortDirection+"");
					break;
				case 6:
					queryBuf.append(" order by b.masterRateTypeTbl.rateTypeDesc "+sortDirection+"");
					break;
				case 7:
					queryBuf.append(" order by b.masterBedTbl.nursingCategoryTbl.masterFloorTbl.floorDesc "+sortDirection+"");
					break;	
			}
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			String query	=	queryBuf.toString();
			Query qry		=	session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList 	= 	(List<BookBedTbl>) qry.list();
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
		return new EntityWithPageCount(screeningList, size);
	}
	/**
	 * @param bookingId
	 * @return currentCharge
	 */
	public String getReceiptId(int atidhiDetailsId){
		Session	session = null;
		String receiptId = "";
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();	
			receiptId = (String)session.createQuery("select  receiptId from AtidhiPaymentDetailsTbl b where b.atidhiDetailsTbl.atidhiBookedId='"+atidhiDetailsId+"' order by b.generatedDate desc").setMaxResults(1).uniqueResult(); 
			session.getTransaction().commit();
		}catch (Exception e) { 
			e.printStackTrace();
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return receiptId;
		
	}
	//Added by rajababu for print atidhi refund
	public int printForAtidhiRefund(int refundId,HttpServletRequest request,String path){
		HttpSession session = request.getSession(false);
		UserProfilesTbl user = (UserProfilesTbl)session.getAttribute("LoginDetails");
		Session hSession  = HibernateUtil.getSessionFactory().openSession();
		ArrayList<AtidhiRefundDetailsTbl> atidhiRefundList = null;
		SimpleDateFormat sdf1 = new SimpleDateFormat("dd/MM/yyyy HH:mm");
		DecimalFormat df = new DecimalFormat("#0.00");
		try{
			long serverTime 					    =	System.currentTimeMillis(); 
			java.util.Date resultdate 			    =	new java.util.Date(serverTime);
			String patientId = "",patientName = "",episodeId = "",doctorName = "";
			double totalRefundAmount = 0;
			hSession.beginTransaction();
			atidhiRefundList = (ArrayList<AtidhiRefundDetailsTbl>) hSession.createQuery("from AtidhiRefundDetailsTbl a where a.atidhiRefundId='"+refundId+"'").list();
			hSession.getTransaction().commit();
			if(atidhiRefundList!=null && atidhiRefundList.size()>0){
				for (int i = 0; i < atidhiRefundList.size(); i++) {
					AtidhiRefundDetailsTbl atidhiRefund = atidhiRefundList.get(i);
					if(atidhiRefund.getPatientDetailsTbl()!=null){
						patientId = atidhiRefund.getPatientDetailsTbl().getPatientId();
						patientName = util.getPatientFullName(atidhiRefund.getPatientDetailsTbl());
					}
					if(atidhiRefund.getEpisodeDetailsTbl()!=null){
						episodeId = atidhiRefund.getEpisodeDetailsTbl().getEpisodeId();
						if(atidhiRefund.getEpisodeDetailsTbl().getEmpDetailsTbl()!=null)
							doctorName = util.getDoctorFullName(atidhiRefund.getEpisodeDetailsTbl().getEmpDetailsTbl());
					}
					if(atidhiRefund.getTotalRefundAmount()!=null){
						totalRefundAmount = atidhiRefund.getTotalRefundAmount();
					}
					break;
				}
			}
			//pdf code
			com.lowagie.text.Document document 		=	 new com.lowagie.text.Document(PageSize.A4, 50, 50, 30, 30);
			String str 				=	 path;
			str 					=	 str+"/Prints/AtidhiRefundBill"+refundId+".pdf";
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
			//n1M1.addElement(pa1);	
			n1M1.addElement(pa11);	
			n1M1.addElement(pa12);
			//tableH.addCell(n1M1);
			PdfPCell n11HHImg1 = new PdfPCell();
	    	n11HHImg1.setBorder(PdfPCell.NO_BORDER);
			tableH.addCell(n11HHImg1);
		    document.add(tableH);
		    document.add(new Paragraph("\n"));
			
			String reportName	=	"ATIDHI REFUND VOUCHER";
			Paragraph pForm3			=	new Paragraph(reportName ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
			pForm3.setAlignment(Paragraph.ALIGN_CENTER);
			document.add(pForm3);
			document.add(new Paragraph("\n"));
			
			 float[] widths={0.28f,0.35f,0.25f,0.35f};
  			 PdfPTable table = new PdfPTable(widths);
  			 table.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
  			 table.setWidthPercentage(100);
  			 PdfPCell a1 =	new PdfPCell(new Paragraph("MR No:" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
  			 PdfPCell a2 =	new PdfPCell(new Paragraph(""+patientId,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
  			 PdfPCell a3 =	new PdfPCell(new Paragraph("IP No :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
  			 PdfPCell a4 =	new PdfPCell(new Paragraph(""+episodeId,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
  			 a1.disableBorderSide(Rectangle.BOX);
  			 a2.disableBorderSide(Rectangle.BOX);
  			 a3.disableBorderSide(Rectangle.BOX);
  			 a4.disableBorderSide(Rectangle.BOX);
  			 table.addCell(a1);
  			 table.addCell(a2);
  			 table.addCell(a3);
  			 table.addCell(a4);
  			 PdfPCell b1 =	new PdfPCell(new  Paragraph("Patient Name :",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
  			 PdfPCell b2 =	new PdfPCell(new  Paragraph(""+patientName,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
  			 PdfPCell b3 =	new PdfPCell(new  Paragraph("Refund No  :",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
  			 PdfPCell b4 =	new PdfPCell(new  Paragraph(""+refundId,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
  			 b1.disableBorderSide(Rectangle.BOX);
  			 b2.disableBorderSide(Rectangle.BOX);
  			 b3.disableBorderSide(Rectangle.BOX);
  			 b4.disableBorderSide(Rectangle.BOX);
  			 table.addCell(b1);
  			 table.addCell(b2);
  			 table.addCell(b3);
  			 table.addCell(b4);
  			 PdfPCell c1 =	new PdfPCell(new  Paragraph("Doctor :",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
  			 PdfPCell c2 =	new PdfPCell(new Paragraph(""+doctorName,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
  			 PdfPCell c3 =	new PdfPCell(new  Paragraph("Refund Date:",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
  			 PdfPCell c4 =	new PdfPCell(new  Paragraph(""+sdf1.format(resultdate),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
  			 c1.disableBorderSide(Rectangle.BOX);
  			 c2.disableBorderSide(Rectangle.BOX);
  			 c3.disableBorderSide(Rectangle.BOX);
  			 c4.disableBorderSide(Rectangle.BOX);
  			 table.addCell(c1);
  			 table.addCell(c2);
  			 table.addCell(c3);
  			 table.addCell(c4);
  		     document.add(table);
  			
  		     document.add(new Paragraph("\n"));
  			 float[] widths1={0.90f,0.10f};
  			 PdfPTable table1 = new PdfPTable(widths1);
  			 table1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
  			 table1.setWidthPercentage(100);
  			 PdfPCell a21 =	new PdfPCell(new Paragraph(""+"Particulars",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
  			 PdfPCell a41 =	new PdfPCell(new Paragraph(""+"Amount",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
  			 a21.disableBorderSide(Rectangle.BOX);
  			 a41.disableBorderSide(Rectangle.BOX);
  			 table1.addCell(a21);
  			 table1.addCell(a41);
  			 document.add(table1);
  			 document.add(new Paragraph("_____________________________________________________________________________"));
  			
  			 float[] widths2={0.90f,0.10f};
  			 PdfPTable table2 = new PdfPTable(widths2);
  			 table2.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
  			 table2.setWidthPercentage(100);
  			 PdfPCell a22 =	new PdfPCell(new Paragraph("ATIDHI BILL SETTLEMENT REFUND AMOUNT" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
  			 PdfPCell a23 =	new PdfPCell(new Paragraph(""+df.format(totalRefundAmount),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
  			 a22.disableBorderSide(Rectangle.BOX);
  			 a23.disableBorderSide(Rectangle.BOX);
  			 table2.addCell(a22);
  			 table2.addCell(a23);
  			 document.add(table2);
  			 document.add(new Paragraph("                                                                                                                               "+"__________"));
  			
			 Paragraph i1 =new  Paragraph("Total            "+df.format(totalRefundAmount),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			 i1.setAlignment(Paragraph.ALIGN_RIGHT);
			 document.add(i1);
			 document.add(new Paragraph("                                                                                                                               "+"__________"));
			
			 document.add(new Paragraph("\n"));
  			 Paragraph pForm44			=	new Paragraph("Cashier : "+" "+util.getDoctorFullName(user.getEmpDetailsTbl()),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
  			 pForm44.setAlignment(Paragraph.ALIGN_RIGHT);
  			 document.add(pForm44);
			
			document.close();
		}catch(Exception e){
			hSession.getTransaction().rollback();
			util.printStackTraceMessage(e);
			log.equals(e);
		}finally{
			if(hSession.isOpen()){
				hSession.close();
			}
		}
		return refundId;
	}

	//added by varshini
	public String numberToword(int n, String ch) {
        String s="";
    	String one[] = {" ", " One", " Two", " Three", " Four", " Five", " Six", " Seven", " Eight", " Nine", " Ten", " Eleven", " Twelve", " Thirteen", " Fourteen", "Fifteen", " Sixteen", " Seventeen", " Eighteen", " Nineteen"
        };
        String ten[] = {" ", " ", " Twenty", " Thirty", " Forty", " Fifty", " Sixty", " Seventy", " Eighty", " Ninety"};
        if (n > 19) {
        	s=s+ten[n / 10] +""+ one[n % 10];
        } else {
        	s=s+one[n];
        }
        if (n > 0) {
        	s=s+ch;
        }
        return s; 
    }
    
    public  String convertNumToWord(Integer n) {
    	String s ="";
    	s=numberToword((n / 1000000000)," Hundred");
    	s=s+numberToword((n / 10000000) % 100, " Crore");
    	s=s+numberToword(((n / 100000) % 100), " Lakh");
    	s=s+numberToword(((n / 1000) % 100), " Thousand");
    	s=s+numberToword(((n / 100) % 10), " Hundred");
    	s=s+numberToword((n % 100), " ");
    	return s;
    }
    //added by varshini
	public String getAtidhiPaymentBill(String id,HttpServletRequest request) {
		ArrayList<Object[]> list2				=	null;
  		AtidhiPaymentDetailsTbl paymentDetails  =  (AtidhiPaymentDetailsTbl)util.getObject("AtidhiPaymentDetailsTbl", "receiptId", id, 0, 0);
  		String  patientId                       =  "";
  		String  episodeId	                    =  "";
  		String	patientName	                    =  "";
  		String	date                            =  "";
  		String	time                            =  "";
  		String	age	                            =  "";
  		String	gender                          =  "";
  		String  genderAge                       =  "";
  		String	roomNo		                    =  "";
  		String	doctorName	                    =  "";
  		Double	totalAmount                     =  0.0;
  		Double  discount						=  0.0;
  		Double  totalBillAmount					=  0.0;
  		SimpleDateFormat     sdf                =  new SimpleDateFormat("dd-MM-yyyy");
  		SimpleDateFormat     sdf1               =  new SimpleDateFormat(util.getDateFormat());
  		SimpleDateFormat  dateAndTime           =  new SimpleDateFormat("HH:mm");
  		try{
  		  if(paymentDetails!=null){
  			 if(paymentDetails.getPatientDetailsTbl()!=null && paymentDetails.getPatientDetailsTbl().getPatientId()!=null){
  				 patientId   =  paymentDetails.getPatientDetailsTbl().getPatientId();	 
  	    	 }	
  			 if(paymentDetails.getEpisodeDetailsTbl()!=null && paymentDetails.getEpisodeDetailsTbl().getEpisodeId()!=null){
  				 episodeId   =   paymentDetails.getEpisodeDetailsTbl().getEpisodeId();	 
  	    	 }
  			 if(paymentDetails.getPatientDetailsTbl()!=null ){
  				 patientName =  util.getPatientFullName(paymentDetails.getPatientDetailsTbl());	 
  	    	 }	
  			 if(paymentDetails.getGeneratedDate()!=null){
 				 date        =  sdf.format(paymentDetails.getGeneratedDate());
 		     }
  			 if(paymentDetails.getGeneratedTime()!=null){
  				 time        =  dateAndTime.format(paymentDetails.getGeneratedTime());
  		     }	
  			 if(paymentDetails.getPatientDetailsTbl()!=null && paymentDetails.getPatientDetailsTbl().getDob()!=null){
  				String[] splited = util.convertDatetoAge(sdf1.format(paymentDetails.getPatientDetailsTbl().getDob())).split("\\s+");//Split the string by Spaces
				if(splited.length>=2){
					age = splited[0]+" "+splited[1];
				}
  			 if(paymentDetails.getPatientDetailsTbl().getMasterGenderTbl()!=null && paymentDetails.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()!=null ){
  				 gender      =  paymentDetails.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc();	 
  				if(gender.equals("Male")){
					genderAge	=	"M";
				}else if(gender.equals("Female")){
					genderAge	=	"F";}
  			 }	
  			 if(paymentDetails.getAtidhiDetailsTbl()!=null && paymentDetails.getAtidhiDetailsTbl().getAtidhiBookRoomTbl()!=null && paymentDetails.getAtidhiDetailsTbl().getAtidhiBookRoomTbl().getMasterRateTypeTbl()!=null){
  				roomNo = paymentDetails.getAtidhiDetailsTbl().getAtidhiBookRoomTbl().getMasterRateTypeTbl().getRateTypeDesc()+"-";
  			 }
  			 if(paymentDetails.getAtidhiDetailsTbl()!=null && paymentDetails.getAtidhiDetailsTbl().getRoomNo()!=null ){
 				 roomNo      =  roomNo+""+paymentDetails.getAtidhiDetailsTbl().getRoomNo();	 
 	    	 }
  			 if(paymentDetails.getEpisodeDetailsTbl()!=null && paymentDetails.getEpisodeDetailsTbl().getEmpDetailsTbl()!=null ){
  				 doctorName  =  util.getDoctorFullName(paymentDetails.getEpisodeDetailsTbl().getEmpDetailsTbl());	 
  	    	 }
  			 if(paymentDetails.getTotalAmount()!=null ){
  				totalAmount  =  paymentDetails.getTotalAmount();	 
  	    	 }
  			if(paymentDetails.getAtidhiDetailsTbl().getDiscount()!=null ){
  				discount  =  paymentDetails.getAtidhiDetailsTbl().getDiscount();	 
  	    	 }
  			totalBillAmount		= totalAmount+discount;
  			//pdf code
  			 com.lowagie.text.Document document 		=	 new com.lowagie.text.Document(PageSize.A4, 50, 50, 30, 30);
  			 String str 				=	 request.getRealPath("/");
  			 str 					=	 str+"/Prints/AtidhiPaymentBill"+id+".pdf";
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
  			 String header="In Patient Receipt";
  			 Paragraph pForm			=	new Paragraph(header ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
  			 pForm.setAlignment(Paragraph.ALIGN_CENTER);
  			 document.add(pForm);
  			 String header1="Receipt No";
  			 Paragraph pFormNo			=	new Paragraph(header1+" "+" "+" "+id ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
  			 pFormNo.setAlignment(Paragraph.ALIGN_CENTER);
  			 document.add(pFormNo);  
  			 document.add(new Paragraph("\n"));
  			 float[] widths={0.28f,0.35f,0.25f,0.35f};
  			 PdfPTable table = new PdfPTable(widths);
  			 table.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
  			 table.setWidthPercentage(100);
  			 PdfPCell a1 =	new PdfPCell(new Paragraph("MR No:" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
  			 PdfPCell a2 =	new PdfPCell(new Paragraph(""+patientId,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
  			 PdfPCell a3 =	new PdfPCell(new Paragraph("IP No :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
  			 PdfPCell a4 =	new PdfPCell(new Paragraph(""+episodeId,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
  			 a1.disableBorderSide(Rectangle.BOX);
  			 a2.disableBorderSide(Rectangle.BOX);
  			 a3.disableBorderSide(Rectangle.BOX);
  			 a4.disableBorderSide(Rectangle.BOX);
  			 table.addCell(a1);
  			 table.addCell(a2);
  			 table.addCell(a3);
  			 table.addCell(a4);
  			 PdfPCell b1 =	new PdfPCell(new  Paragraph("Patient Name :",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
  			 PdfPCell b2 =	new PdfPCell(new  Paragraph(""+patientName,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
  			 PdfPCell b3 =	new PdfPCell(new  Paragraph("Date/Time :",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
  			 PdfPCell b4 =	new PdfPCell(new  Paragraph(""+date+" / "+time,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
  			 b1.disableBorderSide(Rectangle.BOX);
  			 b2.disableBorderSide(Rectangle.BOX);
  			 b3.disableBorderSide(Rectangle.BOX);
  			 b4.disableBorderSide(Rectangle.BOX);
  			 table.addCell(b1);
  			 table.addCell(b2);
  			 table.addCell(b3);
  			 table.addCell(b4);
  			 PdfPCell c1 =	new PdfPCell(new  Paragraph("Age/Gender :",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
  			 PdfPCell c2 =	new PdfPCell(new Paragraph(""+age+" / "+genderAge,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
  			 PdfPCell c3 =	new PdfPCell(new  Paragraph("Ward/Room/Bed:",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
  			 PdfPCell c4 =	new PdfPCell(new  Paragraph(""+roomNo,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
  			 c1.disableBorderSide(Rectangle.BOX);
  			 c2.disableBorderSide(Rectangle.BOX);
  			 c3.disableBorderSide(Rectangle.BOX);
  			 c4.disableBorderSide(Rectangle.BOX);
  			 table.addCell(c1);
  			 table.addCell(c2);
  			 table.addCell(c3);
  			 table.addCell(c4);
  			 PdfPCell  d1 =	new PdfPCell(new  Paragraph("Doctor :",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
 			 PdfPCell d2 =	new PdfPCell(new Paragraph(""+doctorName,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
 			 PdfPCell d3 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
 			 PdfPCell d4 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
 			 d1.disableBorderSide(Rectangle.BOX);
 			 d2.disableBorderSide(Rectangle.BOX);
 			 d3.disableBorderSide(Rectangle.BOX);
 			 d4.disableBorderSide(Rectangle.BOX);
 			 table.addCell(d1);
 			 table.addCell(d2);
 			 table.addCell(d3);
 			 table.addCell(d4);
  		     document.add(table);
  			
  		     document.add(new Paragraph("\n"));
             float[] widths1={0.85f,0.15f};
 
			 PdfPTable table1 = new PdfPTable(widths1);
			 table1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			 table1.setWidthPercentage(100);
			 PdfPCell a11 =	new PdfPCell(new Paragraph("Particulars" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			 PdfPCell a21 =	new PdfPCell(new Paragraph("Amount",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			 a11.disableBorderSide(Rectangle.BOX);
			 a21.disableBorderSide(Rectangle.BOX);
			 table1.addCell(a11);
			 table1.addCell(a21);
			 document.add(table1);
  			 document.add(new Paragraph("______________________________________________________________________"));
  			 float[] widths2={0.85f,0.15f};
  			 PdfPTable table2 = new PdfPTable(widths2);
  			 table2.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
  			 table2.setWidthPercentage(100);
  			if(paymentDetails.getAtidhiDetailsTbl().getDiscount() == null ){
  				PdfPCell a22 =	new PdfPCell(new Paragraph("ATIDHI BILL" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
  	  			 PdfPCell a24 =	new PdfPCell(new Paragraph(""+totalAmount,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
  	  			 a22.disableBorderSide(Rectangle.BOX);
  	  			 a24.disableBorderSide(Rectangle.BOX);
  	  			 table2.addCell(a22);
  	  			 table2.addCell(a24);
  			}
  			else{
  				 PdfPCell a22 =	new PdfPCell(new Paragraph("ATIDHI BILL" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
 	  			 PdfPCell a24 =	new PdfPCell(new Paragraph(""+totalBillAmount,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
 	  			 a22.disableBorderSide(Rectangle.BOX);
 	  			 a24.disableBorderSide(Rectangle.BOX);
 	  			 table2.addCell(a22);
 	  			 table2.addCell(a24);
  				 PdfPCell a122 =	new PdfPCell(new Paragraph("DISCOUNT AMOUNT" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
  	 			 PdfPCell a124 =	new PdfPCell(new Paragraph(""+discount,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
  	 			 a122.disableBorderSide(Rectangle.BOX);
  	 			 a124.disableBorderSide(Rectangle.BOX);
  	 			 table2.addCell(a122);
  	 			 table2.addCell(a124);
  	 			 }
  			
  			 document.add(table2);
  			 document.add(new Paragraph("                                          "+"_________________________________________________"));
  			 float[] widths3={0.15f,0.35f,0.35f,0.15f};
  			 PdfPTable table3 = new PdfPTable(widths3);
  			 table3.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
  			 table3.setWidthPercentage(100);
  			 PdfPCell a33 =	new PdfPCell(new Paragraph("" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
 			 PdfPCell a34 =	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
  			 PdfPCell a35 =	new PdfPCell(new Paragraph("Amount Paid" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
  			 PdfPCell a36 =	new PdfPCell(new Paragraph(""+totalAmount,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
  			 a33.disableBorderSide(Rectangle.BOX);
  			 a34.disableBorderSide(Rectangle.BOX);
  			 a35.disableBorderSide(Rectangle.BOX);
  			 a36.disableBorderSide(Rectangle.BOX);
  			 table3.addCell(a33);
 			 table3.addCell(a34);
  			 table3.addCell(a35);
  			 table3.addCell(a36);
  			 document.add(table3);
  			 
  			 document.add(new Paragraph("\n"));
  			 document.add(new Paragraph("\n"));
  			 int roundAmt1		        =	totalAmount.intValue();
			 String	convert		        =	convertNumToWord(roundAmt1);
			 convert			        =	"Rs"+convert+"Only";
  			 Paragraph pForm33			=	new Paragraph(""+convert ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
  			 pForm.setAlignment(Paragraph.ALIGN_LEFT);
  			 document.add(pForm33);
  			document.add(new Paragraph("\n"));
  			list2	=	(ArrayList<Object[]>)getMultiPaymentDetailsAtidhi(id);
  			String amtInfo = "";
  			if(list2!=null && list2.size()>0){
  				for (Object[] objects : list2) {
  					if(amtInfo.equals("")){
						if(objects.length>0 && objects[0]!=null && objects.length>1&& objects[1]!=null){
							amtInfo =  objects[0].toString()+" : "+objects[1].toString();
						}
					}else{
						if(objects.length>0 && objects[0]!=null && objects.length>1&& objects[1]!=null){
							amtInfo =  amtInfo+"\n"+objects[0].toString()+" : "+objects[1].toString();
						}
					}
				}
  				list2.clear();
  			}
  			Paragraph pForm34			=	new Paragraph(amtInfo,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
			pForm34.setAlignment(Paragraph.ALIGN_LEFT);
  			document.add(pForm34);
  			document.close();
  		  }	
  		 }
  	  }catch(Exception e){
		util.printStackTraceMessage(e);
		log.error(e);
		e.printStackTrace();
		
  	  }
  		return id;
  	}
	//  sahu
	public ArrayList<Object[]> getMultiPaymentDetailsAtidhi(String receiptId){
		ArrayList<Object[]> list	=	null;
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			list=(ArrayList<Object[]>)session.createQuery(" select a.masterPaymentModeTbl.paymentModeDesc,a.amount from AtidhiMultiModePaymentDetailsTbl a where a.atidhiPaymentDetailsTbl.receiptId='"+receiptId+ "' ").list();
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
			list	=	null;
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return list;
	}
private void printStackTraceMessage(Exception e) {
	// TODO Auto-generated method stub
	
}
	

}
