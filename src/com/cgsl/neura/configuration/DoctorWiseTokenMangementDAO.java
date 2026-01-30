package com.cgsl.neura.configuration;

import java.util.ArrayList;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.TokenManagementDoctorsActiveTbl;
import com.cgsl.neura.login.HibernateUtil;
@SuppressWarnings({"unchecked",	"rawtypes"})
public class DoctorWiseTokenMangementDAO {
	org.apache.log4j.Logger log	=	Logger.getLogger(DoctorWiseTokenMangementDAO.class);
	
	public ArrayList search() {
		
		Session session = null;
		ArrayList<TokenManagementDoctorsActiveTbl> list 	=	new ArrayList<TokenManagementDoctorsActiveTbl>();
		try {	
			session	=	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			String qry 			= 	"from TokenManagementDoctorsActiveTbl e ";
			Query objqry 		= 	session.createQuery(qry);
			list 				=	(ArrayList<TokenManagementDoctorsActiveTbl>) objqry.list();
			session.getTransaction().commit();
		} catch (Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return list;
	}
}
