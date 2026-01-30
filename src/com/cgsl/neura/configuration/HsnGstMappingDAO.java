package com.cgsl.neura.configuration;

import java.util.ArrayList;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.HsnGstMappingTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.Utility;
@SuppressWarnings({"unchecked"})
public class HsnGstMappingDAO  {
	org.apache.log4j.Logger log			=	Logger.getLogger(DepartmentDAO.class);
	Utility	util							=	Utility.getInstance();
	/**
     * @param check avalability of HSN GST mapping for not allowing duplicate code.
     * @return boolean flag.
     */
	public boolean checkAvailability(HsnGstMappingTbl bean) {
		
		 util 					= 	Utility.getInstance();
		ArrayList<HsnGstMappingTbl> list 	= 	new ArrayList<HsnGstMappingTbl>();
		boolean flag					=	false;
		Session session = null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();		
			session.beginTransaction();
			Integer hsnGstId				= 	bean.getMasterHsnGroupTbl().getHsnGrpId();
			String qry		= "";
			if(bean.getMasterHsnGroupTbl().getHsnGrpId()!= null){
			qry					=	"from HsnGstMappingTbl e where e.masterHsnGroupTbl.hsnGrpId='"+hsnGstId+"'";
			}
			Query objqry 		    = 	session.createQuery(qry.toString());
			list 				=	(ArrayList<HsnGstMappingTbl>) objqry.list();
			if(list!=null && list.size()>0){
				flag   	=  false; 
			}else{
				flag	=  true; 
			}			
		}catch(Exception e){
			    flag   	= 	false; 
			    util.printStackTraceMessage(e);
			    log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}		
		return flag;
		
	}
	
}
