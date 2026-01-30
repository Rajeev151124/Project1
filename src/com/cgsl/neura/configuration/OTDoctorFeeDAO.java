/*
 * Created on Jan 8, 2009
 *
 * To change the template for this generated file go to
 * Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
/**
 * @author jitendrakumar.ct
 *
 * To change the template for this generated type comment go to
 * Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package com.cgsl.neura.configuration;

import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.MasterBedTbl;
import com.cgsl.neura.bean.MasterOtDocFeesTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
@SuppressWarnings({"unchecked","rawtypes"})
public class OTDoctorFeeDAO {
	org.apache.log4j.Logger log			=	Logger.getLogger(OTDoctorFeeDAO.class);
	/**
     * @param Checking Duplication of values in the  Bed Table  .
     * @return boolean.
     */
	public ArrayList checkAvailability(String materialId){
		ArrayList list=new ArrayList();
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try{						
			session.beginTransaction();
			list						=	(ArrayList)session.createQuery("from MasterOtDocFeesTbl where msMatServiceHeaderSpTblByMaterialProcedureSpId.materialServiceSpId='"+materialId+"'").list();
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
         if(session.isOpen()){session.close();}
		}

		return list;
	}
	
	public boolean checkAvailabilityForFees(){
		ArrayList list=new ArrayList();
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try{						
			session.beginTransaction();
			list						=	(ArrayList)session.createQuery("from MasterOtDocFeesTbl ").list();
			session.getTransaction().commit();
			if(list!=null && list.size()>0){
				return false;
			}
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
         if(session.isOpen()){session.close();}
		}

		return true;
	}
	
	public EntityWithPageCount searchOTDoctorFee(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		
		List<MasterOtDocFeesTbl> screeningList = 	null;
		int size	=	0;
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from MasterOtDocFeesTbl e ");
			
			switch(sortColumn) {
				case 1:
					queryBuf.append(" order by e.msMatServiceHeaderSpTblByMaterialProcedureSpId.materialDesc "+sortDirection+"");
					break;
			}
			StringBuffer queryBuf1  		= 	new StringBuffer(" select count(e.otDocFeesId) from MasterOtDocFeesTbl e ");
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			String query	=	queryBuf.toString();
			Query qry		=	session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList 	= 	(List<MasterOtDocFeesTbl>) qry.list();
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
         if(session.isOpen()){session.close();}
		}
		return new EntityWithPageCount(screeningList,size);
	}
	
	public ArrayList<MasterOtDocFeesTbl> display(String otDocFeeId)	{
		
		ArrayList<MasterOtDocFeesTbl> list 	=	new ArrayList<MasterOtDocFeesTbl>();
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {			
			session.beginTransaction();	
			String qry 			= 	"from MasterOtDocFeesTbl e where e.otDocFeesId='"+otDocFeeId+"'";
			Query objqry 		= 	session.createQuery(qry);
			list 				=	(ArrayList<MasterOtDocFeesTbl>) objqry.list();
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
         if(session.isOpen()){session.close();}
		}
		return list;	
	}
	
	public EntityWithPageCount search(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
			
			List<MasterBedTbl> screeningList = 	null;
			List<MasterBedTbl> screeningListSize = 	null;
			Session session 	= 	HibernateUtil.getSessionFactory().openSession();
			try{
				boolean firstClause 		= 	true;							
				session.beginTransaction();
				StringBuffer queryBuf  		= 	new StringBuffer("from MasterBedTbl e ");
				if(searchString!=null && !searchString.equals("")){
					queryBuf.append(firstClause ? " where " : " and ");
					queryBuf.append(" (UPPER(e.bedCode) like '%"+searchString+"%') or (UPPER(e.bedName) like '%"+searchString+"%') ");
					firstClause 		= 	false;
				}
				
				switch(sortColumn) {
					case 1:
						queryBuf.append(" order by e.bedCode "+sortDirection+"");
						break;
					case 2:
						queryBuf.append(" order by e.bedName "+sortDirection+"");
						break;
				}
				String query			=	queryBuf.toString();
				
				screeningListSize=session.createQuery(query).list();
				Query qry = session.createQuery(query).setMaxResults(pageSize);
				qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
				screeningList = (List<MasterBedTbl>) qry.list();
				session.getTransaction().commit();
			}catch(Exception e){
				session.getTransaction().rollback();
				log.error(e);
			}
			finally {
	         if(session.isOpen()){session.close();}
			}
			return new EntityWithPageCount(screeningList, screeningListSize.size());
	} 
}