package com.cgsl.neura.bloodBank;

import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.BbComponentSplittingTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
@SuppressWarnings({"unchecked","rawtypes"})
public class BloodBankStockAvailableDAO {
	Utility util							=	Utility.getInstance();
	org.apache.log4j.Logger log				=	Logger.getLogger(DonationDetailsDAO.class);
	public ArrayList stockAvailableReport(String bloodGrpType,String componentId) {
		ArrayList<BbComponentSplittingTbl> list	=	null;
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			StringBuffer queryBuf  	= 	new StringBuffer("select b.materialDesc,sum(a.quantity),min(a.dateOfExpiry) from BbComponentSplittingTbl a,MsMatServiceHeaderSpTbl b where a.msMatServiceHeaderSpTbl.materialServiceSpId=b.materialServiceSpId group by b.materialDesc");
			queryBuf.append(" order by b.generatedDate desc ");
			String hqlQuery 		= 	queryBuf.toString();
			list					=(ArrayList<BbComponentSplittingTbl>)session.createQuery(hqlQuery).list();
			session.getTransaction().commit();
		}catch (Exception e) {	
			log.error(e);
			session.getTransaction().rollback();
	    }finally{
			if(session.isOpen()){session.close();}
		}
		return list;
	}

	public EntityWithPageCount stockAvailable(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String datFormat) {
		List<Object[]> screeningList		= 	null;
		List<Object[]> screeningListSize 	= 	null;
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();
			
			StringBuffer queryBuf  	= 	new StringBuffer("select b.materialServiceSpId,b.materialDesc,sum(a.quantity),min(a.dateOfExpiry) from BbComponentSplittingTbl a,MsMatServiceHeaderSpTbl b where a.msMatServiceHeaderSpTbl.materialServiceSpId=b.materialServiceSpId and a.quantity>0 and a.status in('Screened','Unscreened') ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and ((UPPER(b.materialDesc) like '%"+searchString+"%') or (UPPER(to_char(a.quantity)) like '%"+searchString+"%') or (UPPER(to_char(a.dateOfExpiry)) like '%"+searchString+"%') )");
			}
			queryBuf.append("group by b.materialDesc,b.materialServiceSpId ");
			
			switch(sortColumn) {
				case 0:
					queryBuf.append(" order by b.materialServiceSpId DESC "+sortDirection+"");
					break;
				case 1:
					queryBuf.append(" order by b.materialDesc "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by sum(a.quantity) "+sortDirection+"");
					break;
				case 3:
					queryBuf.append(" order by min(a.dateOfExpiry) "+sortDirection+"");
					break;
			}
			String query			=	queryBuf.toString();
			screeningListSize = session.createQuery(query).list();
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
		return new EntityWithPageCount(screeningList,screeningListSize.size());
	}
	
	public EntityWithPageCount componentDetails(String componentId,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String datFormat) {
		List<Object[]> screeningList		= 	null;
		List<Object[]> screeningListSize 	= 	null;
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();
			StringBuffer queryBuf  	= 	new StringBuffer("select b.donationDetailsTbl.masterBloodGroupTbl.bloodGroupDesc,b.donationDetailsTbl.preDonorDetailsTbl.preDonorId,b.msMatServiceHeaderSpTbl.materialDesc,b.quantity,b.status,b.dateOfCollection,b.dateOfExpiry from BbComponentSplittingTbl b ");
			if(componentId!=null && !componentId.equals("")){
				queryBuf.append(" where b.msMatServiceHeaderSpTbl.materialServiceSpId='"+ componentId +"' and b.status not in('Reserved','Discard') and b.quantity>0");
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and ((UPPER(b.donationDetailsTbl.masterBloodGroupTbl.bloodGroupDesc) like '%"+searchString+"%')or (UPPER(b.donationDetailsTbl.preDonorDetailsTbl.preDonorId) like '%"+searchString+"%') or (UPPER(b.msMatServiceHeaderSpTbl.materialDesc) like '%"+searchString+"%') or (UPPER(b.status) like '%"+searchString+"%') ) ");
			}
			switch(sortColumn) {
				case 0:
					queryBuf.append(" order by b.donationDetailsTbl.masterBloodGroupTbl.bloodGroupDesc "+sortDirection+"");
					break;
				case 1:
					queryBuf.append(" order by b.msMatServiceHeaderSpTbl.materialDesc "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by b.preDonorDetailsTbl.preDonorId "+sortDirection+"");
					break;
				case 3:
					queryBuf.append(" order by b.quantity "+sortDirection+"");
					break;
				case 4:
					queryBuf.append(" order by b.dateOfCollection "+sortDirection+"");
					break;
				case 5:
					queryBuf.append(" order by b.dateOfExpiry "+sortDirection+"");
					break;
			}
			String query			=	queryBuf.toString();
			screeningListSize = session.createQuery(query).list();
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
		return new EntityWithPageCount(screeningList,screeningListSize.size());
	}
}
