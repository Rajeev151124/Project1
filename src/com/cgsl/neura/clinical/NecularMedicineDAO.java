package com.cgsl.neura.clinical;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;

import javax.servlet.http.HttpServletRequest;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.CashierWorkListVO;
import com.cgsl.neura.bean.EpisodeServiceRenderedTbl;
import com.cgsl.neura.bean.NuclearMedPatAckTbl;
import com.cgsl.neura.bean.NuclearMedPatResultAuthTbl;
import com.cgsl.neura.bean.NuclearMedPatientResultTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.Utility;
@SuppressWarnings({"unchecked","unlikely-arg-type","rawtypes"})

public class NecularMedicineDAO {
	org.apache.log4j.Logger log					=	Logger.getLogger(NecularMedicineDAO.class);	
	Utility util 								=	Utility.getInstance();
	
	/**
	 * @param cwvo
	 * @return list
	 */
	public ArrayList searchNuclearMdPending(String patientID,Date fdate,Date tdate,String deptId,String episodeType,String testName,String status) {
		
		
		ArrayList<NuclearMedPatAckTbl>	sampleList	=	new ArrayList<NuclearMedPatAckTbl>();
		ArrayList<EpisodeServiceRenderedTbl>	list		=	new ArrayList<EpisodeServiceRenderedTbl>();
		ArrayList<EpisodeServiceRenderedTbl>	list1		=	new ArrayList<EpisodeServiceRenderedTbl>();
		Session session  		=	HibernateUtil.getSessionFactory().openSession();
		SimpleDateFormat sdf1					=   new SimpleDateFormat("yyyy-MM-dd");
		try{
			session.beginTransaction();
		    StringBuffer queryBuf  		= 	new StringBuffer("from EpisodeServiceRenderedTbl e where  e.paymentFlag='1' and e.deleteFlag='1' and e.episodeDetailsTbl.episodeType in('opd','proc','diag','hlck')  and e.masterMaterialGroupSpTbl.materialGroupSpId='216' " );
		    StringBuffer queryBuf1  		= 	new StringBuffer("from EpisodeServiceRenderedTbl e where e.deleteFlag='1' and e.episodeDetailsTbl.episodeType in('ipd','emg','dac')  and e.masterMaterialGroupSpTbl.materialGroupSpId='216' and e.serviceAvail='0' ");
		    if(fdate!=null && tdate!=null) {
				queryBuf.append(" and  "+util.getDateFunction()+"(e.generatedDate) between '"+sdf1.format(fdate)+"' and '"+sdf1.format(tdate)+"' ");
				queryBuf1.append(" and  "+util.getDateFunction()+"(e.generatedDate) between '"+sdf1.format(fdate)+"' and '"+sdf1.format(tdate)+"' ");
			}
			if(patientID!=null && !patientID.equals("")) {
				queryBuf.append(" and  e.patientDetailsTbl.patientId='"+patientID+"'");
				queryBuf1.append(" and  e.patientDetailsTbl.patientId='"+patientID+"'");
			}
			if(testName!=null && !testName.equals("")) {
				queryBuf.append(" and e.msMatServiceHeaderSpTbl.materialServiceSpId='"+testName+"'");
				queryBuf1.append(" and e.msMatServiceHeaderSpTbl.materialServiceSpId='"+testName+"'");
			}
			if(episodeType!=null && !episodeType.equals("")) {
				queryBuf.append(" and  e.episodeDetailsTbl.episodeType='"+episodeType+"'");
				queryBuf1.append(" and  e.episodeDetailsTbl.episodeType='"+episodeType+"'");
			}
			queryBuf.append(" and e.serviceRenderedId not in(select nm.episodeServiceRenderedTbl.serviceRenderedId from NuclearMedPatAckTbl nm ) ");
			queryBuf1.append(" and e.serviceRenderedId not in(select nm.episodeServiceRenderedTbl.serviceRenderedId from NuclearMedPatAckTbl nm ) ");
			
			Query query = session.createQuery(queryBuf.toString());
			Query query1 = session.createQuery(queryBuf1.toString());
			list = (ArrayList)query.list();
			list1 = (ArrayList)query1.list();
			list.addAll(list1);
			session.getTransaction().commit();
			for(EpisodeServiceRenderedTbl ep:list){
				NuclearMedPatAckTbl nuclearMdackVO = new NuclearMedPatAckTbl();
				nuclearMdackVO.setPatientDetailsTbl(ep.getPatientDetailsTbl());
				nuclearMdackVO.setEpisodeDetailsTbl(ep.getEpisodeDetailsTbl());
				nuclearMdackVO.setEpisodeServiceRenderedTbl(ep);
				nuclearMdackVO.setMsMatServiceHeaderSpTbl(ep.getMsMatServiceHeaderSpTbl());
				sampleList.add(nuclearMdackVO);
				
			}
			
			
			
		}catch(Exception e){
			session.getTransaction().rollback();
			util.printStackTraceMessage(e);
			log.error(e);
		}
		finally {
			if(session.isOpen()){session.close();}
		}
		return sampleList;
	}
	
