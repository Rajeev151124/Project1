package com.cgsl.neura.administration;

import java.util.ArrayList;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.MsServicePackRateTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.Utility;

public class ServicePriceEnquiryDAO {
	
	Utility	util				 =	new Utility();
	org.apache.log4j.Logger log	 =	Logger.getLogger(ServicePriceEnquiryDAO.class);
	
	
	public ArrayList getservices(String serviceId,String rateId,String payerId,Integer billHead,Integer roomId,Integer speciality,Integer superSpeciality){
		ArrayList<MsServicePackRateTbl> list	= 	new ArrayList<MsServicePackRateTbl>();
		Session session 			        = 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			StringBuffer queryBuf  = new StringBuffer("");
			queryBuf  	= 	queryBuf.append("select m.msMatServiceHeaderSpTbl.materialServiceSpId,m.msMatServiceHeaderSpTbl.materialDesc,m.msMatServiceHeaderSpTbl.masterDepartmentTbl.departmentDesc,m.masterRateTypeTbl.rateTypeDesc,m.charge from MsServicePackRateTbl m where m.validTo is null");
			
			if(serviceId !=null && !serviceId.equals("")){
				queryBuf.append(" and m.msMatServiceHeaderSpTbl.materialServiceSpId='"+serviceId+"'");
			}
			if(rateId !=null && !rateId.equals("") ){
				queryBuf.append(" and m.msCustomerSpTbl.customerSpCode='"+rateId+"'"); 
			}
			if(payerId !=null && !payerId.equals("")  ){
				queryBuf.append(" and m.msCustomerSpTbl.customerSpCode='"+payerId+"'"); 
			}
			if(billHead !=null && billHead > 0 ){
				queryBuf.append(" and m.msMatServiceHeaderSpTbl.masterBillHeadsTbl.billHeadsId='"+billHead+"'"); 
			}
			if(roomId !=null && roomId > 0  ){				
				queryBuf.append(" and m.masterRateTypeTbl.rateTypeId='"+roomId+"'");
			}
			if(speciality !=null && speciality> 0 ){
				queryBuf.append(" and m.masterDepartmentTbl.deptId='"+speciality+"'"); 
			}
			if(superSpeciality !=null && superSpeciality > 0){
				queryBuf.append(" and m.msMatServiceHeaderSpTbl.masterMaterialGroupSpTbl.materialGroupSpId='"+superSpeciality+"'"); 
			}
			Query qry = session.createQuery(queryBuf.toString());
			list = (ArrayList) qry.list();			
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		finally {
         if(session.isOpen()){session.close();}
		}
		return list;
	}
}
