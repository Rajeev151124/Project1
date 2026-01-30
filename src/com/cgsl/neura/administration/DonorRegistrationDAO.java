package com.cgsl.neura.administration;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.classic.Session;
import com.cgsl.neura.bean.DonorDetailsTbl;
import com.cgsl.neura.bean.EpisodeDetailsTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;

/**
 * @author Govindaraju
 *
 * To change the template for this generated type comment go to
 * Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
@SuppressWarnings({"unchecked","rawtypes","unlikely-arg-type"})
public class DonorRegistrationDAO {
	org.apache.log4j.Logger log				=  Logger.getLogger(DonorRegistrationDAO.class);
	public boolean checkPatientAvailability(DonorDetailsTbl bean,String dateFormat){
		SimpleDateFormat sdf=new SimpleDateFormat(dateFormat);
		boolean flag=false;
		Session session 					= 	HibernateUtil.getSessionFactory().openSession();	
		ArrayList list						=	new ArrayList();
		try {					
			session.beginTransaction();
			if(bean.getDonarId() != null && bean.getDonarId() != "") {
				list				=	(ArrayList)session.createQuery("from DonorDetailsTbl d where donarId!='"+bean.getDonarId()+"' and (UPPER(firstName)='"+bean.getFirstName().toUpperCase()+"') and (UPPER(d.lastName)='"+bean.getLastName().toUpperCase()+"') and d.dob='"+sdf.format(bean.getDob())+"' and d.masterGenderTbl.genderId='"+bean.getMasterGenderTbl().getGenderId()+"'").list();
			} else {
				list				=	(ArrayList)session.createQuery("from DonorDetailsTbl d where (UPPER(d.firstName)='"+bean.getFirstName().toUpperCase()+"') and (UPPER(d.lastName)='"+bean.getLastName().toUpperCase()+"') and d.dob='"+sdf.format(bean.getDob())+"' and d.masterGenderTbl.genderId='"+bean.getMasterGenderTbl().getGenderId()+"'").list();
			}			
			if(list.size()>0) {
		  		flag					=	true;
		  	}
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return flag;
	}
	public ArrayList<DonorDetailsTbl> search(Date fromDate,Date toDate){
		ArrayList<DonorDetailsTbl> list=new ArrayList<DonorDetailsTbl>();
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		SimpleDateFormat sdf=new SimpleDateFormat("yyyy-MM-dd");
		try{						
			session.beginTransaction();
			String qry="from DonorDetailsTbl p ";
			if(fromDate!=null && !fromDate.equals("")&& toDate!=null && !toDate.equals("")){
				qry= qry+" where p.generatedDate between '"+sdf.format(fromDate)+"' and '"+sdf.format(toDate)+"'";
			}
			qry=qry+ " order by p.donarId desc"; 
			list=(ArrayList<DonorDetailsTbl>)session.createQuery(qry).list();
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return list;
	}
	
	/**
	 * @param bean
	 * @return patient details
	 */
	public DonorDetailsTbl getDonarDetails(DonorDetailsTbl bean) {
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try {						
			session.beginTransaction();
			bean=(DonorDetailsTbl)session.createQuery("from DonorDetailsTbl d where d.donarId='"+bean.getDonarId()+"'").uniqueResult();
			session.getTransaction().commit();
		}catch (Exception e) {	
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return bean;
	}
	
	public ArrayList selectFromDb(DonorDetailsTbl regform){
    	ArrayList list=new ArrayList();
    	Session session	=	null;    	
	   	try{	   	
			session = HibernateUtil.getSessionFactory().openSession();
            session.beginTransaction();	
            String query = "from DonorDetailsTbl d where ";
	        boolean flag = false;
	        if(regform.getDonarId()!=null && !regform.getDonarId().trim().equals("")){	
	    	   query = query + "donarId= '"+regform.getDonarId()+"' ";	
	    	   flag = true;
	       	}
	       if(regform.getFirstName()!=null && !regform.getFirstName().trim().equals("")){	
	    	   if(flag)
	    		   query = query + " And firstName= '"+regform.getFirstName()+"' ";	
	    	   else{
	    		   query = query + " firstName= '"+regform.getFirstName()+"' ";	
	    		   flag = true;
	    	   }
	       }
	      if(regform.getMiddleName()!=null && !regform.getMiddleName().trim().equals("")){
	    	  if(flag)
	    		  query = query + " And middleName= '"+regform.getMiddleName()+"'";	
	    	  else{
	    		  query = query + " middleName= '"+regform.getMiddleName()+"'";	
	    		  flag = true;
	    	  }
	      }
	     if(regform.getLastName()!=null && !regform.getLastName().trim().equals("")){
	    	 if(flag)
	    		 query = query + " And lastName= '"+regform.getLastName()+"'";
	    	 else{
	    		 query = query + "lastName= '"+regform.getLastName()+"'";
	    		 flag = true;
	    	 }
	     }	
	     if(regform.getMasterGenderTbl()!=null){
	     if(regform.getMasterGenderTbl().getGenderId()!=null && !regform.getMasterGenderTbl().getGenderId().equals("")){
	    	 if(flag)
	    		 query = query + " And d.masterGenderTbl.genderId= '"+regform.getMasterGenderTbl().getGenderId()+"' ";
	    	 else{
	    		 query = query + "d.masterGenderTbl.genderId= '"+regform.getMasterGenderTbl().getGenderId()+"' "; 	
	    		 flag = true;
	    	 }	
	     }}
	     if(regform.getMasterBloodGroupTbl()!=null){
	     if(regform.getMasterBloodGroupTbl().getBloodGroupId()!=null && !regform.getMasterBloodGroupTbl().getBloodGroupId().equals("")){
	    	 if(flag)
	    		 query = query + " and d.masterBloodGroupTbl.bloodGroupId= '"+regform.getMasterBloodGroupTbl().getBloodGroupId()+"'";	
	    	 else{
	    		 query = query + "d.masterBloodGroupTbl.bloodGroupId= '"+regform.getMasterBloodGroupTbl().getBloodGroupId()+"'";	
	    		 flag = true;
	    	 }
	     }}
					
	     if(regform.getDob()!=null && !regform.getDob().equals("")){
	    	 if(flag)	{
	    		 query = query + "  And dob= '"+regform.getDob()+"' ";	
	    	 }else{
	    		 query = query + "dob= '"+regform.getDob()+"' ";	
	    		 flag = true;	
	    	 }
	     }
	     if(regform.getMasterCountryTbl()!=null){
		 if(regform.getMasterCountryTbl().getCountryId()!=null && !regform.getMasterCountryTbl().getCountryId().equals(""))	{				
			 if(flag)
				 query = query + " and d.masterCountryTbl.countryId= "+regform.getMasterCountryTbl().getCountryId()+"";	
			 else{
				 query = query + "d.masterCountryTbl.countryId= "+regform.getMasterCountryTbl().getCountryId()+"";
				 flag = true;	
			 }
		 }}
					
		 if(regform.getPincode()!=null && !regform.getPincode().equals("") && regform.getPincode()!=0 ){				
			 if(flag){
				 query = query + " and pincode= "+regform.getPincode()+" ";
			 } else{
				 query = query + "pincode= "+regform.getPincode()+" ";					
				 flag = true;
			 }
		 }	
	    if(regform.getHsno()!=null && !regform.getHsno().equals("") ){				
	    	if(flag)
	    		query = query + " and hsno= '"+regform.getHsno()+"' ";
	    	else{
	    		query = query + "hsno= '"+regform.getHsno()+"' ";					
	    		flag = true;
	    	}
	    }
	    if(regform.getStreet()!=null && !regform.getStreet().equals("") ){				
	    	if(flag)
	    		query = query + " and street= '"+regform.getStreet()+"' ";
	    	else{
	    		query = query + " street= '"+regform.getStreet()+"' ";					
	    		flag = true;
	    	}
	    }	
	    if(regform.getCity()!=null && !regform.getCity().equals("") ){				
	    	if(flag)
	    		query = query + " and City= '"+regform.getCity()+"' ";
	    	else{
	    		query = query + "city= '"+regform.getCity()+"' ";					
	    		flag = true;
	    	}
	    }
	    if(regform.getMasterStateTbl()!=null){
	    if(regform.getMasterStateTbl().getStateId()!=null && !regform.getMasterStateTbl().getStateId().equals(""))	{				
			 if(flag)
				 query = query + " and d.masterStateTbl.stateId= "+regform.getMasterStateTbl().getStateId()+"";	
			 else{
				 query = query + "d.masterStateTbl.stateId= "+regform.getMasterStateTbl().getStateId()+"";
				 flag = true;	
			 }
		 }}
	    list =(ArrayList)session.createQuery(query).list();
	    session.getTransaction().commit();
	   	}catch(Exception e){
	   		session.getTransaction().rollback();
	   		log.error(e);
	   	}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
	   	return list;
  }
	
    public void updatePatientBloodGroup(String patId,int bldGrp) { 	
    	Session session 	= 	null;
    	try{
    		session  					=	HibernateUtil.getSessionFactory().openSession();			
    		session.beginTransaction();
    		session.createQuery("update PatientDetailsTbl p  set p.masterBloodGroupTbl.bloodGroupId="+bldGrp+" where p.patientId='"+patId+"'").executeUpdate(); 
    		session.getTransaction().commit();
    	}catch(Exception e){
    		session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
	}
    

	/**
	 * getting IPD Episode Details based on from date and to date
	 * @param fromDate
	 * @param toDate
	 * @return
	 */
	public ArrayList<EpisodeDetailsTbl> searchEpisodeIPD(Date fromDate,Date toDate) {
		ArrayList<EpisodeDetailsTbl> list	=	new ArrayList<EpisodeDetailsTbl>();
		SimpleDateFormat sdf				=	new SimpleDateFormat("yyyy-MM-dd");
		Session session  				=	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			String qry						=	"from EpisodeDetailsTbl e where e.episodeType != 'opd' and e.status ='open' ";
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				qry							= 	qry+" and e.generatedDate between '"+sdf.format(fromDate)+"' and '"+sdf.format(toDate)+"'";
			}
			qry								=	qry+ " order by e.episodeId desc"; 
			list							=	(ArrayList<EpisodeDetailsTbl>)session.createQuery(qry).list();
			session.getTransaction().commit();
		} catch(Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return list;
	}
	
	public EntityWithPageCount searchDonor(Date fromDate,Date toDate,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		SimpleDateFormat sdf				=	new SimpleDateFormat("yyyy-MM-dd");
		List<DonorDetailsTbl> screeningList = 	null;
		List<DonorDetailsTbl> screeningListSize = 	null;
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		boolean firstClause 		= 	true;
		try{			
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from DonorDetailsTbl e ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" where (e.dob between '"+sdf.format(fromDate)+"' and '"+sdf.format(toDate)+"')");
			    firstClause 		= 	false;
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" ((UPPER(e.firstName) like '%"+searchString+"%') or (UPPER(e.middleName) like '%"+searchString+"%') or (UPPER(e.lastName) like '%"+searchString+"%') or (UPPER(e.masterBloodGroupTbl.bloodGroupDesc) like '%"+searchString+"%') or (UPPER(e.masterGenderTbl.genderDesc) like '%"+searchString+"%') or (UPPER(e.masterCountryTbl.countryDesc) like '%"+searchString+"%') or (UPPER(e.masterStateTbl.stateDesc) like '%"+searchString+"%') or (UPPER(e.phone) like '%"+searchString+"%') or (UPPER(e.donarId) like '%"+searchString+"%'))");
				firstClause 		= 	false;
			}
			
			switch(sortColumn) {
				case 0:
					queryBuf.append(" order by e.donarId "+sortDirection+"");
					break;
				case 1:
					queryBuf.append(" order by e.firstName "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.masterGenderTbl.genderDesc "+sortDirection+"");
					break;	
				case 3:
					queryBuf.append(" order by e.masterBloodGroupTbl.bloodGroupDesc "+sortDirection+"");
					break;
				case 4:
					queryBuf.append(" order by e.dob "+sortDirection+"");
					break;	
				case 6:
					queryBuf.append(" order by e.city "+sortDirection+"");
					break;	
				case 7:
					queryBuf.append(" order by e.masterStateTbl.stateDesc "+sortDirection+"");
					break;	
			}
			String query			=	queryBuf.toString();
			screeningListSize=session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<DonorDetailsTbl>) qry.list();
			session.getTransaction().commit();
		} catch(Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return new EntityWithPageCount(screeningList, screeningListSize.size());
	}
}