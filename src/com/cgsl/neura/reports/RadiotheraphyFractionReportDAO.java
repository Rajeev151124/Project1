package com.cgsl.neura.reports;

import java.util.ArrayList;

import org.apache.log4j.Logger;
import org.hibernate.Session;

import com.cgsl.neura.bean.RtFractionIssueDetalisTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.Utility;
@SuppressWarnings({"unchecked","rawtypes"})
public class RadiotheraphyFractionReportDAO {
	
	org.apache.log4j.Logger log			=	Logger.getLogger(RadiotheraphyFractionReportDAO.class);
	Utility util 			= 	Utility.getInstance();
	ArrayList list			=null;
	public ArrayList <RtFractionIssueDetalisTbl> getRadiotherpahyFractionReport(String rtNo,String orderNo){
		
		
		ArrayList<RtFractionIssueDetalisTbl>	list        =   null;
		Session session			=HibernateUtil.getSessionFactory().openSession();
		try{
			list				=new ArrayList<RtFractionIssueDetalisTbl>();
			session.beginTransaction();
			list	=(ArrayList<RtFractionIssueDetalisTbl>)session.createQuery("from RtFractionIssueDetalisTbl e where e.patientDetailsTbl.rtNo= '"+rtNo+"' and e.issueQuantity='1' and e.episodeServiceRenderedTbl.orderId='"+ orderNo+"'").list();
			
		}catch(Exception e){
			e.printStackTrace();
			log.error(e);
			session.getTransaction().rollback();
		}finally {
	         if(session.isOpen()){session.close();}
			}
		return list;
		
	}


}