	public ArrayList  searchNuclearMdAckAll(String patientID,Date fdate,Date tdate,String deptId,String episodeType,String testName,String status) {
		
		ArrayList<NuclearMedPatAckTbl>	sampleList=null;		
		Session session  		=	HibernateUtil.getSessionFactory().openSession();
		
		SimpleDateFormat sdf1					=   new SimpleDateFormat("yyyy-MM-dd");
		try{
			session.beginTransaction();
		    StringBuffer queryBuf  		= 	new StringBuffer("from NuclearMedPatAckTbl r where r.episodeServiceRenderedTbl.deleteFlag='1'  and r.isResultEntered!=1" );	
		    if(fdate!=null && tdate!=null) {
				queryBuf.append(" and  "+util.getDateFunction()+"(r.generatedDate) between '"+sdf1.format(fdate)+"' and '"+sdf1.format(tdate)+"' ");
			}
			if(patientID!=null && !patientID.equals("")) {
				queryBuf.append(" and  r.patientDetailsTbl.patientId='"+patientID+"'");
			}
			if(deptId!=null && !deptId.equals("")) {
				queryBuf.append(" and r.msMatServiceHeaderSpTbl.materialServiceSpId='"+testName+"'");
			}
			if(episodeType!=null && !episodeType.equals("")) {
				queryBuf.append(" and  r.episodeDetailsTbl.episodeType='"+episodeType+"'");
			}
			
			sampleList = (ArrayList<NuclearMedPatAckTbl>)session.createQuery(queryBuf.toString()).list();
			
			
			
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			util.printStackTraceMessage(e);
			log.error(e);
		}
		finally {
			if(session.isOpen()){session.close();}
		}
		return sampleList;
	}
	
	public ArrayList searchNMPendingFiltered(String patientID,Date fdate,Date tdate,String deptId,String episodeType,String testName,String status) {
		
		ArrayList<NuclearMedPatAckTbl>	sampleList	=	new ArrayList<NuclearMedPatAckTbl>();
		ArrayList<EpisodeServiceRenderedTbl>	list		=	new ArrayList<EpisodeServiceRenderedTbl>();
		Session session  		=	HibernateUtil.getSessionFactory().openSession();
		SimpleDateFormat sdf1					=   new SimpleDateFormat("yyyy-MM-dd");
		try{
			session.beginTransaction();
		    StringBuffer queryBuf  		= 	new StringBuffer("from EpisodeServiceRenderedTbl e where e.paymentFlag='1' and e.deleteFlag='1' and e.episodeDetailsTbl.episodeType in('opd','proc','diag','hlck')  and e.masterMaterialGroupSpTbl.materialGroupSpId='216' " );	
		    if(fdate!=null && tdate!=null) {
				queryBuf.append(" and  "+util.getDateFunction()+"(e.generatedDate) between '"+sdf1.format(fdate)+"' and '"+sdf1.format(tdate)+"' ");
			}
			if(patientID!=null && !patientID.equals("")) {
				queryBuf.append(" and  e.patientDetailsTbl.patientId='"+patientID+"'");
			}
			if(deptId!=null && !deptId.equals("")) {
				queryBuf.append("and e.msMatServiceHeaderSpTbl.materialServiceSpId='"+testName+"'");
			}
			if(episodeType!=null && !episodeType.equals("")) {
				queryBuf.append(" and  e.episodeDetailsTbl.episodeType='"+episodeType+"'");
			}	
			queryBuf.append(" and  e.serviceRenderedId not in (select nm.episodeServiceRenderedTbl.serviceRenderedId  from NuclearMedPatAckTbl nm ) ");
			
			Query query = session.createQuery(queryBuf.toString());
			list = (ArrayList)query.list();
			 
			session.getTransaction().commit();
			for(EpisodeServiceRenderedTbl ep:list){
				NuclearMedPatAckTbl nuclearMdVO = new NuclearMedPatAckTbl();
				nuclearMdVO.setPatientDetailsTbl(ep.getPatientDetailsTbl());
				nuclearMdVO.setEpisodeDetailsTbl(ep.getEpisodeDetailsTbl());
				nuclearMdVO.setEpisodeServiceRenderedTbl(ep);
				sampleList.add(nuclearMdVO);
			}
			
			
		}catch(Exception e){
			session.getTransaction().rollback();
			util.printStackTraceMessage(e);
			log.error(e);
		}
		finally {
			if(session.isOpen()){session.close();}
		}
		return sampleList;
	}



	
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
	
