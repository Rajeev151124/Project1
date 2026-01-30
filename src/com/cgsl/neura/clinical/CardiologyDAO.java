package com.cgsl.neura.clinical;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.CardiologyPatientAcknowledgementTbl;
import com.cgsl.neura.bean.CardiologyPatientResultAuthorizationTbl;
import com.cgsl.neura.bean.CardiologyPatientResultTbl;
import com.cgsl.neura.bean.CashierWorkListVO;
import com.cgsl.neura.bean.EmpDetailsTbl;
import com.cgsl.neura.bean.EpisodeDetailsTbl;
import com.cgsl.neura.bean.EpisodeServiceRenderedTbl;
import com.cgsl.neura.bean.MasterCardiologyTestTypeTbl;
import com.cgsl.neura.bean.MasterGenderTbl;
import com.cgsl.neura.bean.MasterMaterialServiceCardiologyTbl;
import com.cgsl.neura.bean.MsMatServiceHeaderSpTbl;
import com.cgsl.neura.bean.PatientDetailsTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.Utility;

@SuppressWarnings({"rawtypes","unchecked","unlikely-arg-type"})

public class CardiologyDAO {
	org.apache.log4j.Logger log					=	Logger.getLogger(CardiologyDAO.class);	
	Utility util 								=	Utility.getInstance();
	
	/**
	 * @param cwvo
	 * @return list
	 */
	public ArrayList searchCardilogyPending(String patientID,Date fdate,Date tdate,String deptId,String episodeType,String testName,String status) {
		
		ArrayList<CardiologyPatientAcknowledgementTbl>	sampleList	=	new ArrayList<CardiologyPatientAcknowledgementTbl>();
		Session session  		=	HibernateUtil.getSessionFactory().openSession();
		SimpleDateFormat sdf1					=   new SimpleDateFormat("yyyy-MM-dd");
		try{
			session.beginTransaction();
		   
			ArrayList<Object[]> list = (ArrayList<Object[]>)session.createSQLQuery("select * from table (fun_cardiology_ack_rpt('"+sdf1.format(fdate)+"','"+sdf1.format(tdate)+"','"+patientID+"','"+episodeType+"','"+testName+"')) ").list();
			session.getTransaction().commit();
			if(list!=null && list.size()>0){
				CardiologyPatientAcknowledgementTbl radioackVO = null;
				PatientDetailsTbl pat = null;
				EpisodeDetailsTbl epi = null;
				EpisodeServiceRenderedTbl epiServ = null;
				MsMatServiceHeaderSpTbl msMat = null;
				MasterCardiologyTestTypeTbl testType = null;
				for (Object[] objs : list) {
					radioackVO = new CardiologyPatientAcknowledgementTbl();
					if(objs!=null && objs[0]!=null){
						pat = new PatientDetailsTbl();
						pat.setPatientId(objs[0].toString());
					}
					if(objs!=null && objs[1]!=null){
						pat.setFirstName(objs[1].toString());
					}
					if(objs!=null && objs[2]!=null){
						pat.setPatientStatus(objs[2].toString());//temporary using status col for age
					}
					if(objs!=null && objs[3]!=null){
						MasterGenderTbl gen = new MasterGenderTbl();
						gen.setGenderDesc(objs[3].toString());
						pat.setMasterGenderTbl(gen);
					}
					radioackVO.setPatientDetailsTbl(pat);
					if(objs!=null && objs[5]!=null){
						epi = new EpisodeDetailsTbl();
						epi.setEpisodeId(objs[5].toString());
					}
					if(objs!=null && objs[4]!=null){
						epi.setBedName(objs[4].toString());
					}
					if(objs!=null && objs[6]!=null){
						EmpDetailsTbl emp = new EmpDetailsTbl();
						emp.setFirstName(objs[6].toString());
						epi.setEmpDetailsTbl(emp);
					}
					radioackVO.setEpisodeDetailsTbl(epi);
					if(objs!=null && objs[9]!=null){
						epiServ = new EpisodeServiceRenderedTbl();
						epiServ.setServiceRenderedId(Integer.parseInt(objs[9].toString()));
					}
					if(objs!=null && objs[7]!=null){
						epiServ.setOrderId(objs[7].toString());
					}
					if(objs!=null && objs[8]!=null){
						epiServ.setServiceAlias(objs[8].toString());
					}
					if(objs!=null && objs[10]!=null){
						epiServ.setGeneratedTime((Date)objs[10]);
					}
					if(objs!=null && objs[13]!=null){
						msMat = new MsMatServiceHeaderSpTbl();
						msMat.setMaterialServiceSpId(objs[13].toString());
						epiServ.setMsMatServiceHeaderSpTbl(msMat);
					}
					radioackVO.setMsMatServiceHeaderSpTbl(msMat);
					radioackVO.setEpisodeServiceRenderedTbl(epiServ);
					if(objs!=null && objs[11]!=null && !objs[11].toString().equalsIgnoreCase("N/A")){
						testType = new MasterCardiologyTestTypeTbl();
						testType.setTestTypeId(Integer.parseInt(objs[11].toString()));
					}
					if(objs!=null && objs[12]!=null && !objs[11].toString().equalsIgnoreCase("N/A")){
						testType.setTestTypeDesc(objs[12].toString());
					}
					radioackVO.setMasterRadiologyTestTypeTbl(testType);
					sampleList.add(radioackVO);
				}
			}
			
			
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}
		return sampleList;
	}
	
	public MasterCardiologyTestTypeTbl  radiologyTestType(String materialId){
		Session session  		=	HibernateUtil.getSessionFactory().openSession();
		MasterCardiologyTestTypeTbl mt=null;
		MasterMaterialServiceCardiologyTbl mrtbl = null;
		try{
			session.beginTransaction();
			 mrtbl  = (MasterMaterialServiceCardiologyTbl)session.createQuery("from MasterMaterialServiceCardiologyTbl e where e.msMatServiceHeaderSpTbl.materialServiceSpId='"+materialId+"' ").setMaxResults(1).uniqueResult();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
	    }
		finally {
			if(session.isOpen()){session.close();}
		}
		if(mrtbl!=null){
		  mt = mrtbl.getMasterRadiologyTestTypeTbl();
		}
		   
		return mt;
	}
	
