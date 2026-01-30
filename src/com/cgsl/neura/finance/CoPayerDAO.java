package com.cgsl.neura.finance;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.CoPayerBillTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
@SuppressWarnings({"unchecked","rawtypes"})

public class CoPayerDAO {

	 org.apache.log4j.Logger log			=	Logger.getLogger(CoPayerDAO.class);
	   Utility util						    =	Utility.getInstance();
	   SimpleDateFormat sdf			        =	new SimpleDateFormat(util.getDateFormat());
	   
	public ArrayList searchPatient(String term) {
		ArrayList list						=	 null;	
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			list						=	 new ArrayList();
			session.beginTransaction();	
			list 						=    (ArrayList)session.createQuery("select  p.patientDetailsTbl.patientId," +
										   "p.patientDetailsTbl.firstName,p.patientDetailsTbl.middleName,p.patientDetailsTbl.lastName," +
					                       "p.episodeDetailsTbl.episodeId,sum(p.tpa1Contribution) " +
					                       " from  PatientPaymentApportionmentTbl p join p.episodeDetailsTbl.financialDischargeTbls epsd " +
					                       "where epsd.isFinancialDischarge=1 "
					                       + "and p.episodeDetailsTbl.episodeId not in (select c.episodeDetailsTbl.episodeId from CorporatePaymentTbl c) "
					                       + "and (p.patientDetailsTbl.patientId like '%"+term+"%') or" +
					                       	"(p.episodeDetailsTbl.episodeId like '%"+term+"%')  or" +
					                       	"(UPPER(p.patientDetailsTbl.firstName) like '%"+term+"%') or" +
					                       	"(UPPER(p.patientDetailsTbl.lastName) like '%"+term+"%') "
					                       	+" group by p.patientDetailsTbl.patientId,p.patientDetailsTbl.firstName,p.patientDetailsTbl.middleName,p.patientDetailsTbl.lastName,p.episodeDetailsTbl.episodeId").setMaxResults(50).list();
			
			session.getTransaction().commit();
		}catch(Exception e){			
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			 if(session.isOpen()){session.close();}
		}
		return list;
	}
	
	public boolean checkRecordAvailability(String episodeId){
		
		boolean flag=true;  
		ArrayList list=new ArrayList();
		 Session session = 	HibernateUtil.getSessionFactory().openSession();
		  try{
			  session.beginTransaction();
			  String qry		=	"from CoPayerBillTbl e where e.episodeDetailsTbl.episodeId='"+episodeId+"'";
			  list				=	(ArrayList)session.createQuery(qry).list();
			  if(list!=null && list.size()>0){
		  		  flag=false;
		  	  }
			  session.getTransaction().commit();
		  }catch (Exception e){
			  flag=false;
			  log.error(e);
			  session.getTransaction().rollback();
		  }finally{
				if(session.isOpen()){
					session.close();
				}
			}
		  return flag;
	}
	
	
	public EntityWithPageCount search(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		
		Session session = null;
		List<CoPayerBillTbl> screeningList = 	null;
		int size = 0;
		try{
			boolean firstClause 		= 	true;
			session = HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from CoPayerBillTbl e where e.activeFlag=1");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" (e.patientDetailsTbl.patientId like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+searchString+"%') or (e.episodeDetailsTbl.episodeId like '%"+searchString+"%')");
				firstClause 		= 	false;
			}
			switch(sortColumn) {
				case 0:
					String sortD=sortDirection.equals("asc") ? "desc" : "asc";
					queryBuf.append(" order by e.generatedDt "+sortD+"");
					break;
				case 1:
					queryBuf.append(" order by e.patientDetailsTbl.patientId "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.episodeDetailsTbl.episodeId "+sortDirection+"");
					break;
				default:
					queryBuf.append(" order by e.patientDetailsTbl.patientId asc");
					break;
			}
			String query			=	queryBuf.toString();
			StringBuffer queryBuf1	= 	new StringBuffer("select count(e.patientDetailsTbl.patientId) from CoPayerBillTbl e where e.activeFlag=1 ");
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<CoPayerBillTbl>) qry.list();
			session.getTransaction().commit();
		} catch(Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return new EntityWithPageCount(screeningList, size);
	}
	
	
	
	public ArrayList<CoPayerBillTbl> display(int payId)	{
		
		Session session = null;
		ArrayList<CoPayerBillTbl> list 	=	new ArrayList<CoPayerBillTbl>();
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();	
			String qry 			= 	"from CoPayerBillTbl e where e.coPayId='"+payId+"'";
			Query objqry 		= 	session.createQuery(qry);
			list 				=	(ArrayList<CoPayerBillTbl>) objqry.list();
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
	
	
	public Double getPharmacyAmt(String patientId ,String episodeId)	{
		Session session = null;
		Double  amt 	=	0d;
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();	
			String qry 			= 	"select sum(e.tpa1Contribution) from PatientPaymentApportionmentTbl e where e.patientDetailsTbl.patientId='"+patientId+"' and e.episodeServiceRenderedTbl.deleteFlag=1 and e.episodeServiceRenderedTbl.masterMaterialGroupSpTbl.materialGroupSpId='166' and e.episodeDetailsTbl.episodeId ='"+episodeId+"'";
			Query objqry 		= 	session.createQuery(qry);
			amt 				=	 (Double)objqry.uniqueResult();
			session.getTransaction().commit();
		} catch (Exception e) {	
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return amt;	
	}
}