	public boolean updateEpisodeServiceRendered(String serviceRendId,String status) {
		
		
		boolean flag 						= 	false;
		Session session					= 	HibernateUtil.getSessionFactory().openSession();
		try {
			String hqlQuery 				=	"";
			session.beginTransaction();
			hqlQuery 						= 	"update EpisodeServiceRenderedTbl l set l.serviceAvail = '1',l.confirmedQty=1 ,l.status='"+status+"' where  l.serviceRenderedId='"+serviceRendId+"' and l.deleteFlag='1'";
			Query queryobj 					=	session.createQuery(hqlQuery);
			int i 							=	queryobj.executeUpdate();
			session.getTransaction().commit();
			if(i>0) {
				flag 						=	true;
			}
		}catch(Exception e){
			session.getTransaction().rollback();
			util.printStackTraceMessage(e);
			log.error(e);
		}
		finally {
			if(session.isOpen()){session.close();}
		}
		return flag;
	}
	public ArrayList  searchNuclearMdAcknowledge(String patientID,Date fdate,Date tdate,String deptId,String episodeType,String testName,String status) {
		
		
		ArrayList<NuclearMedPatAckTbl>	sampleList=null;		
		Session session  		=	HibernateUtil.getSessionFactory().openSession();
		
		SimpleDateFormat sdf1					=   new SimpleDateFormat("yyyy-MM-dd");
		try{
			session.beginTransaction();
		    StringBuffer queryBuf  		= 	new StringBuffer("from NuclearMedPatAckTbl r where r.episodeServiceRenderedTbl.deleteFlag='1' and r.isResultEntered!='1' and r.acknRejected!='1'" );	
		    if(fdate!=null && tdate!=null) {
				queryBuf.append(" and  "+util.getDateFunction()+"(r.generatedDate) between '"+sdf1.format(fdate)+"' and '"+sdf1.format(tdate)+"' ");
			}
			if(patientID!=null && !patientID.equals("")) {
				queryBuf.append(" and  r.patientDetailsTbl.patientId='"+patientID+"'");
			}
			if(testName!=null && !testName.equals("")) {
				queryBuf.append(" and r.msMatServiceHeaderSpTbl.materialServiceSpId='"+testName+"'");
			}
			if(episodeType!=null && !episodeType.equals("")) {
				queryBuf.append(" and  r.episodeDetailsTbl.episodeType='"+episodeType+"'");
			}
			
			sampleList = (ArrayList<NuclearMedPatAckTbl>)session.createQuery(queryBuf.toString()).list();
			
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			util.printStackTraceMessage(e);
			log.error(e);
		}
		finally {
			if(session.isOpen()){session.close();}
		}
		return sampleList;
	}
	//added for rejection search by venky
	
	public ArrayList  searchNuclearMdRejectionList(String patientID,Date fdate,Date tdate,String deptId,String episodeType,String testName,String status) {
		
		
		ArrayList<NuclearMedPatAckTbl>	sampleList=null;		
		Session session  		=	HibernateUtil.getSessionFactory().openSession();
		
		SimpleDateFormat sdf1					=   new SimpleDateFormat("yyyy-MM-dd");
		try{
			session.beginTransaction();
		    StringBuffer queryBuf  		= 	new StringBuffer("from NuclearMedPatAckTbl r where r.episodeServiceRenderedTbl.deleteFlag='1' and r.acknRejected='1'" );	
		    if(fdate!=null && tdate!=null) {
				queryBuf.append(" and  "+util.getDateFunction()+"(r.generatedDate) between '"+sdf1.format(fdate)+"' and '"+sdf1.format(tdate)+"' ");
			}
			if(patientID!=null && !patientID.equals("")) {
				queryBuf.append(" and  r.patientDetailsTbl.patientId='"+patientID+"'");
			}
			if(testName!=null && !testName.equals("")) {
				queryBuf.append(" and r.msMatServiceHeaderSpTbl.materialServiceSpId='"+testName+"'");
			}
			if(episodeType!=null && !episodeType.equals("")) {
				queryBuf.append(" and  r.episodeDetailsTbl.episodeType='"+episodeType+"'");
			}
			
			sampleList = (ArrayList<NuclearMedPatAckTbl>)session.createQuery(queryBuf.toString()).list();
			
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			util.printStackTraceMessage(e);
			log.error(e);
		}
		finally {
			if(session.isOpen()){session.close();}
		}
		return sampleList;
	}
	public ArrayList getPatientHeaderDetails(String uniqueID) {
		
		
		
		ArrayList list		=	new ArrayList();
		ArrayList rList		=	new ArrayList();
		try {
				Session session =	HibernateUtil.getSessionFactory().openSession();
				session.beginTransaction();
				String query 	=	"";
				query		=	" from NuclearMedPatAckTbl t where t.patAckId='"+uniqueID+"'";
				rList		=	(ArrayList)session.createQuery(query).list();
				
				Iterator it	=	rList.iterator();
			while(it.hasNext()){
				NuclearMedPatAckTbl nm	=	(NuclearMedPatAckTbl)it.next();
				NuclearMedPatientResultTbl nuclearMdVO 		=	new NuclearMedPatientResultTbl();
				nuclearMdVO.setNuclearMedPatAckTbl(nm);
				nuclearMdVO.setPatientDetailsTbl(nm.getPatientDetailsTbl());
				nuclearMdVO.setEpisodeDetailsTbl(nm.getEpisodeDetailsTbl());
		
				
				if(nm.getMsMatServiceHeaderSpTbl()!=null){
					nuclearMdVO.setTestName(nm.getMsMatServiceHeaderSpTbl().getMaterialDesc());
					
					nuclearMdVO.setTestNameID(nm.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().toString());
			
					list.add(nuclearMdVO);
				}else{
					list.add(nuclearMdVO);
				}
			}
			session.getTransaction().commit();
		}catch (Exception e) {
			e.printStackTrace();
			log.error(e);
		}
		
		return list;
	}
	
