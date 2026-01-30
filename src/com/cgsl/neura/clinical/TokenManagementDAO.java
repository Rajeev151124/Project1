package com.cgsl.neura.clinical;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;

import org.apache.log4j.Logger;
import org.hibernate.Session;

import com.cgsl.neura.dao.UtilityDAO;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.Utility;
@SuppressWarnings({"unchecked","rawtypes"})

public class TokenManagementDAO {
	org.apache.log4j.Logger log			=	Logger.getLogger(TokenManagementDAO.class);
	UtilityDAO udao						= 	UtilityDAO.getInstance();
	Utility util 						= 	Utility.getInstance();
	SimpleDateFormat sdf				=	new SimpleDateFormat(util.getDateFormat());
	SimpleDateFormat sdf1 = new SimpleDateFormat("dd/MM/yyyy");
	SimpleDateFormat sdf2 = new SimpleDateFormat("HH:mm");
	public LinkedHashMap getTokensList(String doctorId) {
		
		long serverTime				=	System.currentTimeMillis();
		Date resultDate				=	new Date(serverTime);
		String tokenId				=	"";
		ArrayList notVipList		=	null;
		ArrayList patientsList		=	null;
		ArrayList<String> arrayList = 	null;
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		LinkedHashMap<String,ArrayList<String>> doctors = new LinkedHashMap<String, ArrayList<String>>();
		try {
			session.beginTransaction();
			ArrayList doctorsList = (ArrayList)session.createQuery("select t.empDetailsTbl.employeeId,t.empDetailsTbl.masterTitleTbl.titleDesc,t.empDetailsTbl.firstName,t.empDetailsTbl.middleName,t.empDetailsTbl.lastName,t.empDetailsTbl.masterDepartmentTblByDeptId.departmentDesc from TurnAroundConsTbl t where t.generatedDate='"+sdf.format(resultDate)+"' and t.empDetailsTbl.employeeId in ("+doctorId+") group by t.empDetailsTbl.employeeId,t.empDetailsTbl.masterTitleTbl.titleDesc,t.empDetailsTbl.firstName,t.empDetailsTbl.middleName,t.empDetailsTbl.lastName,t.empDetailsTbl.masterDepartmentTblByDeptId.departmentDesc ").list();
			
			Iterator chIt = doctorsList.iterator();
			String title		=	"";
			String firstName	=	"";
			String middleName	=	"";
			String lastName		=	"";
			String deptName		=	"";
			while(chIt.hasNext()){
				Object mf[] 	= (Object[])chIt.next();
				arrayList 		= new ArrayList<String>();
				patientsList 	= (ArrayList)session.createQuery("select t.empDetailsTbl.tokenPrefix,t.episodeDetailsTbl.episodeId,t.tokenNo,t.patientDetailsTbl.firstName,t.patientDetailsTbl.lastName,t.episodeDetailsTbl.isVip,t.patientDetailsTbl.masterTitleTbl.titleDesc,t.patientDetailsTbl.patientId,'W' from TurnAroundConsTbl t where t.episodeDetailsTbl.status='open' and t.action not in ('Consultation in progress','Check out') and t.episodeDetailsTbl.shedulingDetailsTbl.shedulingId is null and t.empDetailsTbl.employeeId='"+mf[0].toString()+"' and t.episodeDetailsTbl.isVip='1' and t.generatedDate='"+sdf.format(resultDate)+"' and t.episodeDetailsTbl.episodeType='opd' and (t.episodeServiceRenderedTbl.paymentFlag=1 or t.episodeServiceRenderedTbl.authorizeFlag=1) order by t.tokenNo asc").setMaxResults(12).list();
				notVipList 		= (ArrayList)session.createQuery("select t.empDetailsTbl.tokenPrefix,t.episodeDetailsTbl.episodeId,t.tokenNo,t.patientDetailsTbl.firstName,t.patientDetailsTbl.lastName,t.episodeDetailsTbl.isVip,t.patientDetailsTbl.masterTitleTbl.titleDesc,t.patientDetailsTbl.patientId,'W' from TurnAroundConsTbl t where t.episodeDetailsTbl.status='open' and t.action not in ('Consultation in progress','Check out') and t.episodeDetailsTbl.shedulingDetailsTbl.shedulingId is null and t.empDetailsTbl.employeeId='"+mf[0].toString()+"' and t.episodeDetailsTbl.isVip='0' and t.generatedDate='"+sdf.format(resultDate)+"' and t.episodeDetailsTbl.episodeType='opd' and (t.episodeServiceRenderedTbl.paymentFlag=1 or t.episodeServiceRenderedTbl.authorizeFlag=1) order by t.tokenNo asc").setMaxResults(12).list();
				patientsList.addAll(notVipList); // add first arraylist
				Iterator patlist = patientsList.iterator();
				if(patientsList.size()>0 && patientsList!=null){
					long tokenNumber= 0l;
					String patTitle		=	"";
					String patFirstName	=	"";
					String patLastName	=	"";
					String patientId    =   ""; 
					String episodeId    =   "";
		
					while(patlist.hasNext()){
						Object mf1[] 	= (Object[])patlist.next();
						
						String tokennumber ="";
						tokenNumber= 0l;
						if(mf1[1]!=null){
							episodeId	=	(mf1[1].toString());
							tokennumber  = gettokennumber(episodeId);  
					    }
						
						if(!tokennumber.equals("")){
							tokenNumber	=	Long.parseLong(mf1[2].toString().trim());
						}
						
						patTitle	 =	"";
						patFirstName =	"";
						patLastName	 =	"";
						patientId    =   ""; 
						if(mf1[6]!=null){
							patTitle		=	mf1[6].toString();
						}
						if(mf1[3]!=null){
							patFirstName	=	mf1[3].toString();
						}
						if(mf1[4]!=null){
							patLastName		=	mf1[4].toString();
						}
						if(mf1[7]!=null){
							patientId		=	mf1[7].toString();
						}
						
						if(mf1[4].toString().equals("1")){
							tokenId	=	patTitle+" "+patFirstName+" "+patLastName+","+patientId+","+"ER";
						}else{
							tokenId	=	patTitle+" "+patFirstName+" "+patLastName+","+patientId+","+tokenNumber;
						}
						arrayList.add(tokenId);
					}
				}
				if(arrayList!=null && arrayList.size()>0){
					title		=	"";
					firstName	=	"";
					middleName	=	"";
					lastName	=	"";
					deptName	=	"";
					if(mf[1]!=null){
						title	=	mf[1].toString();
					}
					if(mf[2]!=null){
						firstName	=	mf[2].toString();
					}
					if(mf[3]!=null){
						middleName	=	mf[3].toString();
					}
					if(mf[4]!=null){
						lastName	=	mf[4].toString();
					}
					if(mf[5]!=null){
						deptName	=	mf[5].toString();
					}
					String doctorName	=	title+" "+firstName+" "+middleName+" "+lastName+"<br> "+deptName;
					doctors.put(doctorName, arrayList);
				}
			}
			session.getTransaction().commit();
		} catch (Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return doctors;
	}
	
	// Added code by Srikar for tokennumber
	public String gettokennumber(String episodeId){
			Session session 		= 	null;
			String  epiId				=	"";
			try {
				session  						=	HibernateUtil.getSessionFactory().openSession();			
				session.beginTransaction();
				epiId							=	(String)session.createQuery("select e.msCustomerSpTbl.customerSpCode from EpisodePayerPlanTbl e where e.episodeDetailsTbl.episodeId='"+episodeId+"' and activePayer=1").uniqueResult();	
				session.getTransaction().commit();
			} catch (Exception e) {
				log.error(e);
				session.getTransaction().rollback();
			}finally{
				if(session.isOpen()){
					session.close();
				}
			}
			return epiId; 
		}
	
	public String getactiveDoctors() {
		Session session 			=	  	HibernateUtil.getSessionFactory().openSession();
		String str = "";
		ArrayList<Object> list = null;
		try {
			session.beginTransaction();	
			StringBuffer queryBuf  	= 	new StringBuffer("select t.empDetailsTbl.employeeId from  TokenManagementDoctorsActiveTbl t"); // to get all appoint patients 
			list 					=    (ArrayList)session.createQuery(queryBuf.toString()).list();
			if(list!=null && list.size()>0) {
				for (Object object : list) {
					if(str.equals("")){						
						str = object.toString();
					}else{
						str = str+","+object.toString();
					}
				}
			}
			session.getTransaction().commit();
		    }catch(Exception e){
		    	log.error(e);
		    }finally{
		    	 if(session.isOpen()){session.close();}
		    }
		return str;
	}
	
	public  String viewInfo()  {
		Session session = HibernateUtil.getSessionFactory().openSession();
		String info = "";
		try {
			session.beginTransaction();
			String qry = (String)session.createQuery("select   t.viewInformation from TokenManagementDoctorsActiveTbl t group by t.viewInformation").setMaxResults(1).uniqueResult();
			if(qry!=null) {
				info = qry;
			} 
			session.getTransaction().commit();
		} catch (Exception e) {
			log.error(e);
		}finally {
			if(session.isOpen()){
				session.close();
			}
		}
		return info;
	}
}
