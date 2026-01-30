package com.cgsl.neura.administration;

import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
@SuppressWarnings({"unchecked","rawtypes"})
public class HelthCheckPrintDAO {

	org.apache.log4j.Logger log	=	Logger.getLogger(HelthCheckPrintDAO.class);
	Utility   util      = 	Utility.getInstance();
	
	public EntityWithPageCount searchBOM(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		List<Object[]> screeningList 			= 	null;
		List screeningListSize = 	null;
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("select b.matServiceHeaderSpTblByPackage.materialServiceSpId,b.matServiceHeaderSpTblByPackage.materialDesc from MasterCssdsetTbl b where b.matServiceHeaderSpTblByPackage.deleteFlag='0'");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and ");
				queryBuf.append("((UPPER(b.matServiceHeaderSpTblByPackage.materialServiceSpId) like '%"+searchString+"%') or (UPPER(b.matServiceHeaderSpTblByPackage.materialDesc) like '%"+searchString+"%')) ");
			}
			queryBuf.append(" group by b.matServiceHeaderSpTblByPackage.materialServiceSpId,b.matServiceHeaderSpTblByPackage.materialDesc");
			switch(sortColumn) {
				case 0:
					queryBuf.append(" order by b.matServiceHeaderSpTblByPackage.materialServiceSpId "+sortDirection+"");
					break;
				case 1:
					queryBuf.append(" order by b.matServiceHeaderSpTblByPackage.materialDesc "+sortDirection+"");
					break;
			}
			String query			=	queryBuf.toString();
			screeningListSize=session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List) qry.list();
			
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
         if(session.isOpen()){session.close();}
		}
		return new EntityWithPageCount(screeningList, screeningListSize.size());
	}
	
	public double getChargeForHealthChek(String id){
		Session session 		= 	null;
		double  charge         	=   0;
		try {
			session  			=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			Double charge1				=	(Double)session.createQuery("select m.charge from MsServicePackRateTbl m where m.msMatServiceHeaderSpTbl.materialServiceSpId='"+id+"' and m.validTo is null order by m.servicePackRateId desc").setMaxResults(1).uniqueResult();
			if(charge1!=null){
				charge = charge1;
			}
			session.getTransaction().commit();
		}catch (Exception e) {	
			session.getTransaction().rollback();
			e.printStackTrace();
			log.error(e);
	    }finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return charge;
	}
}