	public ArrayList getPatientResultDetails(String uniqueID) {
		
		
		ArrayList list	=	new ArrayList();
		ArrayList rList	=	new ArrayList();
		try {
				Session session 	=	HibernateUtil.getSessionFactory().openSession();
				session.beginTransaction();
				String query 		= 	"";
				query				=	"from NuclearMedPatientResultTbl r where r.patientResultId='"+uniqueID+"'";
				rList				=	(ArrayList)session.createQuery(query).list();
				Iterator it			=	rList.iterator();
			while(it.hasNext()){
				NuclearMedPatientResultTbl nuclearMdVO = (NuclearMedPatientResultTbl)it.next();
				nuclearMdVO.setUniqueID(nuclearMdVO.getNuclearMedPatAckTbl().getPatAckId());;

				if(nuclearMdVO.getNuclearMedPatAckTbl()!=null&&nuclearMdVO.getNuclearMedPatAckTbl().getMsMatServiceHeaderSpTbl()!=null){
				  nuclearMdVO.setTestNameID(nuclearMdVO.getNuclearMedPatAckTbl().getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().toString());
				}else{
					nuclearMdVO.setTestNameID("");
				}
				if(nuclearMdVO.getNuclearMedPatAckTbl()!=null&&nuclearMdVO.getNuclearMedPatAckTbl().getMsMatServiceHeaderSpTbl()!=null){
				nuclearMdVO.setTestName(nuclearMdVO.getNuclearMedPatAckTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc());
				}else{
					nuclearMdVO.setTestName("");
				}
				
				list.add(nuclearMdVO);
			}
			session.getTransaction().commit();
		}catch (Exception e) {
			e.printStackTrace();
			log.error(e);
		}
		return list;
	}
	
	public void updateNMResultAuthorization(NuclearMedPatientResultTbl bean){
		 
		 
		 try{
			 SimpleDateFormat sdf1					=   new SimpleDateFormat("yyyy-MM-dd");
			 SimpleDateFormat sdf2					=   new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
			 Session session = HibernateUtil.getSessionFactory().openSession();
				session.beginTransaction();
				session.createQuery("update NuclearMedPatResultAuthTbl r set r.authorised=true,r.generatedBy='"+bean.getGeneratedBy()+"',r.generatedDate='"+sdf1.format(bean.getGeneratedDate())+"',r.generatedTime='"+sdf2.format(bean.getGeneratedTime())+"' where r.nuclearMedPatientResultTbl.patientResultId='"+bean.getPatientResultId()+"'").executeUpdate();
				session.getTransaction().commit();
	 		}catch(Exception e){
	 			e.printStackTrace();
	 			log.error(e);
	 		}
		 	
	 }
	
	public boolean updateEpisodeServiceRenderedForNuclearResult(String serviceRendId,String status) {
		
		
		boolean flag 						= 	false;
		Session session					= 	HibernateUtil.getSessionFactory().openSession();
		try {
			String hqlQuery 				=	"";
			session.beginTransaction();
			hqlQuery 						= 	"update EpisodeServiceRenderedTbl l set l.serviceAvail = '1',l.confirmedQty=1 ,l.status='"+status+"' where  l.serviceRenderedId='"+serviceRendId+"' and l.deleteFlag='1'";
			Query queryobj 					=	session.createQuery(hqlQuery);
			int i 							=	queryobj.executeUpdate();
			session.getTransaction().commit();
			if(i>0) {
				flag 						=	true;
			}
		}catch(Exception e){
			session.getTransaction().rollback();
			util.printStackTraceMessage(e);
			log.error(e);
		}
		finally {
			if(session.isOpen()){session.close();}
		}
		return flag;
	}
	public int updateAckknowledgement(NuclearMedPatAckTbl nackVO){
		int i =	0;
			
  try{
	  Session session 	=	HibernateUtil.getSessionFactory().openSession();
	  session.beginTransaction();
  	  String qry 		=	"update  NuclearMedPatAckTbl n set n.isResultEntered="+1+" where n.patAckId='"+nackVO.getPatAckId()+"'";
  	  
  	  i					=	session.createQuery(qry).executeUpdate();
  	session.getTransaction().commit();
  }catch(Exception e){
      	e.printStackTrace();
      	log.error(e);
  }	
   return i;
}
	