	/* *//***
	 *  ******************************************		Cardiology Test Result  Authorization method starts  **************************
	 */
	
	public ArrayList cardioauthsearch(String patientID,Date fdate,Date tdate,String deptId,String testName,String status) {
		
		ArrayList<CardiologyPatientResultTbl>	sampleList	=	new ArrayList<CardiologyPatientResultTbl>();
		ArrayList<CardiologyPatientResultTbl>	list		=	new ArrayList<CardiologyPatientResultTbl>();
		Session session  		=	HibernateUtil.getSessionFactory().openSession();
		SimpleDateFormat sdf1					=   new SimpleDateFormat("yyyy-MM-dd");
		try {		
				session.beginTransaction();
				String hql 				=	" from  CardiologyPatientResultTbl r where r.patientResultId not in (select l.radiologyPatientResultTbl.patientResultId from   CardiologyPatientResultAuthorizationTbl l) ";
				
				if(!patientID.equals(""))
					hql			 		=	hql + " and r.patientDetailsTbl.patientId='"+patientID+"'";

				if(!testName.equals(""))
					hql 				=	hql + " and r.radiologyPatientAcknowledgementTbl.msMatServiceHeaderSpTbl.materialServiceSpId='"+testName+"'";
			
				if(fdate!=null && tdate!=null) {
					hql                 =   hql + " and r.generatedDate between '"+sdf1.format(fdate)+"' and '"+sdf1.format(tdate)+"' ";
				}
				sampleList  					=   (ArrayList)session.createQuery(hql).list();
				session.getTransaction().commit();
				for(CardiologyPatientResultTbl rprTbl:sampleList){
					rprTbl.setStatus("ResultEntered");
					rprTbl.setResult("Edit Entered Result");
					list.add(rprTbl);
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
	
	/* *//***
	  *    *****************************   Cardiology Result Anil Methods End ********************************************  
	  */
	
	public ArrayList cardioauthrejsearch(String patientID,Date fdate,Date tdate,String deptId,String testName,String status) {
		
		
		ArrayList<CardiologyPatientResultTbl>	sampleList	=	new ArrayList<CardiologyPatientResultTbl>();
		ArrayList<CardiologyPatientResultAuthorizationTbl>	list		=	new ArrayList<CardiologyPatientResultAuthorizationTbl>();
		Session session  		=	HibernateUtil.getSessionFactory().openSession();
		SimpleDateFormat sdf1					=   new SimpleDateFormat("yyyy-MM-dd");
		try {	
				session.beginTransaction();
				String hql                  =  "from CardiologyPatientResultAuthorizationTbl a where a.isAuthorised = true  ";    
				if(!patientID.equals("")){
					hql 					= hql + " and a.radiologyPatientResultTbl.radiologyPatientAcknowledgementTbl.patientDetailsTbl.patientId ='"+patientID+"'";
				}
				if(!testName.equals("")){
					hql 					= hql + " and a.radiologyPatientResultTbl.radiologyPatientAcknowledgementTbl.msMatServiceHeaderSpTbl.materialServiceSpId ='"+testName+"'";
				}
				if(fdate!=null && tdate!=null) {
					hql                 =   hql + " and a.generatedDate between '"+sdf1.format(fdate)+"' and '"+sdf1.format(tdate)+"' ";
				}
				list  						=   (ArrayList)session.createQuery(hql).list();
				session.getTransaction().commit();
				for(CardiologyPatientResultAuthorizationTbl rpraTbl:list){
					CardiologyPatientResultTbl rprTbl = rpraTbl.getRadiologyPatientResultTbl();
					if(rpraTbl.getIsAuthorised()==true){
						rprTbl.setOnHold("Authorised");
						rprTbl.setResult("Display Result");
					}
					else{
						rprTbl.setOnHold("DeAuthorised");
						rprTbl.setResult("Edit Result");
					}
					rprTbl.setFinalComment(rpraTbl.getFinalComment());
					rprTbl.setGeneratedBy(rpraTbl.getGeneratedBy());
					rprTbl.setStatus(rprTbl.getOnHold());
					sampleList.add(rprTbl);
				}
		}catch (Exception e) {
			e.printStackTrace();
			log.error(e);
		}finally {
	         if(session.isOpen()){
	        	 	session.close();
	         }
		}
		return sampleList;
			
		}
	
	public ArrayList cardiodeauthrejsearch(String patientID,Date fdate,Date tdate,String deptId,String testName,String status) {
		
		
		ArrayList<CardiologyPatientResultTbl>	sampleList	=	new ArrayList<CardiologyPatientResultTbl>();
		ArrayList<CardiologyPatientResultAuthorizationTbl>	list		=	new ArrayList<CardiologyPatientResultAuthorizationTbl>();
		Session session  		=	HibernateUtil.getSessionFactory().openSession();
		SimpleDateFormat sdf1					=   new SimpleDateFormat("yyyy-MM-dd");
	try {
					
			session.beginTransaction();
			String hql              =  	" from CardiologyPatientResultAuthorizationTbl a where a.isAuthorised = false  ";
			if(!patientID.equals("")){
				hql 				=	hql + " and a.radiologyPatientResultTbl.radiologyPatientAcknowledgementTbl.patientDetailsTbl.patientId ='"+patientID+"'";
			}
			if(!testName.equals("")){
				hql 				=	hql + " and a.radiologyPatientResultTbl.radiologyPatientAcknowledgementTbl.msMatServiceHeaderSpTbl.materialServiceSpId ='"+testName+"'";
			}	
			if(fdate!=null && tdate!=null){
				hql                 =   hql + " and a.generatedDate between '"+sdf1.format(fdate)+"' and '"+sdf1.format(tdate)+"' ";
			}
			list  					 	=   (ArrayList)session.createQuery(hql).list();
			session.getTransaction().commit();
			for(CardiologyPatientResultAuthorizationTbl rpraTbl:list){
				CardiologyPatientResultTbl rprTbl = rpraTbl.getRadiologyPatientResultTbl();
				if(rpraTbl.getIsAuthorised()==true){
					rprTbl.setOnHold("Authorised");
					rprTbl.setResult("Display Result");
				}
				else{
					rprTbl.setOnHold("DeAuthorised");
					rprTbl.setResult("Edit Result");
				}
				rprTbl.setFinalComment(rpraTbl.getFinalComment());
				rprTbl.setReasForRej(rpraTbl.getReasonDeAuthorised());
				rprTbl.setGeneratedBy(rpraTbl.getGeneratedBy());
				rprTbl.setStatus(rprTbl.getOnHold());
				sampleList.add(rprTbl);
			}
	}catch (Exception e) {
		e.printStackTrace();
		log.equals(e);
	}
	finally {
        if(session.isOpen()){
       	 	session.close();
        }
	}
	return sampleList;
	}
	
	/**//***
	  *  ******************** Test Print Details methods starts ************************************************
	  */
	 	
	 public ArrayList radioPrintSearch(String patientID,Date fdate,Date tdate,String deptId,String testName,String status) {
		 	
		 	
		 	ArrayList<CardiologyPatientResultTbl>	sampleList	=	new ArrayList<CardiologyPatientResultTbl>();
			ArrayList<CardiologyPatientResultAuthorizationTbl>	list		=	new ArrayList<CardiologyPatientResultAuthorizationTbl>();
			Session session  		=	HibernateUtil.getSessionFactory().openSession();
			SimpleDateFormat sdf1					=   new SimpleDateFormat("yyyy-MM-dd");
		try {
						
				session.beginTransaction();
				String hql              =  	" from CardiologyPatientResultAuthorizationTbl a where a.isAuthorised = true  ";
				if(!patientID.equals("")){
					hql 				=	hql + " and a.radiologyPatientResultTbl.radiologyPatientAcknowledgementTbl.patientDetailsTbl.patientId ='"+patientID+"'";
				}
				if(!testName.equals("")){
					hql 				=	hql + " and a.radiologyPatientResultTbl.radiologyPatientAcknowledgementTbl.msMatServiceHeaderSpTbl.materialServiceSpId ='"+testName+"'";
				}	
				if(fdate!=null && tdate!=null){
					hql                 =   hql + " and a.generatedDate between '"+sdf1.format(fdate)+"' and '"+sdf1.format(tdate)+"' ";
				}
				list  					 	=   (ArrayList)session.createQuery(hql).list();
				session.getTransaction().commit();
				for(CardiologyPatientResultAuthorizationTbl rpraTbl:list){
					CardiologyPatientResultTbl rprTbl = rpraTbl.getRadiologyPatientResultTbl();
					rprTbl.setStatus("Authorised");
					sampleList.add(rprTbl);
				}
		}catch (Exception e) {
			e.printStackTrace();
			log.equals(e);
		}finally {
	         if(session.isOpen()){
	        	 	session.close();
	         }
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
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}
		return flag;
	}

		
	public ArrayList  searchCardiologyAcknowledge(String patientID,Date fdate,Date tdate,String deptId,String episodeType,String testName,String status) {
		
		ArrayList<CardiologyPatientAcknowledgementTbl>	sampleList=null;		
		Session session  		=	HibernateUtil.getSessionFactory().openSession();
		SimpleDateFormat sdf1					=   new SimpleDateFormat("yyyy-MM-dd");
		try{
			session.beginTransaction();
		    StringBuffer queryBuf  		= 	new StringBuffer("from CardiologyPatientAcknowledgementTbl r where r.episodeServiceRenderedTbl.deleteFlag='1' and r.isResultEntered!='1' and r.acknRejected!='1' " );	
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
			sampleList = (ArrayList<CardiologyPatientAcknowledgementTbl>)session.createQuery(queryBuf.toString()).list();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}
		return sampleList;
	}
	
	public ArrayList  searchCardiologyAckOutSouce(String patientID,Date fdate,Date tdate,String deptId,String episodeType,String testName,String status) {
		
		ArrayList<CardiologyPatientAcknowledgementTbl>	sampleList=null;		
		Session session  		=	HibernateUtil.getSessionFactory().openSession();
		SimpleDateFormat sdf1					=   new SimpleDateFormat("yyyy-MM-dd");
		try{
			session.beginTransaction();
		    StringBuffer queryBuf  		= 	new StringBuffer("from CardiologyPatientAcknowledgementTbl r where r.episodeServiceRenderedTbl.deleteFlag='1' and r.isOutsourced=1 and r.acknRejected!=1 and r.isResultEntered!=1" );	
		    if(fdate!=null && tdate!=null) {
				queryBuf.append(" and  "+util.getDateFunction()+"(r.generatedDate) between '"+sdf1.format(fdate)+"' and '"+sdf1.format(tdate)+"' ");
			}
			if(patientID!=null && !patientID.equals("")) {
				queryBuf.append(" and  r.patientDetailsTbl.patientId='"+patientID+"' ");
			}
			if(deptId!=null && !deptId.equals("")) {
				queryBuf.append(" and  r.episodeServiceRenderedTbl.masterDepartmentTbl.deptId='"+Integer.parseInt(deptId)+"' ");
			}
			if(episodeType!=null && !episodeType.equals("")) {
				queryBuf.append(" and  r.episodeDetailsTbl.episodeType='"+episodeType+"' ");
			}
			sampleList = (ArrayList<CardiologyPatientAcknowledgementTbl>)session.createQuery(queryBuf.toString()).list();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}
		return sampleList;
	}
	
	//added for cardiology Rejection Search
	public ArrayList  searchCardiologyAckRejSearch(String patientID,Date fdate,Date tdate,String deptId,String episodeType,String testName,String status) {
		
		ArrayList<CardiologyPatientAcknowledgementTbl>	sampleList=null;		
		Session session  		=	HibernateUtil.getSessionFactory().openSession();
		SimpleDateFormat sdf1					=   new SimpleDateFormat("yyyy-MM-dd");
		try{
			session.beginTransaction();
		    StringBuffer queryBuf  		= 	new StringBuffer("from CardiologyPatientAcknowledgementTbl r where r.episodeServiceRenderedTbl.deleteFlag='1' and  r.acknRejected=1 and r.isResultEntered!=1" );	
		    if(fdate!=null && tdate!=null) {
				queryBuf.append(" and  "+util.getDateFunction()+"(r.generatedDate) between '"+sdf1.format(fdate)+"' and '"+sdf1.format(tdate)+"' ");
			}
			if(patientID!=null && !patientID.equals("")) {
				queryBuf.append(" and  r.patientDetailsTbl.patientId='"+patientID+"' ");
			}
			if(testName!=null && !testName.equals("")) {
				queryBuf.append(" and r.msMatServiceHeaderSpTbl.materialServiceSpId='"+testName+"'");
			}
			if(deptId!=null && !deptId.equals("")) {
				queryBuf.append(" and  r.episodeServiceRenderedTbl.masterDepartmentTbl.deptId='"+Integer.parseInt(deptId)+"' ");
			}
			if(episodeType!=null && !episodeType.equals("")) {
				queryBuf.append(" and  r.episodeDetailsTbl.episodeType='"+episodeType+"' ");
			}
			sampleList = (ArrayList<CardiologyPatientAcknowledgementTbl>)session.createQuery(queryBuf.toString()).list();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}
		return sampleList;
	}
	public ArrayList  searchCardiologyAckAll(String patientID,Date fdate,Date tdate,String deptId,String episodeType,String testName,String status) {
		
		ArrayList<CardiologyPatientAcknowledgementTbl>	sampleList=null;		
		Session session  		=	HibernateUtil.getSessionFactory().openSession();
		SimpleDateFormat sdf1					=   new SimpleDateFormat("yyyy-MM-dd");
		try{
			session.beginTransaction();
		    StringBuffer queryBuf  		= 	new StringBuffer("from CardiologyPatientAcknowledgementTbl r where r.episodeServiceRenderedTbl.deleteFlag='1'  and r.isResultEntered!=1 and r.acknRejected!=1" );	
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
			sampleList = (ArrayList<CardiologyPatientAcknowledgementTbl>)session.createQuery(queryBuf.toString()).list();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}
		return sampleList;
	}

	public ArrayList searchCardilogyPendingFiltered(String patientID,Date fdate,Date tdate,String deptId,String episodeType,String testName,String status) {
		
		ArrayList<CardiologyPatientAcknowledgementTbl>	sampleList	=	new ArrayList<CardiologyPatientAcknowledgementTbl>();
		ArrayList<EpisodeServiceRenderedTbl>	list		=	new ArrayList<EpisodeServiceRenderedTbl>();
		Session session  		=	HibernateUtil.getSessionFactory().openSession();
		SimpleDateFormat sdf1					=   new SimpleDateFormat("yyyy-MM-dd");
		try{
			session.beginTransaction();
		    StringBuffer queryBuf  		= 	new StringBuffer("from EpisodeServiceRenderedTbl e where e.paymentFlag='1' and e.deleteFlag='1' and e.episodeDetailsTbl.episodeType in('opd','proc','diag','hlck')  and e.masterMaterialGroupSpTbl.materialGroupSpId='38' " );	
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
			queryBuf.append(" and  e.serviceRenderedId not in (select r.episodeServiceRenderedTbl.serviceRenderedId  from CardiologyPatientAcknowledgementTbl r ) ");
			Query query = session.createQuery(queryBuf.toString());
			list = (ArrayList)query.list();
			session.getTransaction().commit();
			for(EpisodeServiceRenderedTbl ep:list){
				CardiologyPatientAcknowledgementTbl radioackVO = new CardiologyPatientAcknowledgementTbl();
				radioackVO.setPatientDetailsTbl(ep.getPatientDetailsTbl());
				radioackVO.setEpisodeDetailsTbl(ep.getEpisodeDetailsTbl());
				radioackVO.setEpisodeServiceRenderedTbl(ep);
				sampleList.add(radioackVO);
			}
			
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}
		return sampleList;
	}

	public ArrayList getPateintDetails(CashierWorkListVO cwvo){
		
		SimpleDateFormat sdf				=	new SimpleDateFormat(util.getDateFormat());
		SimpleDateFormat sdf1				=	new SimpleDateFormat("dd/MM/yyyyy");
		ArrayList list						=	new ArrayList();
		ArrayList epList					=	new ArrayList();
		Session session=null;
		try{
			double service=0,minamount=0;
			if(cwvo.getFromDate()!=null && cwvo.getToDate()!=null){
				cwvo.setFromDate(sdf.format(sdf1.parse(cwvo.getFromDate())));
				cwvo.setToDate(sdf.format(sdf1.parse(cwvo.getToDate())));
			}
			session 				= 	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			String s			=	"from EpisodeServiceRenderedTbl e where "+util.getDateFunction()+"(e.generatedDate) between '"+cwvo.getFromDate()+"' and '"+cwvo.getToDate()+"'"+
									"and e.episodeDetailsTbl.status='open' and e.masterMaterialGroupSpTbl.materialGroupSpId=1002 ";
			if(cwvo.getEpisodeType()!=null && !cwvo.getEpisodeType().equals("")){
				s				=	s+" and e.episodeDetailsTbl.episodeType='"+cwvo.getEpisodeType()+"'";
			}
			s					=	s+" order by e.patientDetailsTbl.patientId";
			epList				=	(ArrayList)session.createQuery(s).list();
			Iterator it			=	epList.iterator();
			while(it.hasNext()){
				EpisodeServiceRenderedTbl ep	=	(EpisodeServiceRenderedTbl)it.next();
				CashierWorkListVO ca			=	new CashierWorkListVO();
				ca.setServiceID(ep.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().toString());
				ca.setDate(ep.getGeneratedDate().toString());
				ca.setEpisodeID(ep.getEpisodeDetailsTbl().getEpisodeId());
				ca.setPatientID(ep.getPatientDetailsTbl().getPatientId());
				ca.setEpisodeType(ep.getEpisodeDetailsTbl().getEpisodeType());										
				ca.setServiceGroup(ep.getMsMatServiceHeaderSpTbl().getMasterMaterialGroupSpTbl().toString());
				ca.setDepartment(ep.getMasterDepartmentTbl().getDeptId().toString());
				ca.setServiceRenderId(ep.getServiceRenderedId().toString());
				if(ep.getServicePrice()!=null && ep.getQuantity()!=null){
					service=ep.getServicePrice()*ep.getQuantity();
					ca.setServicePrice(service);
				}
				
				ca.setMinAmount(minamount);						
				ca.setAmountPaid(0);
				list.add(ca);
			}
			
			session.getTransaction().commit();
		}catch(Exception e){
			e.printStackTrace();
			log.error(e);
		}finally {
	         if(session.isOpen()){
	        	 	session.close();
	         }
		}
		return list;
	}
	public ArrayList cardioackpendingsearch(String patientID,Date fdate,Date tdate,String deptId,String testName,String status, HttpServletRequest request) {
		
		
		ArrayList pay 						=	new ArrayList();
		ArrayList it3           =	 new ArrayList();
		ArrayList<EpisodeServiceRenderedTbl>	sampleList	=	new ArrayList<EpisodeServiceRenderedTbl>();
		ArrayList<CardiologyPatientAcknowledgementTbl>	list		=	new ArrayList<CardiologyPatientAcknowledgementTbl>();
		ArrayList<CardiologyPatientResultTbl>	fList		=	new ArrayList<CardiologyPatientResultTbl>();
		Session session  		=	HibernateUtil.getSessionFactory().openSession();
		SimpleDateFormat sdf1					=   new SimpleDateFormat("yyyy-MM-dd");
		try{
			session.beginTransaction();
			String  hql ="from EpisodeServiceRenderedTbl dt where dt.masterMaterialGroupSpTbl.materialGroupSpId=1002 and dt.serviceAvail=0 and  dt.serviceRenderedId not in "+
					" (select l.episodeServiceRenderedTbl.serviceRenderedId from CardiologyPatientAcknowledgementTbl l where l.patientDetailsTbl.patientId=dt.patientDetailsTbl.patientId and l.acknRejected!=1)";
			
			if (!patientID.equals("")){
				hql  = hql + " and dt.patientDetailsTbl.patientId='" + patientID + "'";
			}
			if(!deptId.equals("")){
				hql = hql + " and dt.msMatServiceHeaderSpTbl.materialServiceSpId='"+testName+"'";
			}
			if(fdate!=null && tdate!=null) {                                   //  util.convertDateFormat1(dateFrom,"dd/mm/yyyy","yyyy-mm-dd");                           //  util.convertDateFormat1(dateFrom,"dd/mm/yyyy","yyyy-mm-dd");
				hql                 =   hql + " and dt.generatedDate between '"+sdf1.format(fdate)+"' and '"+sdf1.format(tdate)+"' ";
			}
			if (request.getAttribute("cashierlist") != null)
				pay 							=	(ArrayList) request.getAttribute("cashierlist");
				
			sampleList   =   (ArrayList)session.createQuery(hql).list();
			session.getTransaction().commit();
			for(EpisodeServiceRenderedTbl ep:sampleList){
				CardiologyPatientAcknowledgementTbl radioackVO = new CardiologyPatientAcknowledgementTbl();
				radioackVO.setPatientAcknowledgementId(ep.getServiceRenderedId().toString());
				radioackVO.setPatientDetailsTbl(ep.getPatientDetailsTbl());
				if (pay.size() != 0) {
					Iterator itpay = pay.iterator();
					while (itpay.hasNext()) {
						CashierWorkListVO cvo 				=	(CashierWorkListVO) itpay.next();
						if (radioackVO.getPatientAcknowledgementId().equalsIgnoreCase(cvo.getServiceRenderId())	&& radioackVO.getPatientDetailsTbl().getPatientId().equalsIgnoreCase(cvo.getPatientID())) {
							
							if ((cvo.getMinAmount() - cvo.getAmountPaid() == 0)	|| (cvo.getServicePrice() - cvo.getAmountPaid()== 0)) {
									  
								radioackVO.setPatientDetailsTbl(ep.getPatientDetailsTbl());
								radioackVO.setEpisodeDetailsTbl(ep.getEpisodeDetailsTbl());
								radioackVO.setPriority("-"); 
								radioackVO.setAcknowledge("-");
								radioackVO.setReason("-");
								radioackVO.setStatus("Pending");
								radioackVO.setGeneratedDate(ep.getGeneratedDate());
								radioackVO.setGeneratedTime(ep.getGeneratedTime());
								radioackVO.setMsMatServiceHeaderSpTbl(ep.getMsMatServiceHeaderSpTbl());
								
								it3 				=	(ArrayList) session.createQuery("from MasterMaterialServiceCardiologyTbl t where t.msMatServiceHeaderSpTbl.materialServiceSpId = '"+ep.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()+"'").list(); 
								Iterator itr  	= 	it3.iterator();
								while(itr.hasNext()){
									MasterMaterialServiceCardiologyTbl mmsr = (MasterMaterialServiceCardiologyTbl) itr.next();
									radioackVO.setInstructiondetail(mmsr.getInstructions());
									radioackVO.setTestName(mmsr.getMsMatServiceHeaderSpTbl().getMaterialDesc());
									radioackVO.setTestType(mmsr.getMasterRadiologyTestTypeTbl().getTestTypeDesc());
									radioackVO.setMasterRadiologyTestTypeTbl(mmsr.getMasterRadiologyTestTypeTbl());
								}
								list.add(radioackVO);
							}
						}
					}
				}
				
			}
			for(CardiologyPatientAcknowledgementTbl rpaTbl:list){
				CardiologyPatientResultTbl rprTbl = new CardiologyPatientResultTbl();
				rprTbl.setStatus(rpaTbl.getStatus());
				fList.add(rprTbl);
			}
			
		}catch (Exception e) {
			log.error(e);
			e.printStackTrace();
		}finally {
	         if(session.isOpen()){
	        	 	session.close();
	         }
		}
		
		
		return fList;
	}
	
	public ArrayList cardioresultacksearch(String patientID,Date fdate,Date tdate,String deptId,String testName,String status) {
		
		
		ArrayList<CardiologyPatientAcknowledgementTbl>	sampleList	=	new ArrayList<CardiologyPatientAcknowledgementTbl>();
		ArrayList<CardiologyPatientResultTbl>	list		=	new ArrayList<CardiologyPatientResultTbl>();
		Session session  		=	HibernateUtil.getSessionFactory().openSession();
		SimpleDateFormat sdf1					=   new SimpleDateFormat("yyyy-MM-dd");
		try {
			session.beginTransaction();
			String qry						=	"from CardiologyPatientAcknowledgementTbl r where r.isResultEntered=0 and r.acknRejected!=1";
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
			 for(CardiologyPatientAcknowledgementTbl rad:sampleList){
				 CardiologyPatientResultTbl radioresultVO 	= 	new CardiologyPatientResultTbl();
					radioresultVO.setUniqueID(rad.getPatientAcknowledgementId());
					radioresultVO.setRadiologyPatientAcknowledgementTbl(rad);
					radioresultVO.setPatientDetailsTbl(rad.getPatientDetailsTbl());
					radioresultVO.setEpisodeDetailsTbl(rad.getEpisodeDetailsTbl());
					if(rad.getMasterRadiologyTestTypeTbl()!=null){
						radioresultVO.setTestType(rad.getMasterRadiologyTestTypeTbl().getTestTypeDesc());
					}else{
						radioresultVO.setTestType("");
					}if(rad.getMsMatServiceHeaderSpTbl()!=null){
						radioresultVO.setTestName(rad.getMsMatServiceHeaderSpTbl().getMaterialDesc());
					}else{
						radioresultVO.setTestName("");
					}if(rad.getMasterRadiologyTestTypeTbl()!=null){
						radioresultVO.setTestTypeID(rad.getMasterRadiologyTestTypeTbl().getTestTypeId().toString());
					}else{
						radioresultVO.setTestTypeID("");
					}if(rad.getMsMatServiceHeaderSpTbl()!=null){
						radioresultVO.setTestNameID(rad.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().toString());
					}else{
						radioresultVO.setTestNameID("");
					}
					radioresultVO.setStatus("Acknowledged");
					radioresultVO.setResult("Enter Result");
					list.add(radioresultVO);
		     }
		}catch (Exception e) {
			e.printStackTrace();
			log.error(e);
		}finally {
	         if(session.isOpen()){
	        	 	session.close();
	         }
		}
		return list;
	}
	public ArrayList getPatientHeaderDetails(String uniqueID) {
		
		
		ArrayList list		=	new ArrayList();
		ArrayList rList		=	new ArrayList();
		ArrayList iList		=	new ArrayList();
		Session session=null;
		try {
			session =	HibernateUtil.getSessionFactory().openSession();
				session.beginTransaction();
				String query 	=	"";
			
				query		=	" from CardiologyPatientAcknowledgementTbl t where t.patientAcknowledgementId='"+uniqueID+"'";
				rList		=	(ArrayList)session.createQuery(query).list();
				
				Iterator it	=	rList.iterator();
			while(it.hasNext()){
				CardiologyPatientAcknowledgementTbl rad	=	(CardiologyPatientAcknowledgementTbl)it.next();
				CardiologyPatientResultTbl radioVO 		=	new CardiologyPatientResultTbl();
				radioVO.setRadiologyPatientAcknowledgementTbl(rad);
				radioVO.setPatientDetailsTbl(rad.getPatientDetailsTbl());
				radioVO.setEpisodeDetailsTbl(rad.getEpisodeDetailsTbl());
				if(rad.getMasterRadiologyTestTypeTbl()!=null){
					radioVO.setTestType(rad.getMasterRadiologyTestTypeTbl().getTestTypeDesc());
				}
				long filmsCount=0;
				List totServicesList=session.createQuery("from CardiologyPatientAcknowledgementTbl r where r.episodeDetailsTbl.episodeId='"+rad.getEpisodeDetailsTbl().getEpisodeId()+"' and r.episodeServiceRenderedTbl.serviceRenderedId="+rad.getEpisodeServiceRenderedTbl().getServiceRenderedId()+"").list();
				Long noOfFilms=(Long)session.createQuery("select sum(m.noOfFilms) from MasterMaterialServiceCardiologyTbl m where m.msMatServiceHeaderSpTbl.materialServiceSpId='"+rad.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()+"'").uniqueResult();
				if(noOfFilms!=null){
					filmsCount=totServicesList.size()*noOfFilms;
				}
				String films=totServicesList.size()+"*"+noOfFilms+"="+filmsCount;
				radioVO.setNoOfFilms(films);
				if(rad.getMsMatServiceHeaderSpTbl()!=null){
					radioVO.setTestName(rad.getMsMatServiceHeaderSpTbl().getMaterialDesc());
					radioVO.setTestNameID(rad.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().toString());
					iList	=	(ArrayList)session.createQuery("from RadiologyUploadImagesTbl r where r.msMatServiceHeaderSpTbl.materialServiceSpId='"+rad.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()+"'").list();
					if(iList!=null && iList.size()>0){
						radioVO.setNo_image(iList.size() + " Image Uploaded");								
					}
					list.add(radioVO);
				}else{
					list.add(radioVO);
				}
			}
			session.getTransaction().commit();
		}catch (Exception e) {
			e.printStackTrace();
			log.error(e);
		}finally {
	         if(session.isOpen()){
	        	 	session.close();
	         }
		}
		
		return list;
	}
	
	public ArrayList getPatientAckDetails(String srenid){
		
		
		ArrayList list	=	new ArrayList();
		Session session=null;
		try {
			session 	=	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			String query 		= 	"";
			query				=	"from CardiologyPatientAcknowledgementTbl e where e.episodeServiceRenderedTbl.serviceRenderedId='"+srenid+"'";
			list				=	(ArrayList)session.createQuery(query).list();
			session.getTransaction().commit();
		}catch (Exception e) {
			e.printStackTrace();
			log.error(e);
		}finally {
	         if(session.isOpen()){
	        	 	session.close();
	         }
		}
		
		return list;
	}
	
	public ArrayList getPatientResultDetails(String uniqueID) {
		
		ArrayList list	=	new ArrayList();
		ArrayList rList	=	new ArrayList();
		ArrayList iList	=	new ArrayList();
		Session session=null;
		try {
				session 	=	HibernateUtil.getSessionFactory().openSession();
				session.beginTransaction();
				String query 		= 	"";
			
				query				=	"from CardiologyPatientResultTbl r where r.patientResultId='"+uniqueID+"'";
				rList				=	(ArrayList)session.createQuery(query).list();
				Iterator it			=	rList.iterator();
			while(it.hasNext()){
				CardiologyPatientResultTbl radioVO = (CardiologyPatientResultTbl)it.next();
				radioVO.setUniqueID(radioVO.getRadiologyPatientAcknowledgementTbl().getPatientAcknowledgementId());
				iList				=	(ArrayList)session.createQuery("select u.path from RadiologyUploadImagesTbl u where u.patientDetailsTbl.patientId='"+radioVO.getPatientDetailsTbl().getPatientId()+"' and u.episodeDetailsTbl.episodeId='"+radioVO.getEpisodeDetailsTbl().getEpisodeId()+"' and u.msMatServiceHeaderSpTbl.materialServiceSpId='"+radioVO.getRadiologyPatientAcknowledgementTbl().getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()+"'").list();
				String image		=	"-";
				String path			=	"-";
				int no_image		=	1;
				if(iList!=null && iList.size()>0){
					Iterator uit	=	iList.iterator();
					while(uit.hasNext()){
						String str	=	(String)uit.next();
						if(image.equals("-")){
							path	=	str;
							image	=	"Image "+no_image;
						}else{
							path	=	path+","+str;
							image	=	image+","+"Image "+no_image;
						}
						no_image++;	
					}
				}
				long filmsCount=0;
				List totServicesList=session.createQuery("from CardiologyPatientAcknowledgementTbl r where r.episodeDetailsTbl.episodeId='"+radioVO.getEpisodeDetailsTbl().getEpisodeId()+"' and r.episodeServiceRenderedTbl.serviceRenderedId="+radioVO.getRadiologyPatientAcknowledgementTbl().getEpisodeServiceRenderedTbl().getServiceRenderedId()+"").list();
				Long noOfFilms=(Long)session.createQuery("select sum(m.noOfFilms) from MasterMaterialServiceCardiologyTbl m where m.msMatServiceHeaderSpTbl.materialServiceSpId='"+radioVO.getRadiologyPatientAcknowledgementTbl().getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()+"'").uniqueResult();
				if(noOfFilms!=null){
					filmsCount=totServicesList.size()*noOfFilms;
				}
				String films=totServicesList.size()+"*"+noOfFilms+"="+filmsCount;
				radioVO.setNoOfFilms(films);
				radioVO.setPath(path);
				radioVO.setNo_image(image);
				if(radioVO.getRadiologyPatientAcknowledgementTbl()!=null&&radioVO.getRadiologyPatientAcknowledgementTbl().getMasterRadiologyTestTypeTbl()!=null){
				  radioVO.setTestTypeID(radioVO.getRadiologyPatientAcknowledgementTbl().getMasterRadiologyTestTypeTbl().getTestTypeId().toString());
				}else{
				   radioVO.setTestTypeID("");
				}
				if(radioVO.getRadiologyPatientAcknowledgementTbl()!=null&&radioVO.getRadiologyPatientAcknowledgementTbl().getMsMatServiceHeaderSpTbl()!=null){
				  radioVO.setTestNameID(radioVO.getRadiologyPatientAcknowledgementTbl().getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().toString());
				}else{
					radioVO.setTestNameID("");
				}
				if(radioVO.getRadiologyPatientAcknowledgementTbl()!=null&&radioVO.getRadiologyPatientAcknowledgementTbl().getMsMatServiceHeaderSpTbl()!=null){
				radioVO.setTestName(radioVO.getRadiologyPatientAcknowledgementTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc());
				}else{
					radioVO.setTestName("");
				}
				
				list.add(radioVO);
			}
			session.getTransaction().commit();
		}catch (Exception e) {
			e.printStackTrace();
			log.error(e);
		}finally {
	         if(session.isOpen()){
	        	 	session.close();
	         }
		}
		return list;
	}
	public int selectImage(String pid, String eid, String tid){
		
		int count		=	0;
		ArrayList list	=	new ArrayList();
		Session session=null;
		try{
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			
			list			=	(ArrayList)session.createQuery("from RadiologyUploadImagesTbl u where u.patientDetailsTbl.patientId='"+pid+"' and u.episodeDetailsTbl.episodeId='"+eid+"' and u.msMatServiceHeaderSpTbl.materialServiceSpId='"+tid+"'").list();
			if(list!=null && list.size()>0){
				count	=	list.size();
			}
			session.getTransaction().commit();
		}catch(Exception e){
			e.printStackTrace();	
			log.error(e);
		}finally {
	         if(session.isOpen()){
	        	 	session.close();
	         }
		}
		return count;
	}
	
	public int updateAckknowledgement(CardiologyPatientAcknowledgementTbl rackVO){
			int i =	0;
				
			Session session= null;
	  try{
		  session 	=	HibernateUtil.getSessionFactory().openSession();
		  session.beginTransaction();
	  	  String qry 		=	"update  CardiologyPatientAcknowledgementTbl r set r.isResultEntered="+1+" where r.patientAcknowledgementId='"+rackVO.getPatientAcknowledgementId()+"'";
	  	  
	  	  i					=	session.createQuery(qry).executeUpdate();
	  	session.getTransaction().commit();
	  }catch(Exception e){
	      	e.printStackTrace();
	      	log.error(e);
	  }	finally {
	         if(session.isOpen()){
	        	 	session.close();
	         }
		}
	   return i;
	}
	public ArrayList getImages(String pid, String eid, String uid,String ackId) {
		ArrayList list		=	new ArrayList();
		
		Session session =null;
		try {
				session = HibernateUtil.getSessionFactory().openSession();
				session.beginTransaction();
				list			=	(ArrayList)session.createQuery("from RadiologyUploadImagesTbl u where u.patientDetailsTbl.patientId='"+pid+"' and u.episodeDetailsTbl.episodeId='"+eid+"' and u.msMatServiceHeaderSpTbl.materialServiceSpId='"+uid+"' and u.patientAcknowledgementId='"+ackId+"'").list();
				session.getTransaction().commit();
		}
		catch (Exception e) {
			e.printStackTrace();
			log.error(e);
		}
		finally {
	         if(session.isOpen()){
	        	 	session.close();
	         }
		}
		return list;
	}
	public boolean delete(String path){
		
		boolean flag	=	true;
		Session session = null;
		try{
			session = HibernateUtil.getSessionFactory().openSession();
				session.beginTransaction();
				String qry		=	"delete from RadiologyUploadImagesTbl r where r.path='"+path+"'";
				session.createQuery(qry).executeUpdate();
				session.getTransaction().commit();
		}catch(Exception e){
			e.printStackTrace();
			flag	=	false;
			log.error(e);
		}finally {
	         if(session.isOpen()){
	        	 	session.close();
	         }
		}
		return flag;
	}
	
 public boolean updateAuthorisation(CardiologyPatientResultAuthorizationTbl bean){
		
		Session session 						= 	null;
		boolean flag                            =   false;
		try{
				session  						=	HibernateUtil.getSessionFactory().openSession();			
				session.beginTransaction();
				String hql                      = "update CardiologyPatientResultAuthorizationTbl t set t.isAuthorised =false, t.reasonDeAuthorised ='"+bean.getReasonDeAuthorised()+"' where t.radiologyPatientResultTbl.patientResultId='"+bean.getRadiologyPatientResultTbl().getPatientResultId()+"'";
				 Query sql 						= session.createQuery(hql);
				 sql.executeUpdate();
				session.getTransaction().commit();
				flag                            = true;
		}catch (Exception e) {
			e.printStackTrace();
			log.error(e);
		}finally {
	         if(session.isOpen()){
	        	 	session.close();
	         }
		}
		
		return flag;
	}
 
 	
 public void updateRadioResultAuthorization(CardiologyPatientResultTbl bean,CardiologyPatientResultAuthorizationTbl bean1){
	 
	 
	 Session session=null;
	 try{
		 SimpleDateFormat sdf1					=   new SimpleDateFormat("yyyy-MM-dd");
		 SimpleDateFormat sdf2					=   new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		 	session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			session.createQuery("update CardiologyPatientResultAuthorizationTbl r set r.isAuthorised=true,r.userProfilesTbl.userId='"+bean1.getUserProfilesTbl().getUserId()+"',r.generatedBy='"+bean.getGeneratedBy()+"',r.generatedDate='"+sdf1.format(bean.getGeneratedDate())+"',r.generatedTime='"+sdf2.format(bean.getGeneratedTime())+"' where r.radiologyPatientResultTbl.patientResultId='"+bean.getPatientResultId()+"'").executeUpdate();
			session.getTransaction().commit();
 		}catch(Exception e){
 			e.printStackTrace();
 			log.error(e);
 		}finally {
	         if(session.isOpen()){
	        	 	session.close();
	         }
		}
	 	
 }
 	
 	public void updateServiceConfirmation(String resultId){
 		
 		Session session =null;
 		try{
 			session 		=	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			session.createQuery("update EpisodeServiceRenderedTbl set serviceAvail=1,confirmedQty =1 where serviceRenderedId=(select radiologyPatientAcknowledgementTbl.episodeServiceRenderedTbl.serviceRenderedId from CardiologyPatientResultTbl where patientResultId='"+resultId+"')").executeUpdate();
			session.getTransaction().commit();
		}catch(Exception e){
			e.printStackTrace();
			log.error(e);
		}finally {
	         if(session.isOpen()){
	        	 	session.close();
	         }
		}
	}
 	
 	/**
	 * to Reject Cardiology Service after ack
	 *Added by venky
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
			hqlQuery 						= 	"update CardiologyPatientAcknowledgementTbl rd set rd.acknRejected = '1' , rd.rejectedDate='"+sdf.format(resultdate)+"' , rd.rejectedBy='"+rejBY+"', rd.nuclearMedRejReasonTble.rejectionId='"+rejecId+"' where rd.patientDetailsTbl.patientId = '"+patId+"' and rd.episodeDetailsTbl.episodeId = '"+epiId+"' and rd.episodeServiceRenderedTbl.serviceRenderedId='"+serviceRendId+"' ";
			Query queryobj 					=	session.createQuery(hqlQuery);
			int i 							=	queryobj.executeUpdate();
			session.getTransaction().commit();
			if(i>0) {
				flag 						=	true;
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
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
			hqlQuery 						= 	"update EpisodeServiceRenderedTbl l set l.serviceAvail = '0',l.confirmedQty=0,l.status='Rejected'  where l.patientDetailsTbl.patientId = '"+patId+"' and l.serviceRenderedId='"+serviceRendId+"' and l.deleteFlag='1'";
			Query queryobj 					=	session.createQuery(hqlQuery);
			int i 							=	queryobj.executeUpdate();
			session.getTransaction().commit();
			if(i>0) {
				flag 						=	true;
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}
		return flag;
	}
 }