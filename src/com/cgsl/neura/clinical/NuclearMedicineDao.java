package com.cgsl.neura.clinical;

import java.util.ArrayList;

import org.apache.log4j.Logger;
import org.hibernate.Session;

import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.Utility;

/**
 * @author venkateswararao.k
 *Added For barcode and requisition Form
 */
@SuppressWarnings({"rawtypes"})

public class NuclearMedicineDao {
	org.apache.log4j.Logger log					=	Logger.getLogger(NuclearMedicineDao.class);	
	Utility util 								=	Utility.getInstance();
	
	public ArrayList getPatientAckDetails(String srenid){
		
		
		ArrayList list	=	new ArrayList();
		Session session=null;
		try {
			 session 	=	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			String query 		= 	"";
			query				=	"from NuclearMedPatAckTbl n where n.episodeServiceRenderedTbl.serviceRenderedId='"+srenid+"'";
			list				=	(ArrayList)session.createQuery(query).list();
			session.getTransaction().commit();
		}catch (Exception e) {
			e.printStackTrace();
			log.error(e);
		}
		finally{
			if(session.isOpen()){
				session.close();}
		}
		
		
		return list;
	}
	

}