	public ArrayList nuclearMdauthsearch(String patientID,Date fdate,Date tdate,String deptId,String testName,String status) {
		
		
		ArrayList<NuclearMedPatientResultTbl>	sampleList	=	new ArrayList<NuclearMedPatientResultTbl>();
		ArrayList<NuclearMedPatientResultTbl>	list		=	new ArrayList<NuclearMedPatientResultTbl>();
		Session session  		=	HibernateUtil.getSessionFactory().openSession();
		SimpleDateFormat sdf1					=   new SimpleDateFormat("yyyy-MM-dd");
		try {		
				session.beginTransaction();
				String hql 				=	" from  NuclearMedPatientResultTbl n where n.patientResultId not in (select nl.nuclearMedPatientResultTbl.patientResultId from   NuclearMedPatResultAuthTbl nl) ";
				
				if(!patientID.equals(""))
					hql			 		=	hql + " and n.patientDetailsTbl.patientId='"+patientID+"'";

				if(!testName.equals(""))
					hql 				=	hql + " and n.nuclearMedPatAckTbl.msMatServiceHeaderSpTbl.materialServiceSpId='"+testName+"'";
			
				if(fdate!=null && tdate!=null) {
					hql                 =   hql + " and n.generatedDate between '"+sdf1.format(fdate)+"' and '"+sdf1.format(tdate)+"' ";
				}
				sampleList  					=   (ArrayList)session.createQuery(hql).list();
				session.getTransaction().commit();
				for(NuclearMedPatientResultTbl nmrTbl:sampleList){
					nmrTbl.setStatus("ResultEntered");
					nmrTbl.setResult("Display Result");
					list.add(nmrTbl);
				}
		}catch (Exception e) {
			e.printStackTrace();
			log.error(e);
		}
		finally {
			if(session.isOpen()){session.close();}
		}
		
		return list;
	 }	
	
