package com.cgsl.neura.finance;

import java.sql.Date;
import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Session;

import com.cgsl.neura.bean.DiscountHeaderTbl;
import com.cgsl.neura.bean.EpisodeServiceRenderedTbl;
import com.cgsl.neura.bean.MultiSurAnestOtShedulingTbl;
import com.cgsl.neura.bean.OtShedulingTbl;
import com.cgsl.neura.bean.OtWorklistTbl;
import com.cgsl.neura.bean.RtFractionIssueDetalisTbl;
import com.cgsl.neura.bean.TurnAroundOtTbl;
import com.cgsl.neura.login.HibernateUtil;
//import com.cgsl.neura.login.HibernateUtilReports;
import com.cgsl.neura.utility.Utility;

@SuppressWarnings({"unchecked","unlikely-arg-type","rawtypes"})
public class RtFractionChangeDAO {
	org.apache.log4j.Logger		log	=	Logger.getLogger(RtFractionChangeDAO.class);
	Utility util					=	Utility.getInstance();
	public ArrayList getServiceList(String patientId,String episodeId){
		
		ArrayList<RtFractionIssueDetalisTbl>	list	=	null;
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();
			
				list		=	(ArrayList<RtFractionIssueDetalisTbl>)session.createQuery("from RtFractionIssueDetalisTbl e where e.patientDetailsTbl.patientId='"+patientId+"' and e.episodeDetailsTbl.episodeId='"+episodeId+"' and e.deleteFlag=1 ").list();			
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){
				session.clear();session.close();
			}
		}
		return list;
	}
	public boolean checkOTShedule(String patientId,String episodeId){
		
		boolean flag =false;
		ArrayList<EpisodeServiceRenderedTbl>	list	=	null;
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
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
				session.clear();session.close();
			}
		}
		return flag;
	}
	public ArrayList getOTList(String patientId,String episodeId){
		
		ArrayList<MultiSurAnestOtShedulingTbl>	list	=	null;
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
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
				session.clear();session.close();
			}
		}
		return list;
	}
	public ArrayList getOtShedule(String patientId,String episodeId){
		
		ArrayList<OtShedulingTbl>	list	=	null;
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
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
				session.clear();session.close();
			}
		}
		return list;
	}
	public OtWorklistTbl getOtNurseWork(String otsheduleId){
		
		OtWorklistTbl otwork          = null;
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();
			otwork		=(OtWorklistTbl)session.createQuery("from OtWorklistTbl t where t.otShedulingTbl.otShedulingId='"+otsheduleId+"'").setMaxResults(1).uniqueResult();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){
				session.clear();session.close();
			}
		}
		return otwork;
	}
	public TurnAroundOtTbl getOtTurnAround(Integer worklistId){
		
		TurnAroundOtTbl turn          = null;
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();
			turn		=(TurnAroundOtTbl)session.createQuery("from TurnAroundOtTbl t where t.otWorklistTbl.otWorklistId="+worklistId+"").setMaxResults(1).uniqueResult();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){
				session.clear();session.close();
			}
		}
		return turn;
	}
	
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
				session.clear();session.close();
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
			session.createQuery("delete PatientPaymentApportionmentTbl where episodeDetailsTbl.episodeId='"+episodeId+"'").executeUpdate();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){
				session.clear();session.close();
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
				session.clear();session.close();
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
				session.clear();session.close();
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
			 if(session.isOpen()){session.clear();session.close();}
		}
		return flag;
	}
	public String  getBedName(String patientId,String episodeId){
		
		String bedname="";
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();
			bedname		=(String)session.createQuery("select m.bedName from MasterBedTbl m where m.bedId in (select bb.masterBedTbl.bedId from BookBedTbl bb where bb.patientDetailsTbl.patientId='"+patientId+"' and bb.episodeDetailsTbl.episodeId='"+episodeId+"')").setMaxResults(1).uniqueResult();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){
				session.clear();session.close();
			}
		}
		return bedname;
	}
	public Double  getDeposit(String patientId){
		
		Double deposit=0.0;
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();
			deposit		=(Double)session.createQuery("select s.depositedAmount from SplDepHeaderTbl s where s.patientDetailsTbl.patientId='"+patientId+"' ").setMaxResults(1).uniqueResult();
			if(deposit==null){
				deposit=0.0;
			}
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){
				session.clear();session.close();
			}
		}
		return deposit;
	}
	public Double  getAdvance(String patientId,String episodeId){
		
		Double advance=0.0;
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();
			advance		=(Double)session.createQuery("select sum(p.totalAmount) from PaymentDetailsTbl p where p.patientDetailsTbl.patientId='"+patientId+"' and p.episodeDetailsTbl.episodeId='"+episodeId+"' ").setMaxResults(1).uniqueResult();
			if(advance==null){
				advance=0.0;
			}
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){
				session.clear();session.close();
			}
		}
		return advance;
	}
	public Double  getTotAmount(String patientId,String episodeId){
		
		Double TotAmount=0.0;
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();
			TotAmount		=(Double)session.createQuery("select sum(e.servicePrice*e.confirmedQty) from EpisodeServiceRenderedTbl e where e.patientDetailsTbl.patientId='"+patientId+"' and e.episodeDetailsTbl.episodeId='"+episodeId+"' and e.deleteFlag=1 ").setMaxResults(1).uniqueResult();
			if(TotAmount==null){
				TotAmount=0.0;
			}
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){
				session.clear();session.close();
			}
		}
		return TotAmount;
	}
	public Double  getDiscount(String patientId,String episodeId){
		
		Double Discount=0.0;
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();
			Discount		=(Double)session.createQuery("select sum(p.totalDiscountAmount) from DiscountHeaderTbl p where p.patientDetailsTbl.patientId='"+patientId+"' and p.episodeDetailsTbl.episodeId='"+episodeId+"' ").setMaxResults(1).uniqueResult();
			if(Discount==null){
				Discount=0.0;
			}
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){
				session.clear();session.close();
			}
		}
		return Discount;
	}
	public Double  getApprovalAmount(String patientId,String episodeId){
		
		Double ApprovalAmount=0.0;
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();
			ApprovalAmount		=(Double)session.createQuery("select p.creditLimit from EpisodePayerPlanTbl p where p.patientDetailsTbl.patientId='"+patientId+"' and p.episodeDetailsTbl.episodeId='"+episodeId+"' and p.activePayer=1").setMaxResults(1).uniqueResult();
			if(ApprovalAmount==null){
				ApprovalAmount=0.0;
			}
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){
				session.clear();session.close();
			}
		}
		return ApprovalAmount;
	}
	public String   getWhiteCardNumber(String patientId){
		
		String whitecardNo="";
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();
			whitecardNo		=(String)session.createQuery("select p.whiteCardNumber from PatientDetailsTbl p where p.patientId='"+patientId+"' ").setMaxResults(1).uniqueResult();
			if(whitecardNo==null){
				whitecardNo="";
			}
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){
				session.clear();session.close();
			}
		}
		return whitecardNo;
	}
	
	
	public ArrayList getChemoInfo(String episodeId) {	
		
		ArrayList list 	= null;
		Session session = null;
		try{
		    session 			= 	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			list = (ArrayList)session.createQuery("select e.generatedTime,e.msMatServiceHeaderSpTbl.materialDesc,e.servicePrice,e.confirmedQty from EpisodeServiceRenderedTbl e  where e.msMatServiceHeaderSpTbl.chemo='1' and e.episodeDetailsTbl.episodeId='"+episodeId+"' and e.deleteFlag=1 and e.confirmedQty>0 and e.msMatServiceHeaderSpTbl.mtposMara='NORM' and e.status!='OT Pharmacy' ").list();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.clear();session.close();
			}
		}
		return list;
	}
	
	public ArrayList getNonChemoInfo(String episodeId) {	
		
		ArrayList list 	= null;
		Session session = null;
		try{
			session 			= 	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			list = (ArrayList)session.createQuery("select e.generatedTime,e.msMatServiceHeaderSpTbl.materialDesc,e.servicePrice,e.confirmedQty from EpisodeServiceRenderedTbl e  where e.msMatServiceHeaderSpTbl.chemo='0' and  e.episodeDetailsTbl.episodeId='"+episodeId+"' and e.deleteFlag=1 and e.confirmedQty>0 and e.msMatServiceHeaderSpTbl.mtposMara='NORM' and e.status!='OT Pharmacy'").list();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.clear();session.close();
			}
		}
		return list;
	}
	
	public Date  getDate(String patientId,String episodeId){
		
		Date date=null;
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();
			date		=(Date)session.createQuery(" select e.generatedDate from EpisodeDetailsTbl e where e.patientDetailsTbl.patientId='"+patientId+"' and e.episodeId='"+episodeId+"')").setMaxResults(1).uniqueResult();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){
				session.clear();session.close();
			}
		}
		return date;
	}
	public String  getDocName(String patientId,String episodeId){
		
		String DocName="";
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();
			DocName		=(String)session.createQuery("select concat(e.primaryEmpDetailsTbl.firstName,' ',e.primaryEmpDetailsTbl.middleName,' ',e.primaryEmpDetailsTbl.lastName) from EpisodeDetailsTbl e where e.patientDetailsTbl.patientId='"+patientId+"' and e.episodeId='"+episodeId+"')").setMaxResults(1).uniqueResult();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){
				session.clear();session.close();
			}
		}
		return DocName;
	}
	public Double getDrugsSum(String episodeId) {	
		
		Session session = null;
		Double sum=0.00;
		try{
			session 			= 	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			sum = (Double)session.createQuery(" select sum(e.servicePrice*e.confirmedQty)  from EpisodeServiceRenderedTbl e  where  e.episodeDetailsTbl.episodeId='"+episodeId+"' and  e.msMatServiceHeaderSpTbl.mtposMara='NORM' and e.deleteFlag=1 and e.serviceAvail=1 and e.chemoflag=0 and e.status!='OT Pharmacy' ").setMaxResults(1).uniqueResult();
			if(sum==null || sum.equals("")){
				sum=0.00; 
			}
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.clear();session.close();
			}
		}
		return sum;
	}
	
	public Double getChemoDrugsSum(String episodeId) {	
		
		Session session = null;
		Double sum=0.00;
		try{
			session 			= 	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			sum = (Double)session.createQuery(" select sum(e.servicePrice*e.confirmedQty)  from EpisodeServiceRenderedTbl e  where  e.episodeDetailsTbl.episodeId='"+episodeId+"' and  e.msMatServiceHeaderSpTbl.mtposMara='NORM' and e.deleteFlag=1  and e.serviceAvail=1 and e.chemoflag=1 and  e.status!='OT Pharmacy' ").setMaxResults(1).uniqueResult();
			if(sum==null || sum.equals("")){
				sum=0.00; 
			}
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.clear();session.close();
			}
		}
		return sum;
	}
	public Double getOtDrugsSum(String episodeId) {	
		
		Session session = null;
		Double sum=0.00;
		try{
			session 			= 	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			sum = (Double)session.createQuery(" select sum(e.servicePrice*e.confirmedQty)  from EpisodeServiceRenderedTbl e  where  e.episodeDetailsTbl.episodeId='"+episodeId+"' and  e.msMatServiceHeaderSpTbl.mtposMara='NORM' and e.deleteFlag=1  and e.serviceAvail=1 and   e.status='OT Pharmacy' ").setMaxResults(1).uniqueResult();
			if(sum==null || sum.equals("")){
				sum=0.00; 
			}
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.clear();session.close();
			}
		}
		return sum;
	}
	public String  getBedCategory(String patientId,String episodeId){
		
		String DocName="";
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();
			DocName		=(String)session.createQuery("select m.nursingCategoryTbl.masterRateTypeTbl.rateTypeDesc from MasterBedTbl m where m.bedId in (select bb.masterBedTbl.bedId from BookBedTbl bb where bb.patientDetailsTbl.patientId='"+patientId+"' and bb.episodeDetailsTbl.episodeId='"+episodeId+"')").setMaxResults(1).uniqueResult();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){
				session.clear();session.close();
			}
		}
		return DocName;
	}
	
	public ArrayList getOtInfo(String episodeId) {	
		
		ArrayList list 	= null;
		Session session = null;
		try{
			session 			= 	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			list = (ArrayList)session.createQuery("select e.generatedTime,e.msMatServiceHeaderSpTbl.materialDesc,e.servicePrice,e.confirmedQty from EpisodeServiceRenderedTbl e  where   e.episodeDetailsTbl.episodeId='"+episodeId+"' and e.deleteFlag=1 and e.confirmedQty>0 and e.msMatServiceHeaderSpTbl.mtposMara='NORM' and e.status='OT Pharmacy' ").list();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.clear();session.close();
			}
		}
		return list;
	}
	
	
}
