package com.cgsl.neura.clinical;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;

import org.apache.log4j.Logger;
import org.hibernate.Session;

import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.Utility;
@SuppressWarnings({"rawtypes","unchecked"})

public class AppointmentTokenMangementDAO {
	org.apache.log4j.Logger log			=	Logger.getLogger(AppointmentTokenMangementDAO.class);
	Utility util 						= 	Utility.getInstance();
	SimpleDateFormat sdf				=	new SimpleDateFormat(util.getDateFormat());
	SimpleDateFormat sdf1 = new SimpleDateFormat("dd/MM/yyyy");
	SimpleDateFormat sdf2 = new SimpleDateFormat("HH:mm");
	public LinkedHashMap getTokensList(String doctorId) {
		
		long serverTime				=	System.currentTimeMillis();
		Date resultDate				=	new Date(serverTime);
		String tokenId				=	"";
		ArrayList appointmentList	=	null;
		ArrayList<String> arrayList = 	null;
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		LinkedHashMap<String,ArrayList<String>> doctors = new LinkedHashMap<String, ArrayList<String>>();
		try {
			session.beginTransaction();
			ArrayList doctorsList = (ArrayList)session.createQuery("select t.empDetailsTbl.employeeId,t.empDetailsTbl.masterTitleTbl.titleDesc,t.empDetailsTbl.firstName,t.empDetailsTbl.middleName,t.empDetailsTbl.lastName,t.empDetailsTbl.masterDepartmentTblByDeptId.departmentDesc from TurnAroundConsTbl t where t.generatedDate='"+sdf.format(resultDate)+"' and t.empDetailsTbl.employeeId in ("+doctorId+") group by t.empDetailsTbl.employeeId,t.empDetailsTbl.masterTitleTbl.titleDesc,t.empDetailsTbl.firstName,t.empDetailsTbl.middleName,t.empDetailsTbl.lastName,t.empDetailsTbl.masterDepartmentTblByDeptId.departmentDesc ").list();
			
			Iterator chIt = doctorsList.iterator();
			while(chIt.hasNext()){
				Object mf[] 	= (Object[])chIt.next();
				arrayList 		= new ArrayList<String>();
				appointmentList = (ArrayList)session.createQuery("select t.empDetailsTbl.tokenPrefix,t.tokenNo,t.patientDetailsTbl.firstName,t.patientDetailsTbl.lastName,t.episodeDetailsTbl.isVip,t.patientDetailsTbl.masterTitleTbl.titleDesc,t.patientDetailsTbl.patientId,t.episodeDetailsTbl.shedulingDetailsTbl.fromTime from TurnAroundConsTbl t where t.episodeDetailsTbl.status='open' and t.action not in ('Consultation in progress','Check out') and t.empDetailsTbl.employeeId='"+mf[0].toString()+"' and t.generatedDate='"+sdf.format(resultDate)+"' and t.episodeDetailsTbl.episodeType='opd' and t.episodeDetailsTbl.shedulingDetailsTbl.shedulingId is not null and (t.episodeServiceRenderedTbl.paymentFlag=1 or t.episodeServiceRenderedTbl.authorizeFlag=1) order by t.episodeDetailsTbl.shedulingDetailsTbl.fromTime asc").setMaxResults(12).list();
				
				Iterator patlist = appointmentList.iterator();
				if(appointmentList.size()>0 && appointmentList!=null){
						while(patlist.hasNext()){
							Object mf1[] 	= (Object[])patlist.next();
							
							long tokenNumber= 0l;
							if(mf1[1]!=null){
								tokenNumber	=	Long.parseLong(mf1[1].toString().trim());
							}
							String patTitle		=	"";
							String patFirstName	=	"";
							String patLastName	=	"";
							String patientId    =   ""; 
							String fromTime     =   "";
							
							
							if(mf1[5]!=null){
								patTitle		=	mf1[5].toString();
							}
							if(mf1[2]!=null){
								patFirstName	=	mf1[2].toString();
							}
							if(mf1[3]!=null){
								patLastName		=	mf1[3].toString();
							}
							if(mf1[6]!=null){
								patientId		=	mf1[6].toString();
							}
							/*if(mf1[7]!=null){
								fromTime		=	 mf1[7].toString();
								
							}*/
							
							if(mf1[4].toString().equals("1")){
								tokenId	=	patTitle+" "+patFirstName+" "+patLastName+","+patientId+","+"ER";
							}else{
								tokenId	=	patTitle+" "+patFirstName+" "+patLastName+","+patientId+","+tokenNumber;
							}
							
							arrayList.add(tokenId);
						}
				}
				String title		=	"";
				String firstName	=	"";
				String middleName	=	"";
				String lastName		=	"";
				String deptName		=	"";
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