	public ArrayList nuclearMDedAuthsearch(String patientID,Date fdate,Date tdate,String deptId,String testName,String status) {
		
		
		ArrayList<NuclearMedPatientResultTbl>	sampleList	=	new ArrayList<NuclearMedPatientResultTbl>();
		ArrayList<NuclearMedPatResultAuthTbl>	list		=	new ArrayList<NuclearMedPatResultAuthTbl>();
		Session session  		=	HibernateUtil.getSessionFactory().openSession();
		SimpleDateFormat sdf1					=   new SimpleDateFormat("yyyy-MM-dd");
		try {	
				session.beginTransaction();
				String hql                  =  "from NuclearMedPatResultAuthTbl a where a.authorised = false  ";    
				if(!patientID.equals("")){
					hql 					= hql + " and a.nuclearMedPatientResultTbl.nuclearMedPatAckTbl.patientDetailsTbl.patientId ='"+patientID+"'";
				}
				if(!testName.equals("")){
					hql 					= hql + " and a.nuclearMedPatientResultTbl.nuclearMedPatAckTbl.masterMaterialServiceHeaderTbl.materialServiceId ='"+testName+"'";
				}
				if(fdate!=null && tdate!=null) {
					hql                 =   hql + " and a.generatedDate between '"+sdf1.format(fdate)+"' and '"+sdf1.format(tdate)+"' ";
				}
				list  						=   (ArrayList)session.createQuery(hql).list();
				session.getTransaction().commit();
				for(NuclearMedPatResultAuthTbl npraTbl:list){
					NuclearMedPatientResultTbl nprTbl = npraTbl.getNuclearMedPatientResultTbl();
					if(npraTbl.isAuthorised()==true){
						nprTbl.setOnHold("Authorised");
						nprTbl.setResult("Display Result");
					}
					else{
						nprTbl.setOnHold("DeAuthorised");
						nprTbl.setResult("Edit Result");
					}
					nprTbl.setFinalComment(npraTbl.getFinalComment());
					nprTbl.setGeneratedBy(npraTbl.getGeneratedBy());
					nprTbl.setReasForRej(npraTbl.getReasonDeAuthorised());
					nprTbl.setStatus(nprTbl.getOnHold());
					sampleList.add(nprTbl);
				}
		}catch (Exception e) {
			e.printStackTrace();
			log.error(e);
		}
		 finally {
				if (session.isOpen()) {
					session.close();
				}
			}
		
		return sampleList;
			
		}
	//Added for Nuclear Medicine Autherization List by venky
	public ArrayList nuclearMdautherizedsearch(String patientID,Date fdate,Date tdate,String deptId,String testName,String status) {
		
		
		ArrayList<NuclearMedPatientResultTbl>	sampleList	=	new ArrayList<NuclearMedPatientResultTbl>();
		ArrayList<NuclearMedPatResultAuthTbl>	list		=	new ArrayList<NuclearMedPatResultAuthTbl>();
		Session session  		=	HibernateUtil.getSessionFactory().openSession();
		SimpleDateFormat sdf1					=   new SimpleDateFormat("yyyy-MM-dd");
		try {	
				session.beginTransaction();
				String hql                  =  "from NuclearMedPatResultAuthTbl a where a.authorised = true  ";    
				if(!patientID.equals("")){
					hql 					= hql + " and a.nuclearMedPatientResultTbl.nuclearMedPatAckTbl.patientDetailsTbl.patientId ='"+patientID+"'";
				}
				if(!testName.equals("")){
					hql 					= hql + " and a.nuclearMedPatientResultTbl.nuclearMedPatAckTbl.masterMaterialServiceHeaderTbl.materialServiceId ='"+testName+"'";
				}
				if(fdate!=null && tdate!=null) {
					hql                 =   hql + " and a.generatedDate between '"+sdf1.format(fdate)+"' and '"+sdf1.format(tdate)+"' ";
				}
				list  						=   (ArrayList)session.createQuery(hql).list();
				session.getTransaction().commit();
				for(NuclearMedPatResultAuthTbl npraTbl:list){
					NuclearMedPatientResultTbl nprTbl = npraTbl.getNuclearMedPatientResultTbl();
					if(npraTbl.isAuthorised()==true){
						nprTbl.setOnHold("Authorised");
						nprTbl.setResult("Display Result");
					}
					else{
						nprTbl.setOnHold("DeAuthorised");
						nprTbl.setResult("Edit Result");
					}
					nprTbl.setFinalComment(npraTbl.getFinalComment());
					nprTbl.setGeneratedBy(npraTbl.getGeneratedBy());
					nprTbl.setStatus(nprTbl.getOnHold());
					sampleList.add(nprTbl);
				}
		}catch (Exception e) {
			e.printStackTrace();
			log.error(e);
		}
		 finally {
				if (session.isOpen()) {
					session.close();
				}
			}
		
		return sampleList;
			
		}
	public boolean updateAuthorisation(NuclearMedPatResultAuthTbl bean){
		
		Session session 						= 	null;
		boolean flag                            =   false;
		try{
				session  						=	HibernateUtil.getSessionFactory().openSession();			
				session.beginTransaction();
				String hql                      = "update NuclearMedPatResultAuthTbl t set t.authorised =false, t.reasonDeAuthorised ='"+bean.getReasonDeAuthorised()+"' where t.nuclearMedPatientResultTbl.patientResultId='"+bean.getNuclearMedPatientResultTbl().getPatientResultId()+"'";
				 Query sql 						= session.createQuery(hql);
				 sql.executeUpdate();
				session.getTransaction().commit();
				flag                            = true;
		}catch (Exception e) {
			e.printStackTrace();
			log.error(e);
		}
		 finally {
				if (session.isOpen()) {
					session.close();
				}
			}
		
		return flag;
	}
	public ArrayList nuclearMdackpendingsearch(String patientID,Date fdate,Date tdate,String deptId,String testName,String status, HttpServletRequest request) {
		
		
		ArrayList pay 						=	new ArrayList();
		ArrayList<EpisodeServiceRenderedTbl>	sampleList	=	new ArrayList<EpisodeServiceRenderedTbl>();
		ArrayList<NuclearMedPatAckTbl>	list		=	new ArrayList<NuclearMedPatAckTbl>();
		ArrayList<NuclearMedPatientResultTbl>	fList		=	new ArrayList<NuclearMedPatientResultTbl>();
		Session session  		=	HibernateUtil.getSessionFactory().openSession();
		SimpleDateFormat sdf1					=   new SimpleDateFormat("yyyy-MM-dd");
		try{
			session.beginTransaction();
			String  hql ="from EpisodeServiceRenderedTbl dt where dt.masterMaterialGroupSpTbl.materialGroupSpId=1002 and dt.serviceAvail=0 and  dt.serviceRenderedId not in "+
					" (select l.episodeServiceRenderedTbl.serviceRenderedId from NuclearMedPatAckTbl l where l.patientDetailsTbl.patientId=dt.patientDetailsTbl.patientId and l.acknRejected!=1)";
			
			if (!patientID.equals("")){
				hql  = hql + " and dt.patientDetailsTbl.patientId='" + patientID + "'";
			}
			if(!deptId.equals("")){
				hql = hql + " and dt.msMatServiceHeaderSpTbl.materialServiceSpId='"+testName+"'";
			}
			if(fdate!=null && tdate!=null) {                                   //  util.convertDateFormat1(dateFrom,"dd/mm/yyyy","yyyy-mm-dd");                           //  util.convertDateFormat1(dateFrom,"dd/mm/yyyy","yyyy-mm-dd");
				hql                 =   hql + " and r.generatedDate between '"+sdf1.format(fdate)+"' and '"+sdf1.format(tdate)+"' ";
			}
			if (request.getAttribute("cashierlist") != null)
				pay 							=	(ArrayList) request.getAttribute("cashierlist");
				
			sampleList   =   (ArrayList)session.createQuery(hql).list();
			session.getTransaction().commit();
			for(EpisodeServiceRenderedTbl ep:sampleList){
				NuclearMedPatAckTbl nuclearMdackVO = new NuclearMedPatAckTbl();
				nuclearMdackVO.setPatAckId(ep.getServiceRenderedId().toString());
				nuclearMdackVO.setPatientDetailsTbl(ep.getPatientDetailsTbl());
				if (pay.size() != 0) {
					Iterator itpay = pay.iterator();
					while (itpay.hasNext()) {
						CashierWorkListVO cvo 				=	(CashierWorkListVO) itpay.next();
						if (nuclearMdackVO.getPatAckId().equalsIgnoreCase(cvo.getServiceRenderId())	&& nuclearMdackVO.getPatientDetailsTbl().getPatientId().equalsIgnoreCase(cvo.getPatientID())) {
							
							if ((cvo.getMinAmount() - cvo.getAmountPaid() == 0)	|| (cvo.getServicePrice() - cvo.getAmountPaid()== 0)) {
									  
								nuclearMdackVO.setPatientDetailsTbl(ep.getPatientDetailsTbl());
								nuclearMdackVO.setEpisodeDetailsTbl(ep.getEpisodeDetailsTbl());
								nuclearMdackVO.setPriority("-"); 
								nuclearMdackVO.setAcknowledge("-");
								nuclearMdackVO.setReason("-");
								nuclearMdackVO.setStatus("Pending");
								nuclearMdackVO.setGeneratedDate(ep.getGeneratedDate());
								nuclearMdackVO.setGeneratedTime(ep.getGeneratedTime());
								nuclearMdackVO.setMsMatServiceHeaderSpTbl(ep.getMsMatServiceHeaderSpTbl());
								nuclearMdackVO.setTestName(nuclearMdackVO.getMsMatServiceHeaderSpTbl().getMaterialDesc());
								nuclearMdackVO.setTestType("Nuclear Medicine Department");
								
								list.add(nuclearMdackVO);
							}
						}
					}
				}
				
			}
			for(NuclearMedPatAckTbl npaTbl:list){
				NuclearMedPatientResultTbl nprTbl = new NuclearMedPatientResultTbl();
				nprTbl.setStatus(npaTbl.getStatus());
				fList.add(nprTbl);
			}
			
		}catch (Exception e) {
			log.error(e);
			e.printStackTrace();
		}
		 finally {
				if (session.isOpen()) {
					session.close();
				}
			}
		
		return fList;
	}
	
