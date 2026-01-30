package com.cgsl.neura.administration;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;

import org.apache.log4j.Logger;
import org.hibernate.Session;

import com.cgsl.neura.bean.BookBedTbl;
import com.cgsl.neura.bean.ConditionRecordsServiceTbl;
import com.cgsl.neura.bean.MasterBedTbl;
import com.cgsl.neura.bean.SearchBedInputVO;
import com.cgsl.neura.bean.TransferBedOutputVO;
import com.cgsl.neura.bean.TurnAroundConsTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.Utility;

@SuppressWarnings({"rawtypes","unchecked"})
public class TransferBedDAO {
	org.apache.log4j.Logger log							=	Logger.getLogger(TransferBedDAO.class);
	Utility util 										= 	Utility.getInstance();
	/**
	 * @param vo
	 * @return book bed list
	 */
	public ArrayList search(SearchBedInputVO vo) {
		ArrayList list = null;
		ArrayList bookList = null;
		String age="";
		Session session					= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			boolean firstClause 			= 	true;
			StringBuffer queryBuf  = new StringBuffer(" from BookBedTbl b ");
			if(vo.getPatientID()!=null && !vo.getPatientID().equals("")){	
				queryBuf.append(" where b.patientDetailsTbl.patientId='"+vo.getPatientID()+"'");
	            firstClause 				= 	false;
			}
   			if(vo.getBookingID()!=null && !vo.getBookingID().equals("")){	
   				queryBuf.append(firstClause ? " where " : " and ");
		  		queryBuf.append(" b.bookingId='"+vo.getBookingID()+"'");
		        firstClause 				= 	false;
			}	
			queryBuf.append("and b.episodeDetailsTbl.status='open'");
			String hqlQuery = queryBuf.toString();
			bookList  = (ArrayList)session.createQuery(hqlQuery).list();
			if(bookList!=null && bookList.size()>0){
				list = new ArrayList();
				Iterator it = bookList.iterator();
				TransferBedOutputVO tvo = null;
				while(it.hasNext()){
					
					BookBedTbl book = (BookBedTbl)it.next();
				//Ajay
					ArrayList<TurnAroundConsTbl> tactbl = (ArrayList<TurnAroundConsTbl>) session.createQuery("from TurnAroundConsTbl t where t.episodeDetailsTbl.episodeId "
							+ "='"+book.getEpisodeDetailsTbl().getEpisodeId()+"'").list();
					
					tvo = new TransferBedOutputVO();
					tvo.setBookingID(book.getBookingId());
					tvo.setLineID(book.getLineId());
					tvo.setPatientID(book.getPatientDetailsTbl().getPatientId());
					tvo.setPatientName(book.getPatientDetailsTbl().getFirstName());
					tvo.setBedID(book.getMasterBedTbl().getBedId().toString());
					tvo.setBedName(book.getMasterBedTbl().getBedName());
					tvo.setFromDate(book.getDateFrom());
					tvo.setToDate(book.getDateTo());
					if(tactbl!=null && tactbl.get(0).getEmpDetailsTbl()!=null){
					tvo.setDoctorID(tactbl.get(0).getEmpDetailsTbl().getEmployeeId());
					tvo.setDocName(util.getDoctorFullName(tactbl.get(0).getEmpDetailsTbl()));
					}else{
						tvo.setDoctorID(book.getEmpDetailsTbl().getEmployeeId());
						tvo.setDocName(util.getDoctorFullName(book.getEmpDetailsTbl()));	
					}
					tvo.setGender(book.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc());
					tvo.setRateTypeName(book.getMasterRateTypeTbl().getRateTypeDesc());
					if(book.getPatientDetailsTbl().getDob()!=null){
						SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
						SimpleDateFormat sdf1 = new SimpleDateFormat(util.getDateFormat());
						age = util.convertDatetoAge(sdf1.format(sdf.parse(book.getPatientDetailsTbl().getDob().toString())));
					}
					tvo.setAge(age);
					list.add(tvo);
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
		return list;
	}
		
	/**
	 * @param vo
	 * @return bookbed vo
	 */
	public ArrayList getBookingIDDetails(SearchBedInputVO vo) {
		ArrayList list = new ArrayList();
		Session session					= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			list = (ArrayList)session.createQuery("from BookBedTbl b where b.bookingId='"+vo.getSelectedBookingID()+"' and b.lineId="+vo.getLineID()+"").list();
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
		return list;
	}
	/**
	 * @param bedID
	 * @return i
	 */
	public int updateBedStatus(int bedID,String status,Session currentSession) {
		int i = 0;
		if(currentSession!=null){
			try {
				i = (int)currentSession.createQuery("update MasterBedTbl  b set b.currentStatus='"+status+"' where b.bedId="+bedID+"").executeUpdate();
			} 
			catch (Exception e) {
				currentSession.getTransaction().rollback();
				log.error(e);
			}
		}else{
			currentSession = HibernateUtil.getSessionFactory().openSession();
			try {
				currentSession.beginTransaction();	
				i									=	(int)currentSession.createQuery("update MasterBedTbl  b set b.currentStatus='"+status+"' where b.bedId="+bedID+"").executeUpdate();
				currentSession.getTransaction().commit();
			} 
			catch (Exception e) {
				currentSession.getTransaction().rollback();
				log.error(e);
			}finally{
				if(currentSession.isOpen()){
					currentSession.close();
				}
			}
		}
		return i;
	}
	/**
	 * @param bedID,ratetypeId,bookingId
	 * @return flag
	 */
	
	public ConditionRecordsServiceTbl getServicesList(MasterBedTbl bed,BookBedTbl book){
		ConditionRecordsServiceTbl con			=	new ConditionRecordsServiceTbl();
		
		return con;
	}
	public boolean InsertbedAmountForNewBed(BookBedTbl sourceBed,ConditionRecordsServiceTbl inCon,UserProfilesTbl user,Date serverDate){
		boolean insertFlag						=	false;
		return insertFlag;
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
	public void updateDeleteFlagOfPreviousBed(String episodeId,Session currentSession) {
		if(currentSession!=null){
			try {
				currentSession.createQuery("update EpisodeServiceRenderedTbl set deleteFlag=0,confirmedQty=0,serviceAvail=0,cancelledByWhom='AutoCancellation',cancelledRemarks='Due to Bed Transfer' where episodeDetailsTbl.episodeId='"+episodeId+"' and msMatServiceHeaderSpTbl.materialServiceSpId='BEDC000001' and deleteFlag=1 and generatedDate='"+util.getCurrentServerDate()+"'").executeUpdate();
			} 
			catch (Exception e) {
				currentSession.getTransaction().rollback();
				log.error(e);
			}
		}else{
			currentSession = HibernateUtil.getSessionFactory().openSession();
			try {
				currentSession.beginTransaction();	
				currentSession.createQuery("update EpisodeServiceRenderedTbl set deleteFlag=0,confirmedQty=0,serviceAvail=0,cancelledByWhom='AutoCancellation',cancelledRemarks='Due to Bed Transfer' where episodeDetailsTbl.episodeId='"+episodeId+"' and msMatServiceHeaderSpTbl.materialServiceSpId='BEDC000001' and deleteFlag=1 and generatedDate='"+util.getCurrentServerDate()+"'").executeUpdate();
				currentSession.getTransaction().commit();
			} 
			catch (Exception e) {
				currentSession.getTransaction().rollback();
				log.error(e);
			}finally{
				if(currentSession.isOpen()){
					currentSession.close();
				}
			}
		}
	}
	public void updateDeleteFlagOfCommonServices(String episodeId,Session currentSession) {
		if(currentSession!=null){
			try {
				currentSession.createQuery("update EpisodeServiceRenderedTbl set deleteFlag=0,confirmedQty=0,serviceAvail=0,cancelledByWhom='AutoCancellation',cancelledRemarks='Due to Bed Transfer' where episodeDetailsTbl.episodeId='"+episodeId+"' and msMatServiceHeaderSpTbl.materialServiceSpId in ('FEES00055','INTV00001') and deleteFlag=1 and generatedDate='"+util.getCurrentServerDate()+"'").executeUpdate();
			} 
			catch (Exception e) {
				currentSession.getTransaction().rollback();
				log.error(e);
			}
		}else{
			currentSession = HibernateUtil.getSessionFactory().openSession();
			try {
				currentSession.beginTransaction();	
				currentSession.createQuery("update EpisodeServiceRenderedTbl set deleteFlag=0,confirmedQty=0,serviceAvail=0,cancelledByWhom='AutoCancellation',cancelledRemarks='Due to Bed Transfer' where episodeDetailsTbl.episodeId='"+episodeId+"' and msMatServiceHeaderSpTbl.materialServiceSpId in ('FEES00055','INTV00001') and deleteFlag=1 and generatedDate='"+util.getCurrentServerDate()+"'").executeUpdate();
				currentSession.getTransaction().commit();
			} 
			catch (Exception e) {
				currentSession.getTransaction().rollback();
				log.error(e);
			}finally{
				if(currentSession.isOpen()){
					currentSession.close();
				}
			}
		}
	}
	public String getOldBedBookingDetailsId(String patientId,String episodeId) {
		String id="";
		Session session					= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			Object obj = session.createQuery("select e.serviceRenderedId from EpisodeServiceRenderedTbl e where e.patientDetailsTbl.patientId='"+patientId+"' and e.episodeDetailsTbl.episodeId='"+episodeId+"' and e.serviceAvail='1' and e.msMatServiceHeaderSpTbl.materialServiceSpId='BEDC000001' order by e.generatedTime desc").setMaxResults(1).uniqueResult();
			if(obj!=null){
				id = obj.toString();
			}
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
		return id;
	}
	
//updatePreviousBedDetails
	public void updatePreviousBedDetails(String patientId,String episodeId,Integer bedId,String genBy,Date genDate) {
		Session session = HibernateUtil.getSessionFactory().openSession();
		String curTime = util.getCurrentServerDate()+" "+util.getCurrentServerTime();
		try {
			session.beginTransaction();	
			session.createQuery("update EpisodeServiceRenderedTbl e set e.masterBedTbl.bedId='"+bedId+"',e.generatedBy='"+genBy+"',e.generatedDate='"+util.getCurrentServerDate()+"',e.generatedTime='"+curTime+"',e.captureFrom='TransferBed' where e.episodeDetailsTbl.episodeId='"+episodeId+"'and e.patientDetailsTbl.patientId='"+patientId+"' ").executeUpdate();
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
	}
}