package com.cgsl.neura.clinical;

import java.util.ArrayList;

import org.apache.log4j.Logger;
import org.hibernate.Session;

import com.cgsl.neura.bean.AllergyDetailsTbl;
import com.cgsl.neura.bean.EpisodeDetailsTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.Utility;

@SuppressWarnings({"unchecked","rawtypes","unused"})
		public class PatientAllergyDAO {	
			org.apache.log4j.Logger log				=	Logger.getLogger(PatientAllergyDBAction.class);	
			Utility	util							=	Utility.getInstance();
			
			public ArrayList<EpisodeDetailsTbl>  getPreviousAllergies(AllergyDetailsTbl bean){
				 
				 ArrayList<EpisodeDetailsTbl> list	=	new ArrayList<EpisodeDetailsTbl>();
				 Session session  					=	HibernateUtil.getSessionFactory().openSession();		
				try{								
					session.beginTransaction();
					String qry						=	"from EpisodeDetailsTbl e where e.patientDetailsTbl.patientId="+bean.getPatientDetailsTbl().getPatientId()+ " and e.status=open "; 
					list							=	(ArrayList<EpisodeDetailsTbl>)session.createQuery(qry).list();
					session.getTransaction().commit();
				}catch(Exception e){
					session.getTransaction().rollback();
					log.error(e);
				}
				finally {
					if(session.isOpen()){
						session.close();
					}
				}
				return list;
			}
			
	public ArrayList<AllergyDetailsTbl>  getPreviousAllergies1(AllergyDetailsTbl bean){
		
		ArrayList<AllergyDetailsTbl> list	=	new ArrayList<AllergyDetailsTbl>();
		Session session  					=	HibernateUtil.getSessionFactory().openSession();	
		try {					
			session.beginTransaction();
		//	String qry						=	"from  AllergyDetailsTbl e where e.patientDetailsTbl.patientId='" +bean.getPatientDetailsTbl().getPatientId()+"' and e.episodeDetailsTbl.episodeId='"+bean.getEpisodeDetailsTbl().getEpisodeId()+"' ";
			String qry						=	"from  AllergyDetailsTbl e where e.patientDetailsTbl.patientId='" +bean.getPatientDetailsTbl().getPatientId()+"'  ";
			list							=	(ArrayList<AllergyDetailsTbl>)session.createQuery(qry).list();
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
			if(session.isOpen()){
				session.close();
			}
		}
		return list;
	 }
	
	public int getItemCount(AllergyDetailsTbl bean){
		
		Session session  					=	HibernateUtil.getSessionFactory().openSession();
		int i =0;
		try {						
			session.beginTransaction();
			String qry						=	"select max(e.itemId) from  AllergyDetailsTbl e where e.patientDetailsTbl.patientId='" +bean.getPatientDetailsTbl().getPatientId()+"'and e.episodeDetailsTbl.episodeId='" +bean.getEpisodeDetailsTbl().getEpisodeId()+"'"; 
			Integer val						=	  (Integer)session.createQuery(qry) .uniqueResult() ;
			
			if(val!=null){
				i=val;
			}else{
				i=0;
			}
			session.getTransaction().commit();
		  }catch(Exception e){
				session.getTransaction().rollback();
				log.error(e);
			}
			finally {
				if(session.isOpen()){
					session.close();
				}
			}
		  return i;
	}
	 
	public boolean chekAvailable(AllergyDetailsTbl bean){
		
		boolean  flag 							=	false;
		Session session 						= 	null;
		ArrayList list							=	new ArrayList();
		session  								=	HibernateUtil.getSessionFactory().openSession();	
		try{					
			session.beginTransaction();
			String allCat						=	null;
			String allergen						=	null;
			String reaction						=	null;
			if(bean.getMasterAllergyCategoryTbl()!=null){
				allCat		=	bean.getMasterAllergyCategoryTbl().getAllergyCategoryId().toString();
			}
			if(bean.getMasterAllergenTbl()!=null){
				allergen	=	bean.getMasterAllergenTbl().getAllergenId().toString();
			}
			if(bean.getMasterAllergyReactionsTbl()!=null){
				reaction	=	bean.getMasterAllergyReactionsTbl().getReactionId().toString();
			}
			String sql                          = " from   AllergyDetailsTbl e where e.patientDetailsTbl.patientId = '"+bean.getPatientDetailsTbl().getPatientId()+"' and e.masterAllergenTbl.allergenId = "+allergen +" and masterAllergyReactionsTbl.reactionId = "+reaction+" and masterAllergyCategoryTbl.allergyCategoryId = "+allCat+" and  status = '"+bean.getStatus()+ "'";                         
			list								=	(ArrayList)session.createQuery(sql).list();
			session.getTransaction().commit();
			if(list.size()!=0){
				flag =false;
			}else{
				
				util.save(bean);
				flag  =true;
			}
		}catch(Exception e){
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
	
	public boolean getDeletePatientAllergy(String patiId,Integer ItemId){
		log.info(":  ------------------- start getDeletePatientAllergy Execution  ------------------------------     : ");
		Session session  					=	HibernateUtil.getSessionFactory().openSession();
		boolean flag = false;
		try{
						
			session.beginTransaction();
			String qry						=	"delete from AllergyDetailsTbl a  where a.patientDetailsTbl.patientId='" +patiId+"' and a.itemId ="+ItemId; 
			log.info("dddddddddddddd    "+session.createQuery(qry).executeUpdate());
			session.getTransaction().commit();
			flag     						=	true;
		  }catch(Exception e){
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
	public boolean update(AllergyDetailsTbl bean){
		log.info(":  ------------------- start update Execution  ------------------------------     : ");
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		boolean flag = false;
		try{
						
			session.beginTransaction();
			String qry						=	"update   AllergyDetailsTbl a  set   a.status = '"+bean.getStatus()+"' where  a.patientDetailsTbl.patientId='" +bean.getPatientDetailsTbl().getPatientId()+"' and a.itemId ="+bean.getItemId() ; 
			log.info("dddddddddddddd    "+session.createQuery(qry).executeUpdate());
			session.getTransaction().commit();
			flag     						=	true;
		  }catch(Exception e){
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
	
	
	public String getUnkownAllergyStatus(String patId,String epiId){
		
		Session session 					= 	HibernateUtil.getSessionFactory().openSession();
		String flag = null;
		try{
			session.beginTransaction();
			String qry						=	" select isUnknownAllergy from EpisodeDetailsTbl e where e.patientDetailsTbl.patientId='"+patId+"' and e.episodeId='"+epiId+"' and status='open' "; 
			flag							=	(String)session.createQuery(qry).uniqueResult();
			session.getTransaction().commit();
		  }catch (Exception e) {
			  session.getTransaction().rollback();
			  log.error(e);
		  }finally{
			  if(session.isOpen()){
				  session.close();
			  }
		  }
		  return flag;
	}
   }