	public ArrayList nuclearMdPrintSearch(String patientID,Date fdate,Date tdate,String deptId,String testName,String status) {
	 	
	 	
	 	ArrayList<NuclearMedPatientResultTbl>	sampleList	=	new ArrayList<NuclearMedPatientResultTbl>();
		ArrayList<NuclearMedPatResultAuthTbl>	list		=	new ArrayList<NuclearMedPatResultAuthTbl>();
		Session session  		=	HibernateUtil.getSessionFactory().openSession();
		SimpleDateFormat sdf1					=   new SimpleDateFormat("yyyy-MM-dd");
	try {
					
			session.beginTransaction();
			String hql              =  	" from NuclearMedPatResultAuthTbl a where a.authorised = true  ";
			if(!patientID.equals("")){
				hql 				=	hql + " and a.nuclearMedPatientResultTbl.nuclearMedPatAckTbl.patientDetailsTbl.patientId ='"+patientID+"'";
			}
			if(!testName.equals("")){
				hql 				=	hql + " and a.nuclearMedPatientResultTbl.nuclearMedPatAckTbl.msMatServiceHeaderSpTbl.materialServiceSpId ='"+testName+"'";
			}	
			if(fdate!=null && tdate!=null){
				hql                 =   hql + " and a.generatedDate between '"+sdf1.format(fdate)+"' and '"+sdf1.format(tdate)+"' ";
			}
			
			list  					 	=   (ArrayList)session.createQuery(hql).list();
			session.getTransaction().commit();
			for(NuclearMedPatResultAuthTbl npraTbl:list){
				NuclearMedPatientResultTbl nprTbl = npraTbl.getNuclearMedPatientResultTbl();
				nprTbl.setStatus("Authorised");
				sampleList.add(nprTbl);
			}
	}catch (Exception e) {
		e.printStackTrace();
		log.equals(e);
	}
	 finally {
			if (session.isOpen()) {
				session.close();
			}
		}
	
	return sampleList;
}
	
	public ArrayList nuclearMdresultacksearch(String patientID,Date fdate,Date tdate,String deptId,String testName,String status) {
		
		
		ArrayList<NuclearMedPatAckTbl>	sampleList	=	new ArrayList<NuclearMedPatAckTbl>();
		ArrayList<NuclearMedPatientResultTbl>	list		=	new ArrayList<NuclearMedPatientResultTbl>();
		Session session  		=	HibernateUtil.getSessionFactory().openSession();
		SimpleDateFormat sdf1					=   new SimpleDateFormat("yyyy-MM-dd");
		try {
				
			session.beginTransaction();
			String qry						=	"from NuclearMedPatAckTbl r where r.isResultEntered=0 and r.acknRejected!=1";
			if(!patientID.equals("")){
				qry = qry + " and r.patientDetailsTbl.patientId='"+patientID+"'";
			}
			if(!deptId.equals("")){ 
				qry = qry + " and r.msMatServiceHeaderSpTbl.materialServiceSpId='"+testName+"'";
			}
			if(fdate!=null && tdate!=null) {
				qry                 =   qry + " and r.generatedDate between '"+sdf1.format(fdate)+"' and '"+sdf1.format(tdate)+"' ";
			}
			 sampleList=(ArrayList)session.createQuery(qry).list();
			 session.getTransaction().commit();
			 for(NuclearMedPatAckTbl nuclearMd:sampleList){
				 NuclearMedPatientResultTbl nuclearMdioresultVO 	= 	new NuclearMedPatientResultTbl();
					nuclearMdioresultVO.setUniqueID(nuclearMd.getPatAckId());
					nuclearMdioresultVO.setNuclearMedPatAckTbl(nuclearMd);
					nuclearMdioresultVO.setPatientDetailsTbl(nuclearMd.getPatientDetailsTbl());
					nuclearMdioresultVO.setEpisodeDetailsTbl(nuclearMd.getEpisodeDetailsTbl());
					 nuclearMdioresultVO.setTestType("Nuclear Medicine Department");
					if(nuclearMd.getMsMatServiceHeaderSpTbl()!=null)
					 nuclearMdioresultVO.setTestName(nuclearMd.getMsMatServiceHeaderSpTbl().getMaterialDesc());
					else
					 nuclearMdioresultVO.setTestName("");
				
					if(nuclearMd.getMsMatServiceHeaderSpTbl()!=null)
					 nuclearMdioresultVO.setTestNameID(nuclearMd.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().toString());
					else
					 nuclearMdioresultVO.setTestNameID("");
					
						nuclearMdioresultVO.setStatus("Acknowledged");
						nuclearMdioresultVO.setResult("Enter Result");
						list.add(nuclearMdioresultVO);
		     }
		}catch (Exception e) {
			e.printStackTrace();
			log.error(e);
		}
		 finally {
				if (session.isOpen()) {
					session.close();
				}
			}
		
		return list;
	}
	public void updateServiceConfirmation(String resultId){
 		
 		Session session=null;
 		try{
			session 		=	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			session.createQuery("update EpisodeServiceRenderedTbl set serviceAvail=1,confirmedQty =1 where serviceRenderedId=(select nuclearMedPatAckTbl.episodeServiceRenderedTbl.serviceRenderedId from NuclearMedPatientResultTbl where patientResultId='"+resultId+"')").executeUpdate();
			session.getTransaction().commit();
		}catch(Exception e){
			e.printStackTrace();
			log.error(e);
		}
 		finally {
			   if(session.isOpen()){
				   session.close();
			   }
			}
 		
	}

