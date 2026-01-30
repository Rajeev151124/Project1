package com.cgsl.neura.bloodBank;

import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
@SuppressWarnings({"unchecked"})
public class DiscardWLDAO {
	Utility util							=	Utility.getInstance();
	org.apache.log4j.Logger log				=	Logger.getLogger(DonationDetailsDAO.class);

	public EntityWithPageCount stockAvailableDiscard(String bloodGrpType,String componentId,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String datFormat) {
		boolean firstClause 				= 	false;
		List<Object[]> screeningList		= 	null;
		int listSize							=	0;
	
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();
			StringBuffer queryBuf  	= 	new StringBuffer("select b.compSplitId,b.donationDetailsTbl.preDonorDetailsTbl.donorRegTbl.masterBloodGroupTbl.bloodGroupDesc,b.donationDetailsTbl.preDonorDetailsTbl.preDonorId,b.msMatServiceHeaderSpTbl.materialDesc,b.dateOfExpiry from BbComponentSplittingTbl b ");
			queryBuf.append(" where b.quantity>0 and b.status!='discard' ");
			if(bloodGrpType != null && !bloodGrpType.equals("")) {
				queryBuf.append(" and b.donationDetailsTbl.preDonorDetailsTbl.donorRegTbl.masterBloodGroupTbl.bloodGroupId = '"+bloodGrpType+"'");
				firstClause 		= 	false;
			}
			if(componentId != null && !componentId.equals("")) {
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" b.msMatServiceHeaderSpTbl.materialServiceSpId = '"+componentId+"'");
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and ((UPPER(b.donationDetailsTbl.preDonorDetailsTbl.donorRegTbl.masterBloodGroupTbl.bloodGroupDesc) like '%"+searchString+"%')  or (UPPER(b.msMatServiceHeaderSpTbl.materialDesc) like '%"+searchString+"%') or (UPPER(b.donationDetailsTbl.preDonorDetailsTbl.preDonorId) like '%"+searchString+"%') or (UPPER(to_char(b.compSplitId)) like '%"+searchString+"%')   )");
			}
			switch(sortColumn) {
				case 0:
					queryBuf.append(" order by b.compSplitId "+sortDirection+"");
					break;
				case 1:
					queryBuf.append(" order by b.donationDetailsTbl.preDonorDetailsTbl.donorRegTbl.masterBloodGroupTbl.bloodGroupDesc "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by b.msMatServiceHeaderSpTbl.materialDesc"+sortDirection+"");
					break;	
				case 3:
					queryBuf.append(" order by b.donationDetailsTbl.preDonorDetailsTbl.preDonorId "+sortDirection+"");
					break;
			}
			StringBuffer queryBuf1  		= 	new StringBuffer("select count(b.compSplitId) from BbComponentSplittingTbl b  where b.quantity>0 and b.status!='discard'");
			if(bloodGrpType != null && !bloodGrpType.equals("")) {
				queryBuf1.append(" and b.donationDetailsTbl.preDonorDetailsTbl.donorRegTbl.masterBloodGroupTbl.bloodGroupId = '"+bloodGrpType+"'");
				firstClause 		= 	false;
			}
			if(componentId != null && !componentId.equals("")) {
				queryBuf1.append(firstClause ? " where " : " and ");
				queryBuf1.append(" b.msMatServiceHeaderSpTbl.materialServiceSpId = '"+componentId+"'");
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(" and ((UPPER(b.donationDetailsTbl.preDonorDetailsTbl.donorRegTbl.masterBloodGroupTbl.bloodGroupDesc) like '%"+searchString+"%')  or (UPPER(b.msMatServiceHeaderSpTbl.materialDesc) like '%"+searchString+"%') or (UPPER(b.donationDetailsTbl.preDonorDetailsTbl.preDonorId) like '%"+searchString+"%')or (UPPER(to_char(b.compSplitId)) like '%"+searchString+"%') )");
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
}
