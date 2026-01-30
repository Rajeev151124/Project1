package com.cgsl.neura.finance;

import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Session;

import com.cgsl.neura.bean.DiscountHeaderTbl;
import com.cgsl.neura.bean.EpisodeServiceRenderedTbl;
import com.cgsl.neura.bean.MultiSurAnestOtShedulingTbl;
import com.cgsl.neura.bean.OtShedulingTbl;
import com.cgsl.neura.bean.OtWorklistTbl;
import com.cgsl.neura.bean.TurnAroundOtTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.Utility;

@SuppressWarnings({"unchecked","rawtypes"})

public class ChangeServicePriceDAO {
	org.apache.log4j.Logger		log	=	Logger.getLogger(ChangeServicePriceDAO.class);
	Utility util					=	Utility.getInstance();
	public ArrayList getServiceList(String patientId,String episodeId,String episodeType){
		
		ArrayList<EpisodeServiceRenderedTbl>	list	=	null;
		Session session 				=	HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();
			if(episodeType.equalsIgnoreCase("emg") || episodeType.equalsIgnoreCase("opd") ){
				list		=	(ArrayList<EpisodeServiceRenderedTbl>)session.createQuery("from EpisodeServiceRenderedTbl e where e.patientDetailsTbl.patientId='"+patientId+"' and e.episodeDetailsTbl.episodeId='"+episodeId+"' and e.deleteFlag=1 and e.paymentFlag=0  order by e.masterMaterialGroupSpTbl.materialGroupSpId,e.generatedTime").list();
			}else{
				list		=	(ArrayList<EpisodeServiceRenderedTbl>)session.createQuery("from EpisodeServiceRenderedTbl e where e.patientDetailsTbl.patientId='"+patientId+"' and e.episodeDetailsTbl.episodeId='"+episodeId+"' and e.deleteFlag=1 and e.serviceAvail=1  order by e.masterMaterialGroupSpTbl.materialGroupSpId,e.generatedTime").list();
			}
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){
				session.close();
			}
		}
		return list;
	}
	//Added by rajababu for multi surgeon
	public boolean checkOTShedule(String patientId,String episodeId){
		
		boolean flag =false;
		ArrayList<EpisodeServiceRenderedTbl>	list	=	null;
		Session session 				=	HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();
			list		=	(ArrayList<EpisodeServiceRenderedTbl>)session.createQuery("from EpisodeServiceRenderedTbl e where e.patientDetailsTbl.patientId='"+patientId+"' and e.episodeDetailsTbl.episodeId='"+episodeId+"' and e.deleteFlag=1 and e.captureFrom='OT Scheduling' and e.episodeDetailsTbl.status='open'").list();
		     if(list!=null && list.size()>0){
		    	 flag=true; 
		     }
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){
				session.close();
			}
		}
		return flag;
	}
	public ArrayList getOTList(String patientId,String episodeId){
		
		ArrayList<MultiSurAnestOtShedulingTbl>	list	=	null;
		Session session 				=	HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();
			list		=	(ArrayList<MultiSurAnestOtShedulingTbl>)session.createQuery("from MultiSurAnestOtShedulingTbl m where m.patientDetailsTbl.patientId='"+patientId+"' and m.episodeDetailsTbl.episodeId='"+episodeId+"' and m.status='0' and m.serviceRenderedId is null").list();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){
				session.close();
			}
		}
		return list;
	}
	public ArrayList getOtShedule(String patientId,String episodeId){
		
		ArrayList<OtShedulingTbl>	list	=	null;
		Session session 				=	HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();
			list		=	(ArrayList<OtShedulingTbl>)session.createQuery("from OtShedulingTbl ot where ot.patientDetailsTbl.patientId='"+patientId+"' and ot.episodeDetailsTbl.episodeId='"+episodeId+"'").list();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){
				session.close();
			}
		}
		return list;
	}
	public OtWorklistTbl getOtNurseWork(String otsheduleId){
		
		OtWorklistTbl otwork          = null;
		Session session 				=	HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();
			otwork		=(OtWorklistTbl)session.createQuery("from OtWorklistTbl t where t.otShedulingTbl.otShedulingId='"+otsheduleId+"'").uniqueResult();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){
				session.close();
			}
		}
		return otwork;
	}
	public TurnAroundOtTbl getOtTurnAround(Integer worklistId){
		
		TurnAroundOtTbl turn          = null;
		Session session 				=	HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();
			turn		=(TurnAroundOtTbl)session.createQuery("from TurnAroundOtTbl t where t.otWorklistTbl.otWorklistId="+worklistId+"").uniqueResult();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){
				session.close();
			}
		}
		return turn;
	}
	//end by rajababu for multi surgeon
	
	public boolean updateEpisodeService(ArrayList<EpisodeServiceRenderedTbl> list){
		
		boolean flag	= false;
		Session session 				=	HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();
			for(EpisodeServiceRenderedTbl bean : list){
				bean.setDiscountHeaderTbl(null);
				bean.setDiscountFlag((byte)0);
				flag	= true;	
				session.update(bean);
			}
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){
				session.close();
			}
		}
		return flag;
	}
	
	public boolean deleteDiscountAntPaymentApportionmentItems(String patientId,String episodeId){
		
		boolean flag=false;
		Session session 	=	HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();
			List<String>	list	=	session.createQuery("select discountId from DiscountHeaderTbl e where e.patientDetailsTbl.patientId='"+patientId+"' and e.episodeDetailsTbl.episodeId='"+episodeId+"'").list();
			
			for(String id : list){
				
				session.createQuery("delete DiscountServiceDetailsTbl d where d.discountHeaderTbl.discountId='"+id+"'").executeUpdate();
				session.createQuery("update EpisodeServiceRenderedTbl e set e.discountFlag=0,e.discountHeaderTbl.discountId=null where e.discountHeaderTbl.discountId='"+id+"'").executeUpdate();
				session.createQuery("delete DiscountHeaderTbl where discountId='"+id+"'").executeUpdate();
				flag=true;
			}
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){
				session.close();
			}
		}
		return flag;
	}
	
	public boolean updateOtShedule(String patientId,String episodeId,String empId){
		boolean flag=false;
		Session session 	=	HibernateUtil.getSessionFactory().openSession();
		try{	
			int 	i	=	session.createQuery("update MultiSurAnestOtShedulingTbl m set m.status='1' where m.episodeDetailsTbl.episodeId='"+episodeId+"' and m.patientDetailsTbl.patientId='"+patientId+"' and m.empDetailsTblByAdditionalSurgeonId1.employeeId='"+empId+"'").executeUpdate();
			if(i>0){
				flag=true;	
			}
			session.beginTransaction();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){
				session.close();
			}
		}
		return flag;
	}
	public boolean updateDiscountForEmergency(String patientId,String episodeId){
		
		boolean flag=false;
		Session session 	=	HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();
			List<DiscountHeaderTbl> disList=session.createQuery("from DiscountHeaderTbl d where d.episodeDetailsTbl.episodeId='"+episodeId+"' and d.paymentDetailsTbl.receiptId is null").list();
			if(disList!=null){
				for(DiscountHeaderTbl disc:disList){
					session.createQuery("delete from DiscountServiceDetailsTbl where discountHeaderTbl.discountId='"+disc.getDiscountId()+"'").executeUpdate();
					session.delete(disc);
				}
			}
		
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){
				session.close();
			}
		}
		return flag;
	}
	
	/** govind
     * @param saving object into table .
     * @return boolean.
     */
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
	public boolean checkIsApportionmentDone(String patientId,String episodeId){
		
		boolean flag = false;
		Session session = HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();
			Long count = (Long)session.createQuery("select count(paymentApportionmentId) from PatientPaymentApportionmentTbl e where e.patientDetailsTbl.patientId='"+patientId+"' and e.episodeDetailsTbl.episodeId='"+episodeId+"'").uniqueResult();
			if(count!=null && count>0){
				flag=true; 
			}
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){
				session.close();
			}
		}
		
		return flag;
	}
	public boolean deleteApportionmentForDeletedItems(String servRendIds,String episodeId){
		
		boolean flag = false;
		Session session = HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();
			if(servRendIds!=null && !servRendIds.equals("")){
				session.createQuery("delete PatientPaymentApportionmentTbl where episodeDetailsTbl.episodeId='"+episodeId+"' and episodeServiceRenderedTbl.serviceRenderedId in ("+servRendIds+") ").executeUpdate();
			}
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){
				session.close();
			}
		}
		return flag;
	}
	public boolean updateAndAssignPriceToPayerInApportioment(String episodeId,int servRenderdId,double servicePrice){
		
		boolean flag = false;
		Session session = HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();
			if(episodeId!=null && !episodeId.equals("")){
				session.createQuery("update PatientPaymentApportionmentTbl set patientContribution=0,tpa1Contribution="+servicePrice+",isNonPayer=0,isMrp=1 where episodeDetailsTbl.episodeId='"+episodeId+"' and episodeServiceRenderedTbl.serviceRenderedId="+servRenderdId+" ").executeUpdate();
			}
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){
				session.close();
			}
		}
		return flag;
	}
}