	/**
	 * @author venkateswararao.k
	 * @param srenid
	 * @return
	 */
	public ArrayList getPatientAckDetails(String srenid){
		
		
		ArrayList list	=	new ArrayList();
		Session session = null;
		try {
			session 	=	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			String query 		= 	"";
			query				=	"from NuclearMedPatAckTbl n where n.episodeServiceRenderedTbl.serviceRenderedId='"+srenid+"'";
			list				=	(ArrayList)session.createQuery(query).list();
			session.getTransaction().commit();
		}catch (Exception e) {
			e.printStackTrace();
			log.error(e);
		}
		 finally {
				if (session.isOpen()) {
					session.close();
				}
			}
		
		return list;
	}
	/**
	 * reject Nuclear Medicine Service after ack
	 * @param patId
	 * @param epiId
	 * @param bookId
	 * @return
	 */
	public boolean updateRejAckmnt(String patId,String epiId,String orderID,String serviceRendId,String outSource ,String vendorID,String rejBY,String rejecId ) {
		
		boolean flag 					= 	false;
		Session session					= 	HibernateUtil.getSessionFactory().openSession();
		try {
			String hqlQuery 				=	"";
			long serverTime 				=	System.currentTimeMillis(); // Get current server time.
			java.util.Date resultdate 		=	new java.util.Date(serverTime);
			SimpleDateFormat sdf			=	new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
			session.beginTransaction();
				hqlQuery 				= 	"update NuclearMedPatAckTbl n set n.acknRejected = '1' , n.rejectedDate='"+sdf.format(resultdate)+"' , n.rejBy='"+rejBY+"', n.nuclearMedRejReasonTble.rejectionId='"+rejecId+"' where n.patientDetailsTbl.patientId = '"+patId+"' and n.episodeDetailsTbl.episodeId = '"+epiId+"' and n.episodeServiceRenderedTbl.serviceRenderedId='"+serviceRendId+"' ";
			    
			    
				Query queryobj 					=	session.createQuery(hqlQuery);
			    
			int i 							=	queryobj.executeUpdate();
			session.getTransaction().commit();
			if(i>0) {
				flag 						=	true;
			}
		}catch(Exception e){
			session.getTransaction().rollback();
			util.printStackTraceMessage(e);
			log.error(e);
		}
		finally {
			if(session.isOpen()){session.close();}
		}
		return flag;
	}
	
	/**
	 * added by venky
	 * @param patId
	 * @param epiId
	 * @param bookId
	 * @return
	 */
	public boolean updateEpisodeServiceRenderedForRej(String patId,String epiId,String orderID,String serviceRendId) {
		
		boolean flag 						= 	false;
		Session session					= 	HibernateUtil.getSessionFactory().openSession();
		try {
			String hqlQuery 				=	"";
			session.beginTransaction();
			hqlQuery 						= 	"update EpisodeServiceRenderedTbl l set l.serviceAvail = '0',l.confirmedQty=0  where l.patientDetailsTbl.patientId = '"+patId+"' and l.serviceRenderedId='"+serviceRendId+"' and l.deleteFlag='1'";
			
			Query queryobj 					=	session.createQuery(hqlQuery);
			
			int i 							=	queryobj.executeUpdate();
			session.getTransaction().commit();
			if(i>0) {
				flag 						=	true;
			}
		}catch(Exception e){
			session.getTransaction().rollback();
			util.printStackTraceMessage(e);
			log.error(e);
		}
		finally {
			if(session.isOpen()){session.close();}
		}
		return flag;
	}
	


}
