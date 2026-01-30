package com.cgsl.neura.bloodBank;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
@SuppressWarnings({"unchecked","unlikely-arg-type"})
public class PostIssueWLDAO {
	org.apache.log4j.Logger log		=	Logger.getLogger(PreDonationDAO.class);
	Utility 	util				=	Utility.getInstance();
	
	public EntityWithPageCount searchPostIssuedWL(Date fromDate,Date toDate,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String datFormat) {
		SimpleDateFormat sdf						=	new SimpleDateFormat(datFormat);
		List<Object[]> screeningList		= 	null;
		Date   tDate = null;
		int listSize							=	0;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("select b.patientDetailsTbl.patientId,b.patientDetailsTbl.firstName,b.patientDetailsTbl.lastName,b.patientDetailsTbl.masterBloodGroupTbl.bloodGroupDesc,b.bbComponentSplittingTbl.donationDetailsTbl.preDonorDetailsTbl.preDonorId,b.bbComponentSplittingTbl.donationDetailsTbl.donorRegTbl.firstName,b.bbComponentSplittingTbl.donationDetailsTbl.donorRegTbl.lastName,b.bbComponentSplittingTbl.donationDetailsTbl.masterBloodGroupTbl.bloodGroupDesc,b.component,b.issuedQty,b.issueStatus,b.generatedBy,b.generatedDate,b.bbIssueId,b.bbComponentSplittingTbl.compSplitId from BloodBankIssueTbl b ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" where b.generatedDate >= '"+sdf.format(fromDate)+"' and b.generatedDate <= '"+sdf.format(tDate)+"'");
			}else{
				queryBuf.append(" where b.generatedDate >= '"+util.getCurrentServerDate()+"'");
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and ((UPPER(b.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(b.patientDetailsTbl.firstName) like '%"+searchString+"%') "
						        + "or (UPPER(b.patientDetailsTbl.lastName) like '%"+searchString+"%')  "
					      	    + "or (UPPER(b.patientDetailsTbl.masterBloodGroupTbl.bloodGroupDesc) like '%"+searchString+"%')  "
								+ "or (UPPER(b.bbComponentSplittingTbl.donationDetailsTbl.preDonorDetailsTbl.preDonorId) like '%"+searchString+"%')  "
								+ "or (UPPER(b.bbComponentSplittingTbl.donationDetailsTbl.donorRegTbl.firstName) like '%"+searchString+"%') "
								+ "or (UPPER(b.bbComponentSplittingTbl.donationDetailsTbl.masterBloodGroupTbl.bloodGroupDesc) like '%"+searchString+"%') or (UPPER(b.component) like '%"+searchString+"%') "
								+ "or (UPPER(b.generatedBy) like '%"+searchString+"%') or (UPPER(to_char(b.issuedQty)) like '%"+searchString+"%') "
								+ "or (UPPER(b.issueStatus) like '%"+searchString+"%') or (UPPER(to_char(b.generatedDate)) like '%"+searchString+"%')"
								+ "or (UPPER(to_char(b.bbIssueId)) like '%"+searchString+"%') or (UPPER(to_char(b.bbComponentSplittingTbl.compSplitId)) like '%"+searchString+"%') )");
			}
			switch(sortColumn) {
				case 0:
					queryBuf.append(" order by b.patientDetailsTbl.patientId "+sortDirection+"");
					break;
					
				case 1:
					queryBuf.append(" order by b.patientDetailsTbl.firstName "+sortDirection+"");
					break;	
				case 2:
					queryBuf.append(" order by b.bbComponentSplittingTbl.donationDetailsTbl.donorRegTbl.donorId "+sortDirection+"");
					break;
					
				case 3:
					queryBuf.append(" order by b.bbComponentSplittingTbl.donationDetailsTbl.donorRegTbl.firstName "+sortDirection+"");
					break;
				case 4:
					queryBuf.append(" order by b.component "+sortDirection+"");
					break;
				case 5:
					queryBuf.append(" order by b.generatedBy "+sortDirection+"");
					break;	
				case 6:
					queryBuf.append(" order by b.generatedDate "+sortDirection+"");
					break;	
			}
			StringBuffer queryBuf1  		= 	new StringBuffer("select count(b.patientDetailsTbl.patientId) from BloodBankIssueTbl b ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf1.append(" where b.generatedDate >= '"+sdf.format(fromDate)+"' and b.generatedDate <= '"+sdf.format(tDate)+"'");
			}else{
				queryBuf1.append(" where b.generatedDate >= '"+util.getCurrentServerDate()+"'");
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(" and ((UPPER(b.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(b.patientDetailsTbl.firstName) like '%"+searchString+"%') "
						        + "or (UPPER(b.patientDetailsTbl.lastName) like '%"+searchString+"%')  "
					      	    + "or (UPPER(b.patientDetailsTbl.masterBloodGroupTbl.bloodGroupDesc) like '%"+searchString+"%')  "
								+ "or (UPPER(b.bbComponentSplittingTbl.donationDetailsTbl.preDonorDetailsTbl.preDonorId) like '%"+searchString+"%')  "
								+ "or (UPPER(b.bbComponentSplittingTbl.donationDetailsTbl.donorRegTbl.firstName) like '%"+searchString+"%') "
								+ "or (UPPER(b.bbComponentSplittingTbl.donationDetailsTbl.masterBloodGroupTbl.bloodGroupDesc) like '%"+searchString+"%') or (UPPER(b.component) like '%"+searchString+"%') "
								+ "or (UPPER(b.generatedBy) like '%"+searchString+"%') or (UPPER(to_char(b.issuedQty)) like '%"+searchString+"%') "
								+ "or (UPPER(b.issueStatus) like '%"+searchString+"%') or (UPPER(to_char(b.generatedDate)) like '%"+searchString+"%')"
								+ "or (UPPER(to_char(b.bbIssueId)) like '%"+searchString+"%') or (UPPER(to_char(b.bbComponentSplittingTbl.compSplitId)) like '%"+searchString+"%') )");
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
	
	public boolean updateReactionDetails(String splitId,Long reactionId,String comments,String reportedBy) {
		boolean flag 						= 	false;
		Session session					= 	HibernateUtil.getSessionFactory().openSession();
		try {			
			session.beginTransaction();
			String hqlQuery 				= 	"update BbComponentSplittingTbl bb set bb.masterReactionTypeTbl.reactionId = '"+reactionId+"',bb.comments = '"+comments+"',bb.reportedBy = '"+reportedBy+"' where compSplitId = '"+splitId+"'";
			Query queryobj 					=	session.createQuery(hqlQuery);
			int i 							=	queryobj.executeUpdate();
			session.getTransaction().commit();
			if(i>0) {
				flag 						=	true;
			}
		} catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
		         if(session.isOpen()){
			session.close();
		         }
		}
		return flag;
	}

}